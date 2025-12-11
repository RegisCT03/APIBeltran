CREATE TABLE IF NOT EXISTS pacientes (
                                         id INT PRIMARY KEY,
                                         nombre VARCHAR(200) NOT NULL,
    edad INT NOT NULL CHECK (edad > 0),
    prioridad INT NOT NULL DEFAULT 2 CHECK (prioridad BETWEEN 1 AND 3),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE INDEX idx_pacientes_edad ON pacientes(edad);

CREATE INDEX idx_pacientes_nombre ON pacientes(nombre);

COMMENT ON TABLE pacientes IS 'Almacena todos los pacientes del sistema';
COMMENT ON COLUMN pacientes.prioridad IS '1=Alta, 2=Media, 3=Baja';

CREATE TABLE IF NOT EXISTS citas (
                                     id INT PRIMARY KEY,
                                     paciente_id INT NOT NULL,
                                     fecha VARCHAR(50) NOT NULL,
    descripcion TEXT NOT NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_paciente FOREIGN KEY (paciente_id)
    REFERENCES pacientes(id)
    ON DELETE CASCADE
    );

CREATE INDEX idx_citas_paciente ON citas(paciente_id);

CREATE INDEX idx_citas_fecha ON citas(fecha);

COMMENT ON TABLE citas IS 'Almacena las citas médicas de los pacientes';
COMMENT ON COLUMN citas.paciente_id IS 'ID del paciente asociado a la cita';

CREATE TABLE IF NOT EXISTS historial (
    id SERIAL PRIMARY KEY,
    accion TEXT NOT NULL,
    fecha_hora VARCHAR(50) NOT NULL
    );

CREATE INDEX idx_historial_fecha ON historial(fecha_hora);

COMMENT ON TABLE historial IS 'Log de auditoría de todas las acciones del sistema';

CREATE OR REPLACE VIEW vista_pacientes_citas AS
SELECT
    p.id,
    p.nombre,
    p.edad,
    p.prioridad,
    COUNT(c.id) as total_citas,
    MAX(c.fecha) as ultima_cita
FROM pacientes p
         LEFT JOIN citas c ON p.id = c.paciente_id
GROUP BY p.id, p.nombre, p.edad, p.prioridad
ORDER BY p.id;

CREATE OR REPLACE VIEW vista_estadisticas AS
SELECT
    (SELECT COUNT(*) FROM pacientes) as total_pacientes,
    (SELECT COUNT(*) FROM citas) as total_citas,
    (SELECT COUNT(*) FROM historial) as total_acciones,
    (SELECT COUNT(DISTINCT paciente_id) FROM citas) as pacientes_con_citas;

CREATE OR REPLACE FUNCTION obtener_pacientes_por_rango(edad_min INT, edad_max INT)
RETURNS TABLE(
    id INT,
    nombre VARCHAR,
    edad INT,
    prioridad INT
) AS $$
BEGIN
RETURN QUERY
SELECT p.id, p.nombre, p.edad, p.prioridad
FROM pacientes p
WHERE p.edad BETWEEN edad_min AND edad_max
ORDER BY p.edad;
END;
$$ LANGUAGE plpgsql;

GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO postgres;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO postgres;

SELECT 'Base de datos creada exitosamente' as mensaje;
SELECT 'Tablas: pacientes, citas, historial' as tablas;
SELECT 'Estructuras: Arreglo, Pila, Cola, Árbol, Set, Map' as estructuras;