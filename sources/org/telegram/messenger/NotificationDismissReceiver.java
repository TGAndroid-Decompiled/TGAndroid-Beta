package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", wec.t0);
            if (!wec.q(intExtra)) {
                return;
            }
            long longExtra = intent.getLongExtra("dialogId", 0L);
            int intExtra2 = intent.getIntExtra("messageDate", 0);
            if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                ls7.l0.c(new yr7(ls7.n(intExtra), (byte) 8));
            } else if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                ls7.l0.c(new yr7(ls7.n(intExtra), (byte) 6));
            } else if (longExtra == 0) {
                ed4.b("set dismissDate of global to " + intExtra2);
                ef7.s1(intExtra).X3.edit().putInt("dismissDate", intExtra2).commit();
            } else {
                ed4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = ef7.s1(intExtra).X3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
