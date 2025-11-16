package com.ctos.dummy.library.service;

import com.ctos.dummy.library.entity.Aisle;
import com.ctos.dummy.library.entity.Book;
import com.ctos.dummy.library.entity.Library;
import com.ctos.dummy.library.repository.AisleRepository;
import com.ctos.dummy.library.repository.BookRepository;
import com.ctos.dummy.library.repository.LibraryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class LibraryService {

    private final LibraryRepository libraryRepository;
    private final AisleRepository aisleRepository;
    private final BookRepository bookRepository;


    @Transactional(readOnly = true)
    public List<Aisle> getAllAislesByLibrary(Integer libraryId) {
        Library library = libraryRepository.findById(libraryId)
                .orElseThrow(() -> new RuntimeException("Library not found with id: " + libraryId));

        return aisleRepository.findByLibrary(library);
    }


    @Transactional(readOnly = true)
    public List<Aisle> getAllAislesByLibraryName(String libraryName) {
        Library library = libraryRepository.findByLibraryName(libraryName)
                .orElseThrow(() -> new RuntimeException("Library not found with name: " + libraryName));

        return aisleRepository.findByLibrary(library);
    }


    @Transactional
    public Library saveLibrary(Library library) {
        if (library.getAisles() != null && !library.getAisles().isEmpty()) {
            library.getAisles().forEach(aisle -> {
                aisle.setLibrary(library);
                if (aisle.getBooks() != null && !aisle.getBooks().isEmpty()) {
                    aisle.getBooks().forEach(book -> {
                        if (!book.getAisles().contains(aisle)) {
                            book.getAisles().add(aisle);
                        }
                    });
                }
            });
        }

        return libraryRepository.save(library);
    }


    @Transactional
    public Library updateLibrary(Integer libraryId, Library updatedLibrary) {
        Library existingLibrary = libraryRepository.findById(libraryId)
                .orElseThrow(() -> new RuntimeException("Library not found with id: " + libraryId));


        existingLibrary.setLibraryName(updatedLibrary.getLibraryName());


        if (updatedLibrary.getAisles() != null) {

            existingLibrary.getAisles().clear();


            updatedLibrary.getAisles().forEach(aisle -> {
                aisle.setLibrary(existingLibrary);
                existingLibrary.getAisles().add(aisle);

                if (aisle.getBooks() != null) {
                    aisle.getBooks().forEach(book -> {
                        if (!book.getAisles().contains(aisle)) {
                            book.getAisles().add(aisle);
                        }
                    });
                }
            });
        }

        return libraryRepository.save(existingLibrary);
    }


    @Transactional(readOnly = true)
    public List<Book> getAllBooksByAisle(Integer aisleId) {
        Aisle aisle = aisleRepository.findById(aisleId)
                .orElseThrow(() -> new RuntimeException("Aisle not found with id: " + aisleId));

        return bookRepository.findByAisle(aisle);
    }


    @Transactional(readOnly = true)
    public List<Book> getAllBooksByAisleNameAndLibraryName(String aisleName, String libraryName) {
        Aisle aisle = aisleRepository.findByAisleNameAndLibraryName(aisleName, libraryName)
                .orElseThrow(() -> new RuntimeException(
                        "Aisle not found with name: " + aisleName + " in library: " + libraryName));

        return bookRepository.findByAisle(aisle);
    }


    @Transactional(readOnly = true)
    public List<Library> getAllLibraries() {
        return libraryRepository.findAll();
    }


    @Transactional(readOnly = true)
    public Optional<Library> getLibraryById(Integer libraryId) {
        return libraryRepository.findById(libraryId);
    }


    @Transactional(readOnly = true)
    public List<Library> searchLibrariesByName(String name) {
        return libraryRepository.findByLibraryNameContaining(name);
    }

}
