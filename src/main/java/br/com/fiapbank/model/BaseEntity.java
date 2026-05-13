package br.com.fiapbank.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

// classe base de todas as entidades: garante id unico (UUID) e
// data de criacao. cada entidade herda igualdade por id.
public abstract class BaseEntity {

    private final UUID id;
    private final LocalDate dataCriacao;

    protected BaseEntity() {
        this.id = UUID.randomUUID();
        this.dataCriacao = LocalDate.now();
    }

    public UUID getId() {
        return id;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return Boolean.TRUE;
        if (obj == null || getClass() != obj.getClass()) return Boolean.FALSE;
        BaseEntity outra = (BaseEntity) obj;
        return Objects.equals(id, outra.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
