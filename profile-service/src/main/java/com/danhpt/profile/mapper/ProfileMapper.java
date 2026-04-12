package com.danhpt.profile.mapper;

import org.mapstruct.Mapper;

import com.danhpt.profile.dto.request.RegistrationRequest;
import com.danhpt.profile.dto.response.ProfileResponse;
import com.danhpt.profile.entity.Profile;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    Profile toProfile(RegistrationRequest request);

    ProfileResponse toProfileResponse(Profile profile);
}
