(: 1. Todos los titulos :)
//libro/titulo/text()

(: 2. Autor del libro L002 :)
//libro[@id='L002']/autor/text()

(: 3. Libros despues de 1950 :)
//libro[anio > 1950]

(: 4. Libros con ISBN :)
//libro[@isbn]

(: 5. Total de libros :)
count(//libro)

(: 6. Libros con mas de 500 paginas :)
//libro[paginas > 500]