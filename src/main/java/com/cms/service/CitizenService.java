package com.cms.service;
import com.cms.dto.request.CitizenReqDto;
import com.cms.dto.response.CitizenResDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.CitizenMapper;
import com.cms.model.Citizen;
import com.cms.model.User;
import com.cms.repository.CitizenRepository;
import com.cms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CitizenService {

    private final CitizenRepository citizenRepository;
    private final UserRepository userRepository;

    public CitizenResDto add(CitizenReqDto citizenReqDto){

        User user = userRepository.fetchById(citizenReqDto.userId())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid User Id"));

        Citizen citizen = CitizenMapper.mapDtoToEntity(citizenReqDto);

        citizen.setUser(user);

        Citizen savedCitizen = citizenRepository.save(citizen);

        return CitizenMapper.mapEntityToDto(savedCitizen);
    }

    public List<CitizenResDto> getAll(int page, int size){

        Pageable pageable = PageRequest.of(page,size);

        List<Citizen> list = citizenRepository.fetchAll(pageable).getContent();

        return list.stream()
                .map(CitizenMapper::mapEntityToDto)
                .toList();
    }

    public CitizenResDto getById(long id){

        Citizen citizen = citizenRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Citizen Id Invalid"));

        return CitizenMapper.mapEntityToDto(citizen);
    }

    public void update(long id, CitizenReqDto citizenReqDto){

        Citizen citizenDB = citizenRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Citizen Id Invalid"));

        citizenDB.setAadharNum(citizenReqDto.aadharNum());

        citizenRepository.save(citizenDB);
    }

    public void delete(long id){

        Citizen citizen = citizenRepository.fetchById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Citizen Id Invalid"));

        citizen.setActive(false);

        citizenRepository.save(citizen);
    }

    public CitizenResDto getByUsername(String username) {

        Citizen citizen = citizenRepository
                .findByUserUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Citizen profile not found"
                        )
                );

        return CitizenMapper.mapEntityToDto(citizen);
    }
}
