INSERT INTO public.classroom (id, specification, type, purpose, capacity) VALUES (1, 'Q01', 'poslucharna', 'velka poslucharna', 400);
SELECT setval('classroom_id_seq', (SELECT MAX(id) FROM classroom));

INSERT INTO public.subject (id, name, code) VALUES (1, 'sub1', 'EBC-SUB1');
INSERT INTO public.subject (id, name, code) VALUES (2, 'sub2', 'EBC-SUB2');
INSERT INTO public.subject (id, name, code) VALUES (3, 'sub3', 'EBC-SUB3');
INSERT INTO public.subject (id, name, code) VALUES (4, 'sub4', 'EBC-SUB4');
SELECT setval('subject_id_seq', (SELECT MAX(id) FROM subject));

INSERT INTO public.teacher (id, first_name, last_name) VALUES (1, 'Ddd', 'DDd');
INSERT INTO public.teacher (id, first_name, last_name) VALUES (2, 'Aaaa', 'AaAA');
INSERT INTO public.teacher (id, first_name, last_name) VALUES (3, 'Bbbbb', 'BBb');
INSERT INTO public.teacher (id, first_name, last_name) VALUES (4, 'Ccc', 'CcC');
SELECT setval('teacher_id_seq', (SELECT MAX(id) FROM teacher));
