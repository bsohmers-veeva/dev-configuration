package com.veeva.vault.custom.triggers;

import com.veeva.vault.sdk.api.core.ServiceLocator;
import com.veeva.vault.sdk.api.data.RecordEvent;
import com.veeva.vault.sdk.api.data.RecordTrigger;
import com.veeva.vault.sdk.api.data.RecordTriggerContext;
import com.veeva.vault.sdk.api.data.RecordTriggerInfo;
import com.veeva.vault.sdk.api.queue.Message;
import com.veeva.vault.sdk.api.queue.PutMessageResponse;
import com.veeva.vault.sdk.api.queue.QueueService;

@RecordTriggerInfo(object = "message_processor__c", events = {RecordEvent.BEFORE_UPDATE})
public class messageProcessor_tg implements RecordTrigger {

public void execute(RecordTriggerContext recordTriggerContext) {
    QueueService queueService = ServiceLocator.locate(QueueService.class);
    Message message = queueService.newMessage("qlocal1__c");
    PutMessageResponse putMessageResponse = queueService.putMessage(message);
}
}