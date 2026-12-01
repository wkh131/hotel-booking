package com.github.wkh131.hotelbooking.listing.v1.common.dtoproto;

public interface DtoMapper<T> {
    /**
     * Creates a domain model object from rModel with the specified name.
     * @param rModel the original domain model object.
     * @param name the name to use.
     * @return the modified domain object model.
     */
    T withName(T rModel, String name);
}
