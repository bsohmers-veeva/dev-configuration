//
package com.veeva.vault.custom;

import com.veeva.vault.sdk.api.core.ValueType;
import com.veeva.vault.sdk.api.queue.Message;
import com.veeva.vault.sdk.api.queue.MessageAttributeValueType;
import com.veeva.vault.sdk.api.queue.MessageContext;
import com.veeva.vault.sdk.api.queue.MessageProcessor;
import com.veeva.vault.sdk.api.queue.MessageProcessorInfo;
import com.veeva.vault.sdk.api.core.ServiceLocator;
import com.veeva.vault.sdk.api.core.ValueType;
import com.veeva.vault.sdk.api.core.VaultCollections;
import com.veeva.vault.sdk.api.data.*;
import java.util.List;

@MessageProcessorInfo()
public class ObjectMetadata_MP implements MessageProcessor {
 @Override
 public void execute(MessageContext context) {
	RecordService recordService = ServiceLocator.locate(RecordService.class);
    ObjectMetadataService objectMetadataService= ServiceLocator.locate(ObjectMetadataService.class);
    String object_name = "weblink__c";
//Fetch multiple fields with filter
ObjectFieldCollectionRequest.Builder builder = objectMetadataService.newFieldCollectionRequestBuilder();

    ObjectFieldCollectionResponse result = objectMetadataService.getFields(builder.withObjectName(object_name).withFieldFilter(builder.newFieldFilterBuilder().withUnique(false).withRequired(true).build()).build());

    StringBuilder sb = new StringBuilder();
    result.streamFields().forEach(field-> sb.append(field.getName()+ " | "));
    int totalFieldCount = result.getFieldCount();
    sb.append("TotalFieldCount: " + totalFieldCount);

		Record r3 = recordService.newRecord("message_processor__c");
		r3.setValue("name__v", "20200121");
        r3.setValue("link__sys", sb.toString());
        List<Record> recordList2 = VaultCollections.asList(r3);
        recordService.batchSaveRecords(recordList2).ignoreErrors().execute();
        }      
    }