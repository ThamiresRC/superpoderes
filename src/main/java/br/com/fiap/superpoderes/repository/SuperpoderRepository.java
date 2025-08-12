package br.com.fiap.superpoderes.repository;

import br.com.fiap.superpoderes.model.Superpoder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SuperpoderRepository extends JpaRepository<Superpoder, Long> {

    List<Superpoder> findAllByOrderByNivelInutilidadeDesc();
}
