import pytest

from server import app, trial_division

@pytest.fixture
def client():
    return app.test_client()

@pytest.mark.parametrize("n, expected", [
    (1, [1]),
    (2, [2]),
    (7, [7]),
    (97, [97]),
    (12, [1, 2, 2, 3]),
    (36, [1, 2, 2, 3, 3]),
    (100, [1, 2, 2, 5, 5]),
])
def test_trial_division_known_values(n, expected):
    assert trial_division(n) == expected

def test_primes_do_not_include_one():
    for prime in (2, 3, 5, 7, 11, 13, 97):
        assert trial_division(prime) == [prime]

def test_composites_start_with_one():
    for composite in (4, 6, 9, 12, 100):
        assert trial_division(composite)[0] == 1

def test_factors_multiply_back_to_n():
    for n in range(2, 200):
        product = 1
        for factor in trial_division(n):
            product *= factor
        assert product == n

def test_root_returns_ack(client):
    response = client.get("/")
    assert response.status_code == 200
    assert response.get_json() == {"main endpoint": "Ack"}

def test_factors_returns_factorization(client):
    response = client.get("/factors?inINT=12")
    assert response.status_code == 200
    assert response.get_json() == [1, 2, 2, 3]

def test_factors_of_a_prime(client):
    response = client.get("/factors?inINT=7")
    assert response.status_code == 200
    assert response.get_json() == [7]

@pytest.mark.parametrize("query", [
    "",
    "?inINT=abc",
    "?inINT=1.5",
    "?inINT=0",
    "?inINT=-5",
])
def test_factors_rejects_bad_input(client, query):
    response = client.get("/factors" + query)
    assert response.status_code == 400
    assert "error" in response.get_json()

def test_greeting_uses_the_name(client):
    response = client.get("/greeting", json={"name": "Alice"})
    assert response.status_code == 200
    assert response.get_json() == {"message": "Hello Alice"}

def test_greeting_without_body_is_a_400(client):
    response = client.get("/greeting")
    assert response.status_code == 400
    assert "error" in response.get_json()

def test_greeting_without_name_is_a_400(client):
    response = client.get("/greeting", json={"address": "Wonderland"})
    assert response.status_code == 400

def test_submit_echoes_name_and_address(client):
    response = client.post("/submit", json={"name": "Alice", "address": "Wonderland"})
    assert response.status_code == 200
    assert response.get_json() == {
        "message": "You sent name: Alice and address: Wonderland"
    }

def test_submit_without_body_is_a_400(client):
    response = client.post("/submit")
    assert response.status_code == 400
    assert "error" in response.get_json()

@pytest.mark.parametrize("body", [
    {"name": "Alice"},
    {"address": "Wonderland"},
])
def test_submit_with_a_missing_field_is_a_400(client, body):
    response = client.post("/submit", json=body)
    assert response.status_code == 400