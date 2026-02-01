(: 1. Libros del siglo XX :)
//libro[anio >= 1900 and anio <= 1999]

(: 2. Disponibles con mas de 1000 paginas :)
//libro[disponible='true' and paginas > 1000]

(: 3. Titulo contiene "de" :)
//libro[contains(titulo, 'de')]

(: 4. Primer y ultimo libro :)
//libro[1] | //libro[last()]

(: 5. Sin ISBN :)
//libro[not(@isbn)]

(: 6. Genero Novela :)
//libro[generos/genero='Novela']