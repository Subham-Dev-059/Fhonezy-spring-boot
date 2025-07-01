package com.example.fhonezy.AllConfig;

import com.example.fhonezy.Dto.StoreSummaryDto;
import com.example.fhonezy.Dto.UserDto;
import com.example.fhonezy.Entities.User;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Set;
import java.util.stream.Collectors;

@Configuration
public class ModelMapperConfig {

//    @Bean
//    public ModelMapper getModelMapper(){
//        return new ModelMapper();
//    }
@Bean
public ModelMapper modelMapper() {
    ModelMapper modelMapper = new ModelMapper();
//    modelMapper.getConfiguration()
//            .setFieldMatchingEnabled(true)
//            .setFieldAccessLevel(org.modelmapper.config.Configuration.AccessLevel.PRIVATE)
//            .setSkipNullEnabled(true)
//            .setAmbiguityIgnored(true);
//    modelMapper.createTypeMap(User.class, UserDto.class)
//            .addMappings(mapper -> mapper.skip(UserDto::setStores))
//            .setPostConverter(context -> {
//                User source = context.getSource();
//                UserDto destination = context.getDestination();
//                if (source.getStores() != null) {
//                    Set<StoreSummaryDto> summaries = source.getStores().stream()
//                            .map(store -> StoreSummaryDto.builder()
//                                    .id(store.getId())
//                                    .storeName(store.getStoreName())
//                                    .storeSlug(store.getStoreSlug())
//                                    .isActive(store.isActive())
//                                    .build())
//                            .collect(Collectors.toSet());
//                    destination.setStores(summaries);
//                }
//                return context.getDestination();
//            });
    return modelMapper;
}

}
