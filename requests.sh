# valid request -> expect 201
curl -i -X POST http://localhost:8080/api/ping \
  -H "Content-Type: application/json" \
  -d '{"name":"Rounak"}'

# invalid request -> expect 400
curl -i -X POST http://localhost:8080/api/ping \
  -H "Content-Type: application/json" \
  -d '{"name":""}'