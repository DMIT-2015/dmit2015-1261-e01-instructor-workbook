package pubs.batch.listener;

import common.ejb.EmailSessionBean;
import jakarta.batch.api.listener.JobListener;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@Dependent
public class PubsETLTaskJobListener implements JobListener {

    @Inject
    private EmailSessionBean emailSessionBean;

    @Override
    public void beforeJob() throws Exception {
        System.out.println("Batch job started");
    }

    @Override
    public void afterJob() throws Exception {
        System.out.println("Batch job completed");
        // Use emailSessionBean to send email

    }
}
