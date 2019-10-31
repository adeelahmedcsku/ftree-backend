CREATE TABLE IF NOT EXISTS support_email (
`id` bigint not null auto_increment,
`created_by` varchar(255),
`created_date` tinyblob,
`last_modified_by` varchar(255),
`last_modified_date` tinyblob,
`cc` varchar(255),
`to` varchar(255),
primary key (id)
);