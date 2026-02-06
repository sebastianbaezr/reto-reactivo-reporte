-- Tabla de reportes de bootcamp
CREATE TABLE IF NOT EXISTS bootcamp_reports (
    bootcamp_id BIGINT PRIMARY KEY,
    capacity_count INT NOT NULL DEFAULT 0,
    technology_count INT NOT NULL DEFAULT 0,
    registered_people INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Índice para optimizar búsquedas por fecha de actualización
CREATE INDEX IF NOT EXISTS idx_bootcamp_reports_updated_at ON bootcamp_reports(updated_at DESC);
