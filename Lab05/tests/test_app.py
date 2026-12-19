import pytest

import app as subscriber_app

@pytest.fixture(autouse=True)
def reset_state():
    """Start every test with no subscribers and an empty subject."""
    subscriber_app.subscribers.clear()
    subscriber_app.subject = ""

@pytest.fixture
def client():
    return subscriber_app.app.test_client()


def add(client, name, uri):
    return client.post("/add-subscriber", json={"name": name, "URI": uri})

def test_list_starts_empty(client):
    response = client.get("/list-subscribers")
    assert response.status_code == 200
    assert response.get_json() == {}

def test_add_subscriber_appears_in_list(client):
    response = add(client, "Ada", "http://ada.site.com")
    assert response.status_code == 200
    assert "Ada" in response.get_json()["message"]

    assert client.get("/list-subscribers").get_json() == {"Ada": "http://ada.site.com"}

def test_add_several_subscribers(client):
    add(client, "Ada", "http://ada.site.com")
    add(client, "Alan", "http://alan.site.com")
    assert client.get("/list-subscribers").get_json() == {
        "Ada": "http://ada.site.com",
        "Alan": "http://alan.site.com",
    }

def test_adding_the_same_name_updates_the_uri(client):
    add(client, "Ada", "http://old.example.com")
    add(client, "Ada", "http://new.example.com")
    assert client.get("/list-subscribers").get_json() == {"Ada": "http://new.example.com"}

def test_add_without_body_is_a_400(client):
    response = client.post("/add-subscriber")
    assert response.status_code == 400
    assert "error" in response.get_json()

@pytest.mark.parametrize("body", [
    {"URI": "http://ada.site.com"},
    {"name": "Ada"},
])
def test_add_with_a_missing_field_is_a_400_and_stores_nothing(client, body):
    response = client.post("/add-subscriber", json=body)
    assert response.status_code == 400
    assert client.get("/list-subscribers").get_json() == {}

def test_delete_removes_the_subscriber(client):
    add(client, "Ada", "http://ada.site.com")
    add(client, "Alan", "http://alan.site.com")

    response = client.delete("/delete-subscriber", json={"name": "Ada"})
    assert response.status_code == 200
    assert "Ada" in response.get_json()["message"]
    assert client.get("/list-subscribers").get_json() == {"Alan": "http://alan.site.com"}

def test_delete_unknown_name_is_a_404(client):
    response = client.delete("/delete-subscriber", json={"name": "Bob"})
    assert response.status_code == 404
    assert "Could not find" in response.get_json()["message"]

def test_delete_without_body_is_a_404(client):
    response = client.delete("/delete-subscriber")
    assert response.status_code == 404

def test_update_stores_the_new_subject(client):
    response = client.post("/update-and-notify", json={"subject-update": "Hello world!"})
    assert response.status_code == 200
    assert "Hello world!" in response.get_json()["message"]
    assert subscriber_app.subject == "Hello world!"

def test_update_notifies_every_subscriber(client, capsys):
    add(client, "Ada", "http://ada.site.com")
    add(client, "Alan", "http://alan.site.com")
    capsys.readouterr()  # discard the output from adding

    client.post("/update-and-notify", json={"subject-update": "Hello world!"})
    output = capsys.readouterr().out

    assert "Notifying Ada at http://ada.site.com of the new subject: Hello world!" in output
    assert "Notifying Alan at http://alan.site.com of the new subject: Hello world!" in output

def test_unsubscribed_names_are_not_notified(client, capsys):
    add(client, "Ada", "http://ada.site.com")
    add(client, "Alan", "http://alan.site.com")
    client.delete("/delete-subscriber", json={"name": "Ada"})
    capsys.readouterr()

    client.post("/update-and-notify", json={"subject-update": "News"})
    output = capsys.readouterr().out

    assert "Notifying Alan" in output
    assert "Notifying Ada" not in output

def test_update_without_subscribers_still_succeeds(client):
    response = client.post("/update-and-notify", json={"subject-update": "Anyone there?"})
    assert response.status_code == 200
    assert subscriber_app.subject == "Anyone there?"

def test_update_without_body_is_a_400_and_keeps_the_subject(client):
    client.post("/update-and-notify", json={"subject-update": "First"})
    response = client.post("/update-and-notify")
    assert response.status_code == 400
    assert "error" in response.get_json()
    assert subscriber_app.subject == "First"