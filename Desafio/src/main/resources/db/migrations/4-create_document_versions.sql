CREATE TABLE document_versions (
        id UUID PRIMARY KEY,

        document_id UUID NOT NULL,

        file_key VARCHAR(255) NOT NULL,
        uploaded_by VARCHAR(100) NOT NULL,
        uploaded_at TIMESTAMP NOT NULL,
        version_number INTEGER NOT NULL,

        CONSTRAINT fk_document_versions_document
            FOREIGN KEY (document_id)
                REFERENCES documents(id)
                ON DELETE CASCADE
);