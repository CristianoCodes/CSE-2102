from flask import Flask, request, jsonify

app = Flask(__name__)

def trial_division(n: int) -> list[int]:
  # Special case: 1 is neither prime nor composite
  if n == 1:
    return [1]

  original = n
  factors = []

  # Find all factors of 2
  while n % 2 == 0:
    factors.append(2)
    n //= 2

  # Check odd possible factors up to sqrt(n)
  p = 3
  while p * p <= n:
    while n % p == 0:
      factors.append(p)
      n //= p
    p += 2

  # Any remaining value greater than 1 is prime
  if n > 1:
    factors.append(n)

  # A prime number should return [original], without 1
  if len(factors) == 1 and factors[0] == original:
    return [original]

  # Composite numbers include 1, as shown in the lab example
  return [1] + factors

@app.route('/', methods=['GET'])
def root():
  print("Hello at the root")
  return jsonify({'main endpoint':'Ack'})

@app.route('/greeting', methods=['GET'])
def greeting():
  data = request.get_json(silent=True) or {}
  name = data.get('name')
  if not name:
    return jsonify({'error': 'Please send JSON like {"name": "Alice"}'}), 400
  return jsonify({'message': f'Hello {name}'})

# Windows> curl.exe -X POST -H "Content-Type: application/json" -d "{\"name\":\"Alice\",\"address\":\"Wonderland\"}" http://localhost:5001/submit
@app.route('/submit', methods=['POST'])
def submit():
  data = request.get_json(silent=True) or {}
  name = data.get('name')
  address = data.get('address')
  if not name or not address:
    return jsonify({'error': 'Please send JSON with a name and an address'}), 400
  print(f"You entered: Name={name}, Address={address}")
  return jsonify({'message': f'You sent name: {name} and address: {address}'})

@app.route('/factors', methods=['GET'])
def get_factors():
  # Read the integer from the URL query parameter
  inINT = request.args.get('inINT', type=int)

  # Reject a missing or invalid integer
  if inINT is None:
    return jsonify({'error': 'Please provide an integer using ?inINT=12'}), 400

  # This endpoint accepts positive integers only
  if inINT < 1:
    return jsonify({'error': 'inINT must be a positive integer.'}), 400

  # Calculate the factors and return them as JSON
  return jsonify(trial_division(inINT))

if __name__ == '__main__':
  app.run(host='127.0.0.1', port=5001, debug=True)