package ntt.cv.europass.service;

import ntt.cv.europass.entity.Project;
import ntt.cv.europass.repository.ProjectRepository;
import org.springframework.stereotype.Service;

@Service
public class ProjectService extends MainService<Project> {

    public ProjectService(ProjectRepository repository) {
        super(repository);
    }
}
