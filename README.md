# Interior Design Portal - Backend

Spring Boot backend for the Agreement Creation Wizard (Step 1: Client Information).

## Quick Start

- Java 17+, Maven 3.9+

```bash
mvn spring-boot:run
```

H2 console: `/h2-console` (JDBC URL `jdbc:h2:mem:portal`)

## REST API

Base URL: `http://localhost:8080`

- Save draft
  - POST `/api/client-info/draft`
  - Body
    ```json
    {
      "firstName": "Asitha",
      "lastName": "Sankapani",
      "email": "dmasudugama@gmail.com",
      "phone": "0784987085",
      "streetAddress": "near the hospital",
      "city": "galle",
      "province": "Western",
      "zipCode": "10002",
      "contactMethod": "email",
      "bestTimeToCall": "afternoon"
    }
    ```
  - Response
    ```json
    { "draftId": 1, "status": "DRAFT" }
    ```

- Submit step
  - POST `/api/client-info/submit`
  - Body: same as above
  - Response
    ```json
    { "draftId": 2, "status": "SUBMITTED" }
    ```

## Frontend Integration

Example JavaScript to wire buttons:

```javascript
const form = document.getElementById('clientInfoForm');
const saveDraftBtn = document.getElementById('saveDraftBtn');

function collectPayload() {
  const data = new FormData(form);
  return {
    firstName: data.get('firstName'),
    lastName: data.get('lastName'),
    email: data.get('email'),
    phone: data.get('phone'),
    streetAddress: data.get('streetAddress'),
    city: data.get('city'),
    province: data.get('state') || data.get('province') || '',
    zipCode: data.get('zipCode'),
    contactMethod: data.get('contactMethod'),
    bestTimeToCall: data.get('bestTimeToCall') || ''
  };
}

async function post(url, body) {
  const res = await fetch(url, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(body)
  });
  if (!res.ok) throw new Error('Request failed');
  return res.json();
}

saveDraftBtn.addEventListener('click', async () => {
  const payload = collectPayload();
  const result = await post('http://localhost:8080/api/client-info/draft', payload);
  console.log('Draft saved', result);
});

form.addEventListener('submit', async (e) => {
  e.preventDefault();
  const payload = collectPayload();
  const result = await post('http://localhost:8080/api/client-info/submit', payload);
  console.log('Step submitted', result);
});
```

## Database

- Default profile uses in-memory H2 with `ddl-auto=update`.
- MySQL profile available: run with `-Dspring-boot.run.profiles=mysql` and set credentials in `application.yml`.