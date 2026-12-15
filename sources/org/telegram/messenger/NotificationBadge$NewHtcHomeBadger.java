package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;
public class NotificationBadge$NewHtcHomeBadger implements iv7 {
    @Override
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", kv7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", kv7.d.getPackageName());
        intent2.putExtra("count", i);
        if (!kv7.a(intent) && !kv7.a(intent2)) {
            return;
        }
        bm.f3(new il7(intent, intent2, (byte) 20));
    }

    @Override
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
