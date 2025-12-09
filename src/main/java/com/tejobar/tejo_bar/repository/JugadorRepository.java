package com.tejobar.tejo_bar.repository;

import com.tejobar.tejo_bar.model.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JugadorRepository extends JpaRepository<Jugador, Integer> {
    List<Jugador> findByEstadoTrue();

    List<Jugador> findByEstadoFalse();

    @org.springframework.transaction.annotation.Transactional
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.data.jpa.repository.Query(value = "INSERT INTO jugador (id_persona, idPersona, estado, rut) SELECT p.idPersona, p.idPersona, 1, 'SIN-RUT' FROM persona p WHERE p.rol IN ('jugador', 'capitan') AND NOT EXISTS (SELECT 1 FROM jugador j WHERE j.id_persona = p.idPersona)", nativeQuery = true)
    void syncTiposJugador();

    @org.springframework.transaction.annotation.Transactional
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.data.jpa.repository.Query(value = "UPDATE jugador SET estado = 1 WHERE estado IS NULL", nativeQuery = true)
    void fixNulls();

    @org.springframework.transaction.annotation.Transactional
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.data.jpa.repository.Query(value = "ALTER TABLE jugador MODIFY idPersona INT NULL", nativeQuery = true)
    void fixSchemaDuplicateColumn();

    @org.springframework.transaction.annotation.Transactional
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.data.jpa.repository.Query(value = "INSERT INTO jugador (id_persona, idPersona, estado, rut) VALUES (?1, ?1, 1, 'SIN-RUT')", nativeQuery = true)
    void insertarJugadorRaw(Integer idPersona);

    @org.springframework.transaction.annotation.Transactional
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.data.jpa.repository.Query(value = "UPDATE jugador SET idPersona = id_persona WHERE idPersona IS NULL AND id_persona IS NOT NULL", nativeQuery = true)
    void syncIdPersonaFromLegacy();

    @org.springframework.transaction.annotation.Transactional
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.data.jpa.repository.Query(value = "UPDATE jugador SET id_persona = idPersona WHERE id_persona IS NULL AND idPersona IS NOT NULL", nativeQuery = true)
    void syncLegacyFromIdPersona();
}
