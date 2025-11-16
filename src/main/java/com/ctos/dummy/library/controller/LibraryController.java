package com.ctos.dummy.library.controller;

import com.ctos.dummy.library.entity.Book;
import com.ctos.dummy.library.entity.Library;
import com.ctos.dummy.library.service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libraries")
@RequiredArgsConstructor
public class LibraryController {
    private final LibraryService libraryService;


    @GetMapping("/books/natural-history")
    public ResponseEntity<List<Book>> getBooksFromNaturalHistoryAisle() {
        try {
            List<Book> books = libraryService.getAllBooksByAisleNameAndLibraryName(
                    "NATURAL HISTORY",
                    "CENTRAL LIBRARY"
            );
            return ResponseEntity.ok(books);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    //allbooks
    @GetMapping("/books")
    public ResponseEntity<List<Book>> getBooksByAisleAndLibrary(
            @RequestParam String aisleName,
            @RequestParam String libraryName) {
        try {
            List<Book> books = libraryService.getAllBooksByAisleNameAndLibraryName(
                    aisleName,
                    libraryName
            );
            return ResponseEntity.ok(books);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    //save
    @PostMapping
    public ResponseEntity<Library> saveLibrary(@RequestBody Library library) {
        try {
            Library savedLibrary = libraryService.saveLibrary(library);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedLibrary);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    //update
    @PutMapping("/{libraryId}")
    public ResponseEntity<Library> updateLibrary(
            @PathVariable Integer libraryId,
            @RequestBody Library library) {
        try {
            Library updatedLibrary = libraryService.updateLibrary(libraryId, library);
            return ResponseEntity.ok(updatedLibrary);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
