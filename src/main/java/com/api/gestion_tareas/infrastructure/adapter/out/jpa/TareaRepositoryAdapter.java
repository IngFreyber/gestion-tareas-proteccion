package com.api.gestion_tareas.infrastructure.adapter.out.jpa;

import com.api.gestion_tareas.domain.model.Tarea;
import com.api.gestion_tareas.domain.port.out.TareaRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TareaRepositoryAdapter implements TareaRepositoryPort {

    private final TareaJpaRepository tareaJpaRepository;
    private final UsuarioJpaRepository usuarioJpaRepository;

    @Override
    public Tarea guardar(Tarea tarea) {
        var entity = TareaMapper.toEntity(tarea);

        usuarioJpaRepository.findById(tarea.getIdUsuarioCreador())
                .ifPresent(entity::setUsuarioCreador);

        if (tarea.getIdUsuarioAsignado() != null) {
            usuarioJpaRepository.findById(tarea.getIdUsuarioAsignado())
                    .ifPresent(entity::setUsuarioAsignado);
        }

        return TareaMapper.toDomain(tareaJpaRepository.save(entity));
    }

    @Override
    public List<Tarea> buscarPorUsuario(Long idUsuario) {
        UsuarioEntity usuario = usuarioJpaRepository.findById(idUsuario).orElseThrow();
        return tareaJpaRepository.findByUsuarioCreadorOrUsuarioAsignado(usuario, usuario)
                .stream()
                .map(TareaMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Tarea> buscarPorId(Long idTarea) {
        return tareaJpaRepository.findById(idTarea)
                .map(TareaMapper::toDomain);
    }

    @Override
    public void eliminar(Long idTarea) {
        tareaJpaRepository.deleteById(idTarea);
    }

    @Override
    public Page<Tarea> listarTodas(Pageable pageable) {
        return tareaJpaRepository.findAll(pageable)
                .map(TareaMapper::toDomain);
    }

}
