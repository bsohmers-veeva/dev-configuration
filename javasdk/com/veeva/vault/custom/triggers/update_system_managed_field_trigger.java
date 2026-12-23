package com.veeva.vault.custom.triggers;

import com.veeva.vault.sdk.api.core.ServiceLocator;
import com.veeva.vault.sdk.api.core.ValueType;
import com.veeva.vault.sdk.api.core.VaultRuntimeException;
import com.veeva.vault.sdk.api.data.*;
import com.veeva.vault.sdk.api.core.VaultCollections;
import com.veeva.vault.sdk.api.core.BatchOperationError;
import com.veeva.vault.sdk.api.data.PositionalRecordId;
import com.veeva.vault.sdk.api.data.SaveRecordsResponse;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.stream.Stream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

@RecordTriggerInfo(object = "trigger__c",events = {RecordEvent.BEFORE_UPDATE})
public class update_system_managed_field_trigger implements RecordTrigger {
@Override
public void execute(RecordTriggerContext recordTriggerContext) {
StringBuilder sb = new StringBuilder();

RecordService recordService = ServiceLocator.locate(RecordService.class);
Record r1 = recordService.newRecord("testtrigger__c");
r1.setValue("name__v", "New Record - " + LocalDateTime.now().toString());

Record r2 = recordService.newRecordWithId("testtrigger__c","V7Q000000001001");
r2.setValue("name__v", "record2_" + LocalDateTime.now().toString());
List<Record> records = VaultCollections.asList(r1, r2);

recordService.batchSaveRecords(records)
.onErrors(batchOperationErrors ->
{
sb.append("ERRORS: ");
batchOperationErrors.stream().forEach(error -> {
String errMsg = error.getError().getMessage();
int errPosition = error.getInputPosition();
String name = records.get(errPosition).getValue("name__v", ValueType.STRING);
sb.append(name + " " + errMsg + " ");
});
})
.execute();

for (RecordChange inputRecord : recordTriggerContext.getRecordChanges()) {
inputRecord.getNew().setValue("link__sys", sb.toString());
}
}
}