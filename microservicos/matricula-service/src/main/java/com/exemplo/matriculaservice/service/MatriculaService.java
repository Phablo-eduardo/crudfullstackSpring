package com.exemplo.matriculaservice.service;

import com.exemplo.matriculaservice.dto.MatriculaDetalhadaDTO;
import com.exemplo.matriculaservice.model.Matricula;
import com.exemplo.matriculaservice.repository.MatriculaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.List;
import java.util.Optional;

/**
 * Camada de neg�cio do microservi�o de Matr�culas.
 * Toda a l�gica de neg�cio fica aqui ? o controller s� delega.
 */
@Service
public class MatriculaService {

    private final MatriculaRepository repository;
    private final RestTemplate restTemplate;

    public MatriculaService(MatriculaRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    /** Lista todas as matr�culas */
    public List<Matricula> listarTodas() {
        return repository.findAll();
    }

    /** Busca uma matr�cula pelo ID */
    public Optional<Matricula> buscarPorId(Long id) {
        return repository.findById(id);
    }

    /** Monta a resposta detalhada com nome da pessoa e nome do curso */
    public MatriculaDetalhadaDTO montarDetalhada(Matricula matricula) {
        String nomePessoa = buscarNomePessoa(matricula.getPessoaId());
        String nomeCurso = buscarNomeCurso(matricula.getCursoId());

        return new MatriculaDetalhadaDTO(
                matricula.getId(),
                matricula.getPessoaId(),
                nomePessoa,
                matricula.getCursoId(),
                nomeCurso,
                matricula.getDataMatricula(),
                matricula.isAtivo()
        );
    }

    /** Lista matr�culas de uma pessoa espec�fica */
    public List<Matricula> listarPorPessoa(Long pessoaId) {
        return repository.findByPessoaId(pessoaId);
    }

    /** Lista matr�culas de um curso espec�fico */
    public List<Matricula> listarPorCurso(Long cursoId) {
        return repository.findByCursoId(cursoId);
    }

    /** Cria uma nova matr�cula */
    public Matricula salvar(Matricula matricula) {
        return repository.save(matricula);
    }

    /** Atualiza uma matr�cula existente */
    public Matricula atualizar(Long id, Matricula dados) {
        Matricula existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matr�cula n�o encontrada: " + id));
        existente.setPessoaId(dados.getPessoaId());
        existente.setCursoId(dados.getCursoId());
        existente.setDataMatricula(dados.getDataMatricula());
        existente.setAtivo(dados.isAtivo());
        return repository.save(existente);
    }

    /** Desativa uma matr�cula (soft delete) */
    public void desativar(Long id) {
        Matricula existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matr�cula n�o encontrada: " + id));
        existente.setAtivo(false);
        repository.save(existente);
    }

    /** Remove permanentemente uma matr�cula */
    public void excluir(Long id) {
        repository.deleteById(id);
    }

    private String buscarNomePessoa(Long pessoaId) {
        return buscarNomeCampo("http://localhost:8082/api/pessoas/" + pessoaId);
    }

    private String buscarNomeCurso(Long cursoId) {
        return buscarNomeCampo("http://localhost:8083/api/cursos/" + cursoId);
    }

    private String buscarNomeCampo(String url) {
        try {
            Map<?, ?> resposta = restTemplate.getForObject(url, Map.class);
            if (resposta == null) {
                return "indisponível";
            }

            Object nome = resposta.get("nome");
            return nome != null ? nome.toString() : "indisponível";
        } catch (HttpClientErrorException.NotFound e) {
            return "indisponível";
        } catch (RestClientException e) {
            // Fallback: retorna "indisponível" em vez de propagar a exceção
            // Assim o matricula-service não cai quando pessoa/curso-service estão offline
            return "indisponível";
        }
    }
}
