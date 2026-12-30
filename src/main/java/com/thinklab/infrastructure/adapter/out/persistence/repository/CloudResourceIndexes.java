package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). The same resource reported twice, even at once, is one
 * resource (ADR-030). The second serves the list, and the third removes a terminated resource at the moment it says.
 */
@Singleton
public class CloudResourceIndexes implements DeclaredIndexes {

    @Override
    public String collection() {
        return CloudResourceMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "provider", "accountId", "externalId"),
                        new IndexOptions().name("organisationId_1_provider_1_accountId_1_externalId_1").unique(true)),
                new IndexModel(Indexes.compoundIndex(Indexes.ascending("organisationId"), Indexes.descending("lastSeenAt")),
                        new IndexOptions().name("organisationId_1_lastSeenAt_-1")),
                new IndexModel(Indexes.ascending("purgeAt"), new IndexOptions().name("purgeAt_1").expireAfter(0L, TimeUnit.SECONDS)));
    }
}
