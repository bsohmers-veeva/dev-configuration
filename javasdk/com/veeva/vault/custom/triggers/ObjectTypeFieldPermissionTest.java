package com.veeva.vault.custom.triggers;

import com.veeva.vault.sdk.api.core.ServiceLocator;
import com.veeva.vault.sdk.api.core.ValueType;
import com.veeva.vault.sdk.api.core.VaultRuntimeException;
import com.veeva.vault.sdk.api.data.PositionalRecordId;
import com.veeva.vault.sdk.api.data.Record;
import com.veeva.vault.sdk.api.data.RecordChange;
import com.veeva.vault.sdk.api.data.RecordEvent;
import com.veeva.vault.sdk.api.data.RecordTrigger;
import com.veeva.vault.sdk.api.data.RecordService;
import com.veeva.vault.sdk.api.data.RecordTriggerContext;
import com.veeva.vault.sdk.api.data.RecordTriggerInfo;
import com.veeva.vault.sdk.api.runas.RunAs;
import com.veeva.vault.sdk.api.runas.RunAsUser;
import com.veeva.vault.sdk.api.core.VaultCollections;
import com.veeva.vault.sdk.api.core.BatchOperationError;
import com.veeva.vault.sdk.api.core.VaultRuntimeException;
import com.veeva.vault.sdk.api.data.PositionalRecordId;
import com.veeva.vault.sdk.api.data.SaveRecordsResponse;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.stream.Stream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

//@RunAs(RunAsUser.CURRENT)
@RecordTriggerInfo(object = "objecttype__c",events = {RecordEvent.BEFORE_UPDATE})
public class ObjectTypeFieldPermissionTest implements RecordTrigger {
@Override
public void execute(RecordTriggerContext recordTriggerContext) {
StringBuilder sb = new StringBuilder();

RecordService recordService = ServiceLocator.locate(RecordService.class);
Record r1 = recordService.newRecord("objecttype__c");
r1.setValue("name__v", "record1_" + LocalDateTime.now().toString());
r1.setValue("object_type__v","OOT000000010N02");
//r1.setValue("text__c","cathytest");
Record r2 = recordService.newRecord("objecttype__c");
r2.setValue("name__v", "record2_" + LocalDateTime.now().toString());
List<Record> records = VaultCollections.asList(r1, r2);

recordService.batchSaveRecords(records).ignoreErrors()
        .execute();

for (RecordChange inputRecord : recordTriggerContext.getRecordChanges()) {
    inputRecord.getNew().setValue("result__c", sb.toString());
}
}
}