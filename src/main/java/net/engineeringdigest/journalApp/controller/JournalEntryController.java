package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> JournalEntries=new HashMap<>();


    @GetMapping
    public List<JournalEntry> getAll(){
      return new ArrayList<>(JournalEntries.values());

    }

   @PostMapping
   public boolean creatEntry(@RequestBody JournalEntry myentry){
        JournalEntries.put(myentry.getId(), myentry);
        return true;
    }

    @GetMapping("/id/{myid}")
    public JournalEntry getJournalEntrybyID(@PathVariable long myid){
        return JournalEntries.get(myid);

    }

    @DeleteMapping("/id/{id}")
    public JournalEntry deleteEntybyid(@PathVariable long id){
        return JournalEntries.remove(id);
    }

    @PutMapping("/id/{id}")
    public JournalEntry updateEntry(@PathVariable long id, @RequestBody JournalEntry myentry){
        return JournalEntries.put(id, myentry);
    }
}
