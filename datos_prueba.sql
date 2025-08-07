-- Script SQL con datos de prueba para Rancho El Buen Bistec
-- Base de datos: rancho_ganadero de estar presente antes de ejecutar este script

USE rancho_ganadero;

-- Insertar animales de prueba
INSERT INTO Animal (identificacion, raza, sexo, fecha_nacimiento, peso_nacimiento, nombre, color_pelaje, notas, es_comprado, fecha_compra, hato_origen, fotografia)
VALUES
('BOV001', 'Holstein', 'Hembra', '2020-03-15', 45.50, 'Bella', 'Blanco y Negro', 'Excelente productora de leche', false, NULL, NULL, '/fotos/bella.jpg'),
('BOV002', 'Angus', 'Macho', '2019-08-22', 52.75, 'Toro Grande', 'Negro', 'Reproductor principal del rancho', false, NULL, NULL, '/fotos/toro_grande.jpg'),
('BOV003', 'Brahman', 'Hembra', '2021-01-10', 40.25, 'Esperanza', 'Gris', 'Animal resistente al clima cálido', true, '2021-02-01', 'Rancho San José', '/fotos/esperanza.jpg'),
('BOV004', 'Charolais', 'Macho', '2020-11-05', 48.90, 'Napoleón', 'Crema', 'Buen crecimiento muscular', true, '2021-01-15', 'Hacienda La Fortuna', '/fotos/napoleon.jpg'),
('BOV005', 'Jersey', 'Hembra', '2021-06-18', 35.80, 'Dulce', 'Café Claro', 'Leche con alto contenido graso', false, NULL, NULL, '/fotos/dulce.jpg'),
('BOV006', 'Simmental', 'Macho', '2019-12-03', 55.20, 'Campeón', 'Rojo y Blanco', 'Excelente para carne y leche', false, NULL, NULL, '/fotos/campeon.jpg'),
('BOV007', 'Hereford', 'Hembra', '2020-09-14', 43.75, 'Luna', 'Rojo con cara blanca', 'Animal dócil y productivo', true, '2020-10-01', 'Rancho El Sol', '/fotos/luna.jpg'),
('BOV008', 'Limousin', 'Macho', '2021-04-25', 46.30, 'Dorado', 'Dorado', 'Musculatura excepcional', false, NULL, NULL, '/fotos/dorado.jpg'),
('BOV009', 'Gyr', 'Hembra', '2020-07-12', 38.60, 'Princesa', 'Blanco y Rojo', 'Adaptada al trópico', true, '2020-08-01', 'Finca Los Ceibos', '/fotos/princesa.jpg'),
('BOV010', 'Santa Gertrudis', 'Macho', '2021-02-28', 50.15, 'Rey', 'Rojo Cereza', 'Híbrido resistente', false, NULL, NULL, '/fotos/rey.jpg');

-- Insertar eventos de prueba
INSERT INTO Evento (id_animal, tipo_evento, fecha_evento, estado, detalles) VALUES
-- Eventos para BOV001 (Bella)
(1, 'VACUNACION', '2020-04-15', 'COMPLETADA', 'Vacuna contra fiebre aftosa - Primera dosis'),
(1, 'DESPARASITACION', '2020-05-01', 'COMPLETADA', 'Desparasitación interna con ivermectina'),
(1, 'PESAJE', '2020-06-15', 'COMPLETADA', 'Peso registrado: 125 kg'),
(1, 'VACUNACION', '2020-07-15', 'COMPLETADA', 'Vacuna contra fiebre aftosa - Segunda dosis'),
(1, 'PESAJE', '2021-03-15', 'COMPLETADA', 'Peso registrado: 380 kg - Primer año completo'),

-- Eventos para BOV002 (Toro Grande)
(2, 'VACUNACION', '2019-09-22', 'COMPLETADA', 'Vacunación completa del ternero'),
(2, 'PESAJE', '2019-12-22', 'COMPLETADA', 'Peso a los 4 meses: 180 kg'),
(2, 'DESPARASITACION', '2020-02-15', 'COMPLETADA', 'Desparasitación preventiva'),
(2, 'TRASLADO_LOTE', '2020-08-01', 'COMPLETADA', 'Trasladado a lote de reproductores'),
(2, 'PESAJE', '2021-08-22', 'COMPLETADA', 'Peso adulto: 850 kg'),

