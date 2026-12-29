package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;


@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    public Profile getProfile(int id)
    {
        return profileRepository.findById(id).orElse(null);
    }

    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }

    public Profile update(int profileId, Profile profile)
    {
        Profile existing = profileRepository.findById(profileId).orElseThrow();

        if(existing == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        existing.setAddress(profile.getAddress());
        existing.setCity(profile.getCity());
        existing.setEmail(profile.getEmail());
        existing.setFirstName(profile.getFirstName());
        existing.setLastName(profile.getLastName());
        existing.setPhone(profile.getPhone());
        existing.setState(profile.getState());
        existing.setZip(profile.getZip());

        return profileRepository.save(existing);
    }
}
