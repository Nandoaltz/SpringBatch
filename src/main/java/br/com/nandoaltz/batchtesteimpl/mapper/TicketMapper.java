package br.com.nandoaltz.batchtesteimpl.mapper;

import br.com.nandoaltz.batchtesteimpl.entity.Ticket;
import org.springframework.batch.infrastructure.item.file.mapping.FieldSetMapper;
import org.springframework.batch.infrastructure.item.file.transform.FieldSet;
import org.springframework.validation.BindException;

public class TicketMapper implements FieldSetMapper {
    @Override
    public Object mapFieldSet(FieldSet fieldSet) throws BindException {
        Ticket ticket = new Ticket();
        ticket.setNome(fieldSet.readString("nome"));
        ticket.setDescricao(fieldSet.readString("descricao"));
        return null;
    }
}
