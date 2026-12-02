package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", ygc.t0);
            if (!ygc.q(intExtra)) {
                return;
            }
            long longExtra = intent.getLongExtra("dialogId", 0L);
            int intExtra2 = intent.getIntExtra("messageDate", 0);
            if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                fu7.l0.c(new st7(fu7.n(intExtra), (byte) 8));
            } else if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                fu7.l0.c(new st7(fu7.n(intExtra), (byte) 6));
            } else if (longExtra == 0) {
                ve4.b("set dismissDate of global to " + intExtra2);
                zg7.s1(intExtra).X3.edit().putInt("dismissDate", intExtra2).commit();
            } else {
                ve4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = zg7.s1(intExtra).X3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
