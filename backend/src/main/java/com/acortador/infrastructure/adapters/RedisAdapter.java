package com.acortador.infrastructure.adapters;

import com.acortador.domain.ports.CachePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
@Slf4j
public class RedisAdapter implements CachePort {
    private final StringRedisTemplate redisTemplate;
    private static final long TTL_HOURS = 24;

    @Override
    public void guardar(String clave, String valor) {
        log.debug("Guardando en Redis: {}", clave);
        redisTemplate.opsForValue().set(clave, valor, TTL_HOURS, TimeUnit.HOURS);
    }

    @Override
    public Optional<String> obtener(String clave) {
        log.debug("Obteniendo de Redis: {}", clave);
        String valor = redisTemplate.opsForValue().get(clave);
        return Optional.ofNullable(valor);
    }

    @Override
    public void eliminar(String clave) {
        log.debug("Eliminando de Redis: {}", clave);
        redisTemplate.delete(clave);
    }

    @Override
    public boolean existe(String clave) {
        log.debug("Verificando existencia en Redis: {}", clave);
        return Boolean.TRUE.equals(redisTemplate.hasKey(clave));
    }
}
