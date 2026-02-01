(: 1. Todos los libros de la coleccion :)
for $doc in collection('/db/biblioteca/libros')
for $libro in $doc//libro
return $libro

(: 2. Encontrar documento que contiene libro L001 :)
for $doc in collection('/db/biblioteca/libros')
where $doc//libro[@id='L001']
return base-uri($doc)

(: 3. Full-text search con Lucene (eXist-db) :)
import module namespace ft="http://exist-db.org/xquery/lucene";

for $libro in collection('/db/biblioteca')//libro
where ft:query($libro/titulo, 'quijote~')  (: ~ permite fuzzy :)
let $score := ft:score($libro)
order by $score descending
return
    <resultado score="{$score}">
        {$libro/titulo}
    </resultado>

(: Busqueda full-text en cualquier campo :)
for $libro in collection('/db/biblioteca')//libro
where ft:query($libro, 'garcia OR marquez')
return $libro