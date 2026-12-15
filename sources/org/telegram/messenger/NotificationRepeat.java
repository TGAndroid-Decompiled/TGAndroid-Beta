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
            int intExtra = intent.getIntExtra("currentAccount", wkc.t0);
            if (!wkc.q(intExtra)) {
                return;
            }
            bm.f3(new ox0(intExtra, (byte) 7));
        }
    }
}
