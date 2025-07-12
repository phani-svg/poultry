
package com.poultry.controller;

import com.poultry.model.Entry;
import com.poultry.service.EntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entries")
public class EntryController {

    @Autowired
    private EntryService entryService;

    @GetMapping
    public List<Entry> getAllEntries() {
        return entryService.getAllEntries();
    }

    @GetMapping("/{id}")
    public Entry getEntryById(@PathVariable Long id) {
        return entryService.getEntryById(id);
    }

    @PostMapping
    public ResponseEntity<Entry> addEntry(@RequestBody Entry entry) {
        // Debug log
        System.out.println("Received Entry: " + entry);
        System.out.println("Customer: " + entry.getCustomer());

        Entry saved = entryService.saveEntry(entry);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }



    @PutMapping("/{id}")
    public Entry updateEntry(@PathVariable Long id, @RequestBody Entry entry) {
        return entryService.updateEntry(id, entry);
    }

    @DeleteMapping("/{id}")
    public void deleteEntry(@PathVariable Long id) {
        entryService.deleteEntry(id);
    }
}
