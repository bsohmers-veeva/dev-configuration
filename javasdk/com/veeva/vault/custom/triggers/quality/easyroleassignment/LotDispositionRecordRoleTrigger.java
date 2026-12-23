package com.veeva.vault.custom.triggers.quality.easyroleassignment;

import com.veeva.vault.sdk.api.role.RecordRoleEvent;
import com.veeva.vault.sdk.api.role.RecordRoleTrigger;
import com.veeva.vault.sdk.api.role.RecordRoleTriggerContext;
import com.veeva.vault.sdk.api.role.RecordRoleTriggerInfo;
import com.veeva.vault.app.quality.sdk.api.EasyRoleAssignmentService;
import com.veeva.vault.sdk.api.core.ServiceLocator;

@RecordRoleTriggerInfo(object = "lot_disposition__v", events = {RecordRoleEvent.BEFORE})
public class LotDispositionRecordRoleTrigger implements RecordRoleTrigger {

    @Override
    public void execute(RecordRoleTriggerContext recordRoleTriggerContext) {
        EasyRoleAssignmentService service = ServiceLocator.locate(EasyRoleAssignmentService.class);
        service.execute(recordRoleTriggerContext);
    }
}