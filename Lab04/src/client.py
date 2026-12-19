import httpx

url = "http://127.0.0.1:5001/"

inINT = 12

response = httpx.get(
    url + "factors",
    params={"inINT": inINT}
)

print("Status code:", response.status_code)
print("Response text:", response.text)

if response.status_code == 200:
    print("Factors:", response.json())