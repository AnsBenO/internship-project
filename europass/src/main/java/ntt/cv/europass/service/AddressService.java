package ntt.cv.europass.service;

import ntt.cv.europass.entity.Address;
import ntt.cv.europass.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressService extends MainService<Address> {

    private final CityService cityService;

    public AddressService(JpaRepository<Address, Long> repository, CityService cityService) {
        super(repository);
        this.cityService = cityService;
    }

    @Override
    public Address save(Address entity) {
        if (entity == null) {
            return null;
        }
        City city = cityService.save(entity.getCity());
        entity.setCity(city);
        return super.save(entity);
    }
}