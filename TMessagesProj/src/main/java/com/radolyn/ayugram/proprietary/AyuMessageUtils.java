package com.radolyn.ayugram.proprietary;

import com.radolyn.ayugram.database.entities.AyuMessageBase;
import com.radolyn.ayugram.database.entities.EditedMessage;
import com.radolyn.ayugram.messages.AyuSavePreferences;
import org.telegram.tgnet.TLRPC;

/**
 * Basic text/metadata mapper for message-history records.
 * Media serialization from the omitted proprietary implementation is not
 * reproduced here, so media attachments are not preserved in history views.
 */
public final class AyuMessageUtils {
    private AyuMessageUtils() { }

    public static void map(AyuSavePreferences source, AyuMessageBase target) {
        if (source == null || target == null) {
            return;
        }

        TLRPC.Message message = source.getMessage();
        target.userId = source.getUserId();
        target.dialogId = source.getDialogId();
        target.topicId = source.getTopicId();
        target.messageId = source.getMessageId();
        target.entityCreateDate = source.getRequestCatchTime();

        if (message != null) {
            target.date = message.date;
            target.flags = message.flags;
            target.editDate = message.edit_date;
            target.views = message.views;
            target.groupedId = message.grouped_id;
            target.text = message.message;
        }
    }

    public static void mapMedia(AyuSavePreferences source, AyuMessageBase target, boolean copyMedia) {
        // Media serialization is intentionally unavailable in this compatibility build.
    }

    public static void map(EditedMessage source, TLRPC.Message target, int account) {
        if (source == null || target == null) {
            return;
        }

        target.id = source.messageId;
        target.dialog_id = source.dialogId;
        target.date = source.date;
        target.flags = source.flags;
        target.edit_date = source.editDate;
        target.views = source.views;
        target.grouped_id = source.groupedId;
        target.message = source.text == null ? "" : source.text;
        if (target.media == null) {
            target.media = new TLRPC.TL_messageMediaEmpty();
        }
    }

    public static void mapMedia(EditedMessage source, TLRPC.Message target) {
        // Media serialization is intentionally unavailable in this compatibility build.
    }
}
