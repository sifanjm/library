package com.ctos.dummy.library.repository;

import com.ctos.dummy.library.entity.Aisle;
import com.ctos.dummy.library.entity.Library;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AisleRepository extends JpaRepository<Aisle,Integer> {

    List<Aisle> findByLibrary(Library library);

    @Query("SELECT a FROM Aisle a WHERE a.aisleName = :aisleName AND a.library.libraryName = :libraryName")
    Optional<Aisle> findByAisleNameAndLibraryName(@Param("aisleName") String aisleName,
                                                  @Param("libraryName") String libraryName);
}
