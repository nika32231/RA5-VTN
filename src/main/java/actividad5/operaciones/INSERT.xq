(: 1. Insertar nuevo libro :)
let $nuevoLibro :=
    <libro id="L005" isbn="978-84-204-8318-1">
        <titulo>La sombra del viento</titulo>
        <autor>Carlos Ruiz Zafon</autor>
        <anio>2001</anio>
        <generos>
            <genero>Novela</genero>
            <genero>Misterio</genero>
        </generos>
        <paginas>575</paginas>
        <disponible>true</disponible>
    </libro>
return
    update insert $nuevoLibro
    into doc('/db/biblioteca/libros.xml')//libros

(: 2. Anadir genero :)
update insert <genero>Aventuras</genero>
    into //libro[@id='L001']/generos

(: 3. Anadir atributo edicion :)
update insert attribute edicion { '2025' }
    into //libro[@id='L001']

(: 4. Insertar editorial antes de anio :)
update insert <editorial>Catedra</editorial>
    before //libro[@id='L001']/anio