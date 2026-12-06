package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
public class NotificationDismissReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", uic.t0);
            if (!uic.q(intExtra)) {
                return;
            }
            long longExtra = intent.getLongExtra("dialogId", 0L);
            int intExtra2 = intent.getIntExtra("messageDate", 0);
            if (intent.hasExtra("story") && intent.getBooleanExtra("story", false)) {
                xv7.l0.b(new kv7(xv7.n(intExtra), (byte) 8));
            } else if (intent.hasExtra("storyReaction") && intent.getBooleanExtra("storyReaction", false)) {
                xv7.l0.b(new kv7(xv7.n(intExtra), (byte) 6));
            } else if (longExtra == 0) {
                if4.b("set dismissDate of global to " + intExtra2);
                qh7.s1(intExtra).Z3.edit().putInt("dismissDate", intExtra2).commit();
            } else {
                if4.b("set dismissDate of " + longExtra + " to " + intExtra2);
                SharedPreferences.Editor edit = qh7.s1(intExtra).Z3.edit();
                StringBuilder sb = new StringBuilder("dismissDate");
                sb.append(longExtra);
                edit.putInt(sb.toString(), intExtra2).commit();
            }
        }
    }
}
