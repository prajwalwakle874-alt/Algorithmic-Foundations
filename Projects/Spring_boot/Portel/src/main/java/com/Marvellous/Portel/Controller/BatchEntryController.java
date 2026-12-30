package com.Marvellous.Portel.Controller;

import com.Marvellous.Portel.Entity.BatchEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
@RequestMapping("/batches")
public class BatchEntryController
{
    private HashMap<Long, BatchEntry> batchentries = new HashMap<>();

    @GetMapping
    public ArrayList<BatchEntry> getAll()
    {
        return new ArrayList<>(batchentries.values());
    }

    @PostMapping
    public String createEntry(@RequestBody BatchEntry myentry)
    {
        batchentries.put(myentry.getId(), myentry);

        return "Batch Information gets Successfully inserted";
    }

    // http://localhost:8080/batch/id/3
    @DeleteMapping("/id/(myid)")
    public void deleteByid(@PathVariable Long myid)
    {
        batchentries.remove(myid);
    }

    @PutMapping("/id/(myid)")
    public void updateentry(@PathVariable Long myid,@RequestBody BatchEntry myentry)
    {
        myentry.setId(myid);
        batchentries.put(myid,myentry);

    }
}
