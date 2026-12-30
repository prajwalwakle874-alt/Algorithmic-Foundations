package com.Marvellous.MarvellousFullstackPortal.Repository;

import com.Marvellous.MarvellousFullstackPortal.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BatchEntryRepository extends MongoRepository<BatchEntry , ObjectId>
{
    //Nothing
}
