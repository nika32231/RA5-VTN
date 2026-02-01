(: 1. Titulo y autor :)
for $libro in //libro
return concat($libro/titulo, ' - ', $libro/autor)

(: 2. Ordenados por ano :)
for $libro in //libro
order by $libro/anio ascending
return $libro/titulo/text()

(: 3. Disponibles por paginas :)
for $libro in //libro
where $libro/disponible = 'true'
order by xs:integer($libro/paginas) descending
return
    concat($libro/titulo, ' (', $libro/paginas, ' pags)')