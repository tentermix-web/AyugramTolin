package com.radolyn.ayugram.proprietary;

import android.util.Pair;
import android.util.SparseArray;
import org.telegram.messenger.MessageObject;
import java.util.ArrayList;

/**
 * Compatibility implementation for the optional deleted-message history hook.
 * This source tree does not include the proprietary network interception code.
 * The adapter preserves message-range calculations but deliberately does not
 * claim to recover messages deleted by other participants.
 */
public final class AyuHistoryHook {
    private AyuHistoryHook() { }

    public static Pair<Integer, Integer> getMinAndMaxIds(ArrayList<MessageObject> messages) {
        if (messages == null || messages.isEmpty()) {
            return new Pair<>(0, 0);
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (MessageObject message : messages) {
            if (message != null) {
                int id = message.getId();
                min = Math.min(min, id);
                max = Math.max(max, id);
            }
        }

        if (min == Integer.MAX_VALUE || max == Integer.MIN_VALUE) {
            return new Pair<>(0, 0);
        }
        return new Pair<>(min, max);
    }

    public static void doHook(
            int account,
            ArrayList<MessageObject> messages,
            SparseArray<MessageObject>[] messagesDict,
            int startId,
            int endId,
            long dialogId,
            int limit,
            int topicId,
            boolean secretChat
    ) {
        // No network interception: the proprietary implementation is not available.
    }
}
