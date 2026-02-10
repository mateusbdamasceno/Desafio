INSERT INTO users (id, username, password, role)
VALUES (
           gen_random_uuid(),
           'admin',
           '$2a$10$Dow1Z7Q5kZZgwyUr0YJI2uI9XyM54q9WlH0I1GtIsfRSAxEPPGjHm',
           'ADMIN'
       );

INSERT INTO users (id, username, password, role)
VALUES (
           gen_random_uuid(),
           'user',
           '$2a$10$Dow1Z7Q5kZZgwyUr0YJI2uI9XyM54q9WlH0I1GtIsfRSAxEPPGjHm',
           'USER'
       );