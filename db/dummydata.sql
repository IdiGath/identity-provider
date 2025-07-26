INSERT INTO public.clients VALUES (1, 'gateway-client', 'gateway-client@idigath.gateway', '$2a$10$JX0RR5GRuDpyI/WX1L7fX.BxqIJDy13/9NjHyjwe82UIuws74IM5a', CURRENT_TIMESTAMP); -- secret
INSERT INTO public.scopes VALUES (1, 'grants');
INSERT INTO client_scopes VALUES (1, 1);
COMMIT;
