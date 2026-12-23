package com.veeva.vault.custom.triggers.quality.easyroleassignment;

import com.veeva.vault.sdk.api.data.RecordEvent;
import com.veeva.vault.sdk.api.data.RecordTrigger;
import com.veeva.vault.sdk.api.data.RecordTriggerContext;
import com.veeva.vault.sdk.api.data.RecordTriggerInfo;
import com.veeva.vault.app.quality.sdk.api.EasyRoleAssignmentService;
import com.veeva.vault.sdk.api.core.ServiceLocator;

@RecordTriggerInfo(object = "lot_disposition__v", events = {
    RecordEvent.BEFORE_INSERT,
    RecordEvent.AFTER_INSERT,
    RecordEvent.BEFORE_UPDATE,
    RecordEvent.AFTER_UPDATE,
    RecordEvent.BEFORE_DELETE,
    RecordEvent.AFTER_DELETE
})
public class LotDispositionRecordTrigger implements RecordTrigger {

    @Override
    public void execute(RecordTriggerContext recordTriggerContext) {
        EasyRoleAssignmentService service = ServiceLocator.locate(EasyRoleAssignmentService.class);
        service.execute(recordTriggerContext);
    }
}