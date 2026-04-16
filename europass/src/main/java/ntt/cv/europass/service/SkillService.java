package ntt.cv.europass.service;

import ntt.cv.europass.entity.Skill;
import ntt.cv.europass.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SkillService extends MainService<Skill> {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository repository, SkillRepository skillRepository) {
        super(repository);
        this.skillRepository = skillRepository;
    }

    @Override
    public List<Skill> saveMultiple(List<Skill> entities) {
        List<Skill> skills = new ArrayList<>();
        for (Skill skill : entities) {
            skills.add(skill);
            skillRepository.save(skill);
        }
        return skills;
    }
}