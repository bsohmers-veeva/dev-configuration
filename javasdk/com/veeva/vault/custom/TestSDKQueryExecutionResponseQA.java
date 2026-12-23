package com.veeva.vault.custom;

import com.veeva.vault.sdk.api.core.RollbackException;
import com.veeva.vault.sdk.api.core.ServiceLocator;
import com.veeva.vault.sdk.api.core.ValueType;
import com.veeva.vault.sdk.api.core.VaultCollections;
import com.veeva.vault.sdk.api.data.*;
import com.veeva.vault.sdk.api.query.*;

import java.util.List;
import java.util.stream.Stream;

@RecordTriggerInfo(object = "vqlquerybuilder__c", events = { RecordEvent.BEFORE_UPDATE })
public class TestSDKQueryExecutionResponseQA implements RecordTrigger {

    @Override
    public void execute (RecordTriggerContext recordTriggerContext) {
        cleanUp();
        QueryService qs = ServiceLocator.locate(QueryService.class);
        Query query = qs.newQueryBuilder().withSelect(VaultCollections
                .asList("id,name__v,created_by__v,created_date__v"))
                .withFrom("product__v").withWhere("id contains('cholecap')").
                        build();
        StringBuilder queryResult = new StringBuilder();
        StringBuilder count = new StringBuilder();
        StringBuilder queryString = new StringBuilder();

        QueryExecutionRequest request = qs.newQueryExecutionRequestBuilder().withQuery(query).build();
        qs.query(request)
                // define success handler
                .onSuccess(queryResponse -> {
                    count.append(queryResponse.getResultCount());
                    queryString.append(queryResponse.getQueryString());
                    queryResponse.streamResults().forEach(((item) -> {
                        queryResult.append(this.print_main_query_results(item));

                    }));
                }).execute();

        RecordService recordService = ServiceLocator.locate(RecordService.class);
        Record bRecord = recordService.newRecord("vqlquerybuilder__c");
        String aRec = "QueryExecutionResponsegetQueryString2";
        bRecord.setValue("name__v", aRec);
        bRecord.setValue("count__c", count.toString());
        bRecord.setValue("result__c", queryResult.toString());
        bRecord.setValue("querystring__c", queryString.toString());

        List<Record> list = VaultCollections.asList(bRecord);
        recordService.batchSaveRecords(list).onErrors(batchOperationErrors -> {
            batchOperationErrors.stream().forEach(error -> {
                String errMsg = error.getError().getMessage();
                int errPosition = error.getInputPosition();
                String name = list.get(errPosition).getValue("name__v", ValueType.STRING);
                throw new RollbackException("OPERATION_NOT_ALLOWED",
                        "Unable to create: " + name + " because of " + errMsg);
            });
        }).execute();
    }

    void cleanUp () {
        RecordService recordService = ServiceLocator.locate(RecordService.class);
        QueryService queryService = ServiceLocator.locate(QueryService.class);
        List list = VaultCollections.asList();
        QueryResponse queryResponse = queryService
                .query("select id from vqlquerybuilder__c where name__v ='QueryExecutionResponsegetQueryString2'");
        if (queryResponse.getResultCount() > 0) {
            queryResponse.streamResults().forEach((test) -> {
                Record r = recordService.newRecordWithId("vqlquerybuilder__c", test.getValue("id", ValueType.STRING));
                list.add(r);
            });
            recordService.batchDeleteRecords(list).onErrors(batchOperationErrors -> {
                batchOperationErrors.toString();
            }).execute();
        }
    }

    String print_main_query_results (QueryExecutionResult r) {
        StringBuilder sb = new StringBuilder().
                append(r.getValue("id", ValueType.STRING)).append(", ").
                append(r.getValue("name__v", ValueType.STRING)).append(", ").
               append(r.getValue("created_by__v", ValueType.STRING)).append(", ").
               append(r.getValue("created_date__v", ValueType.DATETIME));
        return sb.toString();
    }
    }