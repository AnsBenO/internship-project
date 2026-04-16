package ntt.cv.europass.service;

import ntt.cv.europass.entity.Certificate;
import ntt.cv.europass.repository.CertificateRepository;
import org.springframework.stereotype.Service;

@Service
public class CertificateService extends MainService<Certificate> {

    public CertificateService(CertificateRepository repository) {
        super(repository);
    }

}