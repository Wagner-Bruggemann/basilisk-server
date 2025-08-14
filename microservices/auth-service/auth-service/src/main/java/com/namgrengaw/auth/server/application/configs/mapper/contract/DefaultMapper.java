package com.namgrengaw.auth.server.application.configs.mapper.contract;

public interface DefaultMapper<T,D,E> {

    T domainFromDto(D dto);
    T domainFromEntity(E entity);
    D dtoFromDomain(T domain);
    E entityFromDomain(T domain);

}
