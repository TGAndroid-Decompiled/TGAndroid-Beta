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
            int intExtra = intent.getIntExtra("currentAccount", yuc.w0);
            if (!yuc.q(intExtra)) {
                return;
            }
            cn.g3(new az0(intExtra, (byte) 7));
        }
    }
}
