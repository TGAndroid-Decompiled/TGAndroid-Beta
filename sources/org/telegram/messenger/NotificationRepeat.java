package org.telegram.messenger;

import android.app.IntentService;
import android.content.Intent;
public class NotificationRepeat extends IntentService {
    public static final int a = 0;

    public NotificationRepeat() {
        super("NotificationRepeat");
    }

    @Override
    public final void onHandleIntent(Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", t9f.w0);
            if (!t9f.q(intExtra)) {
                return;
            }
            nm.h3(new wx0(intExtra, (byte) 7));
        }
    }
}
