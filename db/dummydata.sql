INSERT INTO public.clients VALUES (1, 'gateway-client', 'gateway-client@idigath.gateway', 'secret', 'mysalt', CURRENT_TIMESTAMP);
INSERT INTO public.scopes VALUES (1, 'grants');
INSERT INTO client_scopes VALUES (1, 1);
COMMIT;
