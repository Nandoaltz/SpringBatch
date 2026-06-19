package br.com.nandoaltz.batchtesteimpl.config;

import br.com.nandoaltz.batchtesteimpl.entity.Ticket;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
public class TicketBatchConfiguration {

    @Bean
    public JdbcBatchItemWriter<Ticket> itemWriter(DataSource dataSource){
        return new JdbcBatchItemWriterBuilder<Ticket>()
                .dataSource(dataSource)
                .sql("""
                        insert into ticket(nome,descricao) values (:nome,:descricao)
                        """)
                .itemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>())
                .build();
    }

    @Bean
    public ItemReader<Ticket> itemReader(){
        return new FlatFileItemReaderBuilder<Ticket>()
                .name("tickets-coletados")
                .resource(new FileSystemResource("files/tickets.csv"))
                .delimited()
                .delimiter(";")
                .names("nome", "descricao")
                .targetType(Ticket.class)
                .build();
    }

    @Bean
    public Step passoInicial(JobRepository jobRepository,
                             ItemReader<Ticket> itemReader,
                             ItemWriter<Ticket> itemWriter,
                             PlatformTransactionManager platformTransactionManager){
        return new StepBuilder(jobRepository)
                .<Ticket, Ticket>chunk(100)
                .reader(itemReader)
                .writer(itemWriter)
                .transactionManager(platformTransactionManager)
                .build();
    }

    @Bean
    public Job job(JobRepository jobRepository, Step passoInicial){
        return new JobBuilder(jobRepository)
                .start(passoInicial)
                .incrementer(new RunIdIncrementer())
                .build();
    }

}
