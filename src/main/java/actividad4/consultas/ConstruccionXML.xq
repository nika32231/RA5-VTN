(: 1. Lista HTML :)
<ul>
{
    for $libro in //libro
    return <li>{$libro/titulo/text()}</li>
}
</ul>

(: 2. XML simplificado :)
<catalogo>
{
    for $libro in //libro
    return
        <item id="{$libro/@id}">
            <titulo>{$libro/titulo/text()}</titulo>
            <autor>{$libro/autor/text()}</autor>
        </item>
}
</catalogo>

(: 3. Clasificacion clasico/moderno :)
<catalogo>
{
    for $libro in //libro
    let $tipo := if ($libro/anio < 1970) then 'clasico' else 'moderno'
    order by $tipo, $libro/titulo
    return
        <libro tipo="{$tipo}" id="{$libro/@id}">
            {$libro/titulo}
            {$libro/anio}
        </libro>
}
</catalogo>