-- Eventos para BOV003 (Esperanza) - Animal comprado
(3, 'CUARENTENA', '2021-02-01', 'COMPLETADA', 'Cuarentena automática por compra del animal'),
(3, 'VACUNACION', '2021-02-15', 'COMPLETADA', 'Vacunación post-cuarentena'),
(3, 'DESPARASITACION', '2021-02-20', 'COMPLETADA', 'Tratamiento preventivo'),
(3, 'TRASLADO_LOTE', '2021-03-01', 'COMPLETADA', 'Integración al hato principal'),

-- Eventos para BOV004 (Napoleón) - Animal comprado  
(4, 'CUARENTENA', '2021-01-15', 'COMPLETADA', 'Cuarentena automática por compra del animal'),
(4, 'VACUNACION', '2021-01-30', 'COMPLETADA', 'Programa de vacunación completo'),
(4, 'PESAJE', '2021-02-15', 'COMPLETADA', 'Peso al ingreso: 420 kg'),
(4, 'TRASLADO_LOTE', '2021-02-28', 'COMPLETADA', 'Asignado a lote de engorde'),

-- Eventos para BOV005 (Dulce)
(5, 'VACUNACION', '2021-07-18', 'COMPLETADA', 'Vacunación neonatal'),
(5, 'PESAJE', '2021-09-18', 'COMPLETADA', 'Peso a los 3 meses: 85 kg'),
(5, 'DESPARASITACION', '2021-12-18', 'COMPLETADA', 'Primera desparasitación'),

-- Eventos para BOV006 (Campeón)
(6, 'VACUNACION', '2020-01-03', 'COMPLETADA', 'Vacunación inicial'),
(6, 'PESAJE', '2020-06-03', 'COMPLETADA', 'Peso a los 6 meses: 220 kg'),
(6, 'TRASLADO_LOTE', '2020-12-01', 'COMPLETADA', 'Trasladado a lote de reproductores'),
(6, 'PESAJE', '2021-12-03', 'COMPLETADA', 'Peso adulto: 780 kg'),

-- Eventos para BOV007 (Luna) - Animal comprado
(7, 'CUARENTENA', '2020-10-01', 'COMPLETADA', 'Cuarentena automática por compra del animal'),
(7, 'VACUNACION', '2020-10-15', 'COMPLETADA', 'Vacunación post-cuarentena'),
(7, 'PESAJE', '2020-11-01', 'COMPLETADA', 'Peso al ingreso: 310 kg'),

-- Eventos para BOV008 (Dorado)
(8, 'VACUNACION', '2021-05-25', 'COMPLETADA', 'Vacunación neonatal'),
(8, 'PESAJE', '2021-08-25', 'COMPLETADA', 'Peso a los 3 meses: 95 kg'),

-- Eventos para BOV009 (Princesa) - Animal comprado
(9, 'CUARENTENA', '2020-08-01', 'COMPLETADA', 'Cuarentena automática por compra del animal'),
(9, 'VACUNACION', '2020-08-15', 'COMPLETADA', 'Vacunación completa'),
(9, 'DESPARASITACION', '2020-09-01', 'COMPLETADA', 'Tratamiento antiparasitario'),
(9, 'TRASLADO_LOTE', '2020-09-15', 'COMPLETADA', 'Integrada al hato lechero'),

-- Eventos para BOV010 (Rey)
(10, 'VACUNACION', '2021-03-30', 'COMPLETADA', 'Vacunación neonatal'),
(10, 'PESAJE', '2021-06-28', 'COMPLETADA', 'Peso a los 4 meses: 125 kg'),
(10, 'DESPARASITACION', '2021-08-28', 'COMPLETADA', 'Desparasitación preventiva'),

-- Eventos recientes y programados
(1, 'PESAJE', '2024-01-15', 'PENDIENTE', 'Pesaje programado para evaluación'),
(2, 'VACUNACION', '2024-02-01', 'PENDIENTE', 'Refuerzo anual de vacunas'),
(5, 'TRASLADO_LOTE', '2024-01-20', 'PENDIENTE', 'Traslado a lote de vaquillas'),
(8, 'PESAJE', '2024-01-25', 'PENDIENTE', 'Control de crecimiento');

-- Consultas útiles para verificar los datos se ingresaron correctamente
-- SELECT COUNT(*) as total_animales FROM Animal;
-- SELECT COUNT(*) as total_eventos FROM Evento;
-- SELECT es_comprado, COUNT(*) as cantidad FROM Animal GROUP BY es_comprado;
-- SELECT tipo_evento, COUNT(*) as cantidad FROM Evento GROUP BY tipo_evento ORDER BY cantidad DESC;