package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.JournalEntry2;
import net.engineeringdigest.journalApp.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/journal2")
public class JournalEntryController2 {

   @Autowired
   private JournalEntryService journalEntryService;

   @PostMapping
   public boolean creatEntry(@RequestBody JournalEntry2 myentry){

        journalEntryService.saveEnty(myentry);
        return true;
   }

@GetMapping("/shihab")
public String shihab(){
       return "shihab";
}


    @GetMapping
    public List<JournalEntry2> getAll(){
      return null;

    }



    @GetMapping("/id/{myid}")
    public JournalEntry2 getJournalEntrybyID(@PathVariable long myid){
        return null;

    }

    @DeleteMapping("/id/{id}")
    public JournalEntry2 deleteEntybyid(@PathVariable long id){
        return null;
    }

    @PutMapping("/id/{id}")
    public JournalEntry2 updateEntry(@PathVariable long id, @RequestBody JournalEntry2 myentry){
        return null;
    }
}
