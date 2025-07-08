INSERT INTO public.users VALUES (1, 'gateway-client', 'gateway-client@idigath.gateway', 'secret', CURRENT_TIMESTAMP);
INSERT INTO public.scopes VALUES (1, 'grants');
INSERT INTO user_scopes VALUES (1, 1);
COMMIT;
