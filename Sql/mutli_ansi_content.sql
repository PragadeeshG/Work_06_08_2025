create table if not exists mutli_ansi_content(
ansi_id Integer not null,
ansi_method varchar(255) null,
is_jwt_method char null,
jwt_subject varchar(255) null,
issuer varchar(255) null,
audience varchar(255) null,
issued_at bigint null,
user_id varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint mutli_ansi_content_pk primary key(ansi_id));