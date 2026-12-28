package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", b6f.w0);
            if (!b6f.q(intExtra)) {
                return;
            }
            long longExtra = intent.getLongExtra("dialogId", 0L);
            int intExtra2 = intent.getIntExtra("messageDate", 0);
            if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                xx7.o0.b(new lx7(xx7.n(intExtra), (byte) 8));
            } else if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                xx7.o0.b(new lx7(xx7.n(intExtra), (byte) 6));
            } else if (longExtra == 0) {
                tg4.b("set dismissDate of global to " + intExtra2);
                gj7.w1(intExtra).c4.edit().putInt("dismissDate", intExtra2).commit();
            } else {
                tg4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = gj7.w1(intExtra).c4.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
