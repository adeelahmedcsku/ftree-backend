
select * from user;



--
--
--
--   ---------------------- Add default admin user
--   INSERT IGNORE INTO familytree.user (Id,user_name, password, first_name,last_name,email,registration_status,is_admin)
--   VALUES( 1,'admin', '$2a$10$lEU7iKXJZZ6YNQohzbx0.O8KKvSyFs3QruitEp/B4H31MctcMod6S', 'admin','admin','admin@hotmail.com','ENABLED',TRUE)
--   ;
--
--
--   ---------------------- Add family_tree
--   INSERT IGNORE INTO familytree.family_tree (Id,user_id,name, description, created_by,created_date,last_modified_by,last_modified_date)
--   VALUES ( 1,1,'Mohammady Family', 'Mohammady Family', 'admin',null,'admin',null)
--   ;
--
--    ---------------------- Add Persons
--   INSERT IGNORE INTO familytree.person (Id,created_by,created_date,last_modified_by,last_modified_date,first_name,last_name,is_approved,family_tree_id,nodeid,lpost,tpost,isliving)
--   VALUES( 1,'admin',null,'admin',null,'Vawda','Mohammady',True,1,'1m','7452.984375','7450',False)
--   ;
--
--   INSERT IGNORE INTO familytree.person (Id,created_by,created_date,last_modified_by,last_modified_date,first_name,last_name,is_approved,family_tree_id,nodeid,lpost,tpost,isliving)
--   VALUES ( 2,'admin',null,'admin',null,'Ebrahim','Mohammady',True,1,'1m-6f','2609.9998779296875','2301.9851684570312',False)
--   ;
--
--   INSERT IGNORE INTO familytree.person (Id,created_by,created_date,last_modified_by,last_modified_date,first_name,last_name,is_approved,family_tree_id,nodeid,lpost,tpost,isliving)
--   VALUES( 3,'admin',null,'admin',null,'Vawda - Family','Vawda - Family',True,1,'1m-6f1','2609.9998779296875','2583.9888305664062',False)
--   ;
--  --- ADD CHILD'S
--
--   INSERT IGNORE INTO familytree.person_relationship (Id,created_by,created_date,last_modified_by,last_modified_date,
--    partner_relation_type,family_tree_id,is_approved,person_id,partner_id,
--    source,sourcepos,dest,destpos)
--     VALUES (1,'admin',null,'admin',null,
--     'CHILD',1,TRUE,1,2,'1m-6f','TopCenter','1m','BottomCenter')
--     ;
--
--
--   INSERT IGNORE INTO familytree.person_relationship (Id,created_by,created_date,last_modified_by,last_modified_date,
--    partner_relation_type,family_tree_id,is_approved,person_id,partner_id,
--    source,sourcepos,dest,destpos)
--      VALUES ( 2,'admin',null,'admin',null,
--     'CHILD',1,TRUE,1,3,'1m-6f1','TopCenter','1m','BottomCenter')
--     ;
--
