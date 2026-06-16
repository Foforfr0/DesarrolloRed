```bash
# Para instalarlo es la siguiente instrucción: 
    npm install -g newman
# Para ejecutar Newman se utiliza el siguiente comando:
    newman run <<ruta donde se encuentra colección.json>>
```

Ejemplos de test en postman después de un Get:
```javascript
pm.test("La respuesta es 200", function () {
    pm.response.to.have.status(200);
});

pm.test("La respuesta es JSON", function () {
    pm.response.to.be.json;
});

pm.test("Debe regresar un arreglo", function () {
    const response = pm.response.json();

    pm.expect(response).to.be.an('array');
});

pm.test("El arreglo no está vacío", function () {
    const response = pm.response.json();

    pm.expect(response.length).to.be.above(0);
});

pm.test("Cada pokemon tiene nombre", function () {
    const response = pm.response.json();

    pm.expect(response[0]).to.have.property('nombre');
});

pm.test("Cada pokemon tiene tipo", function () {
    const response = pm.response.json();

    pm.expect(response[0]).to.have.property('tipo');
});
```

Ejemplo de asserts después de crear un recurso desde postman
```javascript
pm.test("Status code es 201", function () {
    pm.response.to.have.status(201);
});

pm.test("La respuesta es JSON", function () {
    pm.response.to.be.json;
});

pm.test("El tiempo de respuesta es menor a 500ms", function () {

    pm.expect(pm.response.responseTime)
        .to.be.below(500);
});

pm.test("Content-Type correcto", function () {

    pm.expect(
        pm.response.headers.get("Content-Type")
    ).to.include("application/json");
});

const response = pm.response.json();

pm.test("El pokemon tiene ID", function () {
    pm.expect(response)
        .to.have.property("id");
});

pm.test("El pokemon tiene nombre", function () {
    pm.expect(response)
        .to.have.property("nombre");
});

pm.test("El nombre es Charmander", function () {
    pm.expect(response.nombre)
        .to.eql("Charmander");
});

pm.environment.set("pokemonId", response.id);
pm.collectionVariables.set("pokemonId", response.id);
```

Después del PUT

```javascript
pm.test("Status code es 200", function () {
    pm.response.to.have.status(200);
});

pm.test("La respuesta es JSON", function () {
    pm.response.to.be.json;
});

pm.test("El mensaje indica actualización", function () {
    const response = pm.response.json();

    pm.expect(response).to.have.property("msg");
    pm.expect(response.msg).to.include("ha sido actualizado");
});

pm.test("La respuesta contiene el pokemon actualizado", function () {
    const response = pm.response.json();

    pm.expect(response).to.have.property("pokemon");
    pm.expect(response.pokemon).to.have.property("id");
    pm.expect(response.pokemon).to.have.property("nombre");
    pm.expect(response.pokemon).to.have.property("tipo");
    pm.expect(response.pokemon).to.have.property("imgurl");
});

pm.test("El ID actualizado corresponde al pokemon creado", function () {
    const response = pm.response.json();
    const pokemonId = Number(pm.collectionVariables.get("pokemonId"));

    pm.expect(response.pokemon.id).to.eql(pokemonId);
});

pm.test("El nombre fue actualizado correctamente", function () {
    const response = pm.response.json();

    pm.expect(response.pokemon.nombre).to.eql("Bulbasaur");
});
```

Después de Patch
```javascript
pm.test("Status code es 200", function () {
    pm.response.to.have.status(200);
});

pm.test("La respuesta es JSON", function () {
    pm.response.to.be.json;
});

pm.test("La respuesta contiene los datos del pokemon", function () {
    const response = pm.response.json();

    pm.expect(response).to.have.property("id");
    pm.expect(response).to.have.property("nombre");
    pm.expect(response).to.have.property("tipo");
    pm.expect(response).to.have.property("imgurl");
});

pm.test("El ID corresponde al pokemon creado", function () {
    const response = pm.response.json();
    const pokemonId = Number(pm.collectionVariables.get("pokemonId"));

    pm.expect(response.id).to.eql(pokemonId);
});

pm.test("La imagen fue modificada correctamente", function () {
    const response = pm.response.json();

    pm.expect(response.imgurl).to.include("bulbasaur");
});
```

Después de Delete
```javascript
pm.test("Status code es 200", function () {
    pm.response.to.have.status(200);
});

pm.test("La respuesta es JSON", function () {
    pm.response.to.be.json;
});

pm.test("El mensaje indica eliminación", function () {
    const response = pm.response.json();

    pm.expect(response).to.have.property("msg");
    pm.expect(response.msg).to.include("ha sido eliminado");
});

pm.test("La respuesta contiene el pokemon eliminado", function () {
    const response = pm.response.json();

    pm.expect(response).to.have.property("pokemon");
    pm.expect(response.pokemon).to.have.property("id");
    pm.expect(response.pokemon).to.have.property("nombre");
    pm.expect(response.pokemon).to.have.property("tipo");
    pm.expect(response.pokemon).to.have.property("imgurl");
});

pm.test("El ID eliminado corresponde al pokemon creado", function () {
    const response = pm.response.json();
    const pokemonId = Number(pm.collectionVariables.get("pokemonId"));

    pm.expect(response.pokemon.id).to.eql(pokemonId);
});
```