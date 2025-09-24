INSERT INTO TENANT (id, name, email, role, apartment_id) VALUES (1, 'Alice Johnson', 'alice@example.com', 'Tenant', 101);
INSERT INTO TENANT (id, name, email, role, apartment_id) VALUES (2, 'Bob Smith', 'bob@example.com', 'Tenant', 202);
INSERT INTO TENANT (id, name, email, role, apartment_id) VALUES (3, 'Charlie Brown', 'charlie@example.com', 'Tenant', 301);
INSERT INTO TENANT (id, name, email, role, apartment_id) VALUES (4, 'David Williams', 'david@example.com', 'Owner', NULL);
INSERT INTO TENANT (id, name, email, role, apartment_id) VALUES (5, 'Eve Davis', 'eve@example.com', 'Admin', NULL);
INSERT INTO TENANT (id, name, email, role, apartment_id) VALUES (6, 'Demo User', 'demo@example.com', 'Demo', NULL);

INSERT INTO APARTMENT (id, unit_number, floor, rent, tenant_id) VALUES (101, '101', 1, 1200.00, 1);
INSERT INTO APARTMENT (id, unit_number, floor, rent, tenant_id) VALUES (102, '102', 1, 1250.00, NULL);
INSERT INTO APARTMENT (id, unit_number, floor, rent, tenant_id) VALUES (201, '201', 2, 1300.00, NULL);
INSERT INTO APARTMENT (id, unit_number, floor, rent, tenant_id) VALUES (202, '202', 2, 1350.00, 2);
INSERT INTO APARTMENT (id, unit_number, floor, rent, tenant_id) VALUES (301, '301', 3, 1400.00, 3);

INSERT INTO COMPLAINT (id, description, status, tenant_id, submitted_date) VALUES (1, 'Loud music from apartment 102 after 10 PM.', 'Submitted', 1, '2023-10-25');
INSERT INTO COMPLAINT (id, description, status, tenant_id, submitted_date) VALUES (2, 'Neighbor''s dog barking constantly.', 'Resolved', 3, '2023-10-15');

INSERT INTO MAINTENANCE_REQUEST (id, description, status, apartment_id, tenant_id, submitted_date) VALUES (1, 'Leaky faucet in the kitchen.', 'In Progress', 101, 1, '2023-10-26');
INSERT INTO MAINTENANCE_REQUEST (id, description, status, apartment_id, tenant_id, submitted_date) VALUES (2, 'Air conditioner is not cooling.', 'Pending', 202, 2, '2023-10-27');
INSERT INTO MAINTENANCE_REQUEST (id, description, status, apartment_id, tenant_id, submitted_date) VALUES (3, 'Broken window latch.', 'Completed', 101, 1, '2023-10-20');
INSERT INTO MAINTENANCE_REQUEST (id, description, status, apartment_id, tenant_id, submitted_date) VALUES (4, 'Clogged bathroom drain.', 'Pending', 301, 3, '2023-10-28');