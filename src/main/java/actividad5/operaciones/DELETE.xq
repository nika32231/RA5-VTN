(: 1. Eliminar libro L005 :)
update delete //libro[@id='L005']

(: 2. Eliminar atributo isbn :)
update delete //libro[@id='L003']/@isbn

(: 3. Eliminar genero Clasico de todos :)
update delete //libro/generos/genero[. = 'Clasico']

(: 4. Eliminar libros no disponibles antiguos :)
update delete //libro[disponible='false' and anio < 1950]