ALTER TABLE document_versions
    ADD CONSTRAINT uk_document_version UNIQUE (document_id, version_number);