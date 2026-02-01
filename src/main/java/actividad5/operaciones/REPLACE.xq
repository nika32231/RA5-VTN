(: 1. Cambiar titulo :)
update replace value of //libro[@id='L001']/titulo
    with 'El ingenioso hidalgo Don Quijote de la Mancha'

(: 2. Cambiar disponibilidad :)
update replace value of //libro[@id='L003']/disponible
    with 'true'

(: 3. Reemplazar estructura de autor :)
update replace //libro[@id='L001']/autor
    with
        <autor>
            <nombre>Miguel</nombre>
            <apellido>de Cervantes Saavedra</apellido>
        </autor>

(: 4. Corregir ano :)
update replace value of //libro[@id='L004']/anio
    with '1954'