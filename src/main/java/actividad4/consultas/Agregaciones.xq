(: 1. Estadisticas :)
<estadisticas>
    <total>{count(//libro)}</total>
    <disponibles>{count(//libro[disponible='true'])}</disponibles>
    <no-disponibles>{count(//libro[disponible='false'])}</no-disponibles>
    <promedio-paginas>
        {round(avg(//libro/paginas))}
    </promedio-paginas>
    <total-paginas>{sum(//libro/paginas)}</total-paginas>
    <libro-mas-antiguo>{min(//libro/anio)}</libro-mas-antiguo>
    <libro-mas-reciente>{max(//libro/anio)}</libro-mas-reciente>
</estadisticas>

(: 2. Agrupar por siglo :)
for $libro in //libro
let $siglo := (xs:integer($libro/anio) idiv 100) + 1
group by $siglo
order by $siglo
return
    <siglo numero="{$siglo}">
        <cantidad>{count($libro)}</cantidad>
        <titulos>
        {
            for $l in $libro
            return <titulo>{$l/titulo/text()}</titulo>
        }
        </titulos>
    </siglo>

(: 3. Contar por genero :)
let $generos := distinct-values(//libro/generos/genero)
return
<generos>
{
    for $g in $generos
    let $cantidad := count(//libro[generos/genero = $g])
    order by $cantidad descending
    return <genero nombre="{$g}" cantidad="{$cantidad}"/>
}
</generos>