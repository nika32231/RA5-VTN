(: 1. Marcar clasicos :)
for $libro in //libro[anio < 1970]
where not($libro/@clasico)
return update insert attribute clasico { 'true' } into $libro

(: 2. Incrementar prestamos :)
let $libro := //libro[@id='L001']
let $prestamos :=
    if ($libro/@prestamos)
    then xs:integer($libro/@prestamos)
    else 0
return
    if ($libro/@prestamos)
    then update replace value of $libro/@prestamos
         with $prestamos + 1
    else update insert attribute prestamos { '1' } into $libro

(: 3. Actualizar disponibilidad por copias :)
for $libro in //libro[@copias = '0']
return update replace value of $libro/disponible with 'false'