
package com.poultry.service.impl;

import com.poultry.model.Entry;
import com.poultry.model.Customer;
import com.poultry.repository.EntryRepository;
import com.poultry.repository.CustomerRepository;
import com.poultry.service.EntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntryServiceImpl implements EntryService {

    @Autowired
    private EntryRepository entryRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }

    @Override
    public Entry getEntryById(Long id) {
        return entryRepository.findById(id).orElse(null);
    }

    @Override
    public Entry saveEntry(Entry entry) {
        if (entry.getCustomer() != null && entry.getCustomer().getId() != null) {
            Customer existingCustomer = customerRepository
                .findById(entry.getCustomer().getId())
                .orElseThrow(() -> new IllegalArgumentException("Customer ID not found: " + entry.getCustomer().getId()));
            entry.setCustomer(existingCustomer);
        } else {
            throw new IllegalArgumentException("Customer ID is required.");
        }
        return entryRepository.save(entry);
    }

    @Override
    public Entry updateEntry(Long id, Entry entry) {
        entry.setId(id);
        return saveEntry(entry);
    }

    @Override
    public void deleteEntry(Long id) {
        entryRepository.deleteById(id);
    }
}
