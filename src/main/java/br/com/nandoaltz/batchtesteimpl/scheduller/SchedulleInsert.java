package br.com.nandoaltz.batchtesteimpl.scheduller;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.InvalidJobParametersException;
import org.springframework.batch.core.launch.JobInstanceAlreadyExistsException;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.launch.NoSuchJobException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Properties;

@Component
@RequiredArgsConstructor
public class SchedulleInsert {

    private final JobOperator jobOperator;
    private final Job job;

    @Scheduled(fixedDelay = 50000)
    public void salvarNoBanco(){

        try{
            Properties parameters = new Properties();
            parameters.setProperty("timestamp", String.valueOf(System.currentTimeMillis()));

            jobOperator.start("job", parameters);

        } catch (JobInstanceAlreadyExistsException e) {
            throw new RuntimeException(e);
        } catch (NoSuchJobException e) {
            throw new RuntimeException(e);
        } catch (InvalidJobParametersException e) {
            throw new RuntimeException(e);
        }

    }

}
