CREATE TABLE document_tags (
        document_id UUID NOT NULL,
        tag VARCHAR(100) NOT NULL,

        CONSTRAINT fk_document_tags_document
            FOREIGN KEY (document_id)
                REFERENCES documents(id)
                ON DELETE CASCADE

);