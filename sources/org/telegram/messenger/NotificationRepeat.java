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
            int intExtra = intent.getIntExtra("currentAccount", zhf.w0);
            if (!zhf.q(intExtra)) {
                return;
            }
            pm.h3(new lx0(intExtra, (byte) 7));
        }
    }
}
