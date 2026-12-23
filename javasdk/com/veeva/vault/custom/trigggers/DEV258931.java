package com.veeva.vault.custom.trigggers;

import com.veeva.vault.sdk.api.core.RollbackException;
import com.veeva.vault.sdk.api.data.RecordEvent;
import com.veeva.vault.sdk.api.data.RecordTrigger;
import com.veeva.vault.sdk.api.data.RecordTriggerContext;
import com.veeva.vault.sdk.api.data.RecordTriggerInfo;
import com.veeva.vault.sdk.api.core.ServiceLocator;
import com.veeva.vault.sdk.api.core.VaultRuntimeException;
import com.veeva.vault.sdk.api.data.RecordChange;
import com.veeva.vault.sdk.api.data.DeleteRecordsResponse;
import com.veeva.vault.sdk.api.core.VaultCollections;
import com.veeva.vault.sdk.api.core.ValueType;
import com.veeva.vault.sdk.api.core.BatchOperationError;
import com.veeva.vault.sdk.api.data.PositionalRecordId;
import com.veeva.vault.sdk.api.data.RecordChange;
import com.veeva.vault.sdk.api.data.Record;
import com.veeva.vault.sdk.api.data.RecordService;
import com.veeva.vault.sdk.api.data.SaveRecordsResponse;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

@RecordTriggerInfo(object = "dev258931__c", events = {RecordEvent.BEFORE_DELETE})
public class DEV258931 implements RecordTrigger {

    public void execute(RecordTriggerContext recordTriggerContext) {
		      StringBuilder sb = new StringBuilder();
          try {
		      RecordService recordService = ServiceLocator.locate(RecordService.class);
			  Record r1 = recordService.newRecordWithId("dev258931__c","V34000000000101");
			  Record r2 = recordService.newRecordWithId("dev258931__c","V34000000000201");
 			  recordService.batchDeleteRecords(VaultCollections.asList(r1,r2));
				} catch (VaultRuntimeException e){
				sb.append(e.getMessage());
			}
			}

			}