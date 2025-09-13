package com.example.demo.app.service;

import com.example.demo.app.domain.Cliente;
import com.example.demo.app.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    public Cliente salvar(Cliente cliente) {
        return repo.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return repo.findAll();
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public Optional<Cliente> atualizar(Long id, Cliente clienteAtualizado) {
        return repo.findById(id).map(existente -> {
            existente.setNome(clienteAtualizado.getNome());
            existente.setEmail(clienteAtualizado.getEmail());
            existente.setIdade(clienteAtualizado.getIdade());
            return repo.save(existente);
        });
    }

    public boolean remover(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
