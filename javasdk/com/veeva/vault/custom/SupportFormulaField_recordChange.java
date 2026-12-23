package com.veeva.vault.custom;


import com.veeva.vault.sdk.api.core.VaultCollections;
import com.veeva.vault.sdk.api.core.ValueType;
import com.veeva.vault.sdk.api.core.ServiceLocator;
import com.veeva.vault.sdk.api.data.ReadRecordsResponse;
import com.veeva.vault.sdk.api.data.Record;
import com.veeva.vault.sdk.api.data.RecordChange;
import com.veeva.vault.sdk.api.data.RecordEvent;
import com.veeva.vault.sdk.api.data.RecordService;
import com.veeva.vault.sdk.api.data.RecordTrigger;
import com.veeva.vault.sdk.api.data.RecordTriggerContext;
import com.veeva.vault.sdk.api.data.RecordTriggerInfo;
import java.math.BigDecimal;

@RecordTriggerInfo(object = "formula_object__c",events = {RecordEvent.BEFORE_UPDATE})
public class SupportFormulaField_recordChange implements RecordTrigger {
@Override
public void execute(RecordTriggerContext recordTriggerContext) {
    StringBuilder sb = new StringBuilder();
    RecordService recordService = ServiceLocator.locate(RecordService.class);
    for (RecordChange change : recordTriggerContext.getRecordChanges()) {
        Record r = change.getNew();
        r.setValue("number__c",new BigDecimal("112"));

        sb.append(r.getValue("formula_text__c", ValueType.STRING) + " | ");
        sb.append(r.getValue("formula_number__c", ValueType.NUMBER) + " | ");
        sb.append(r.getValue("formula_boolean__c", ValueType.BOOLEAN) + " | ");
        sb.append(r.getValue("formula_date__c", ValueType.DATE) + " | ");
        sb.append(r.getValue("formula_datetime__c", ValueType.DATETIME) + " | ");
        sb.append(r.getValue("formula_icon__c", ValueType.STRING) + " | ");
        sb.append(r.getValue("formula_link__c", ValueType.STRING) + " | ");
        sb.append(r.getValue("formula_currency__c", ValueType.NUMBER) + " | ");
        r.setValue("link__sys", sb.toString());
    };

}
}