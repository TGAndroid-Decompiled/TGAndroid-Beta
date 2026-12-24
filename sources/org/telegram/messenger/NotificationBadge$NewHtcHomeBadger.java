package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;
public class NotificationBadge$NewHtcHomeBadger implements w28 {
    @Override
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", z28.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", z28.d.getPackageName());
        intent2.putExtra("count", i);
        if (!z28.a(intent) && !z28.a(intent2)) {
            return;
        }
        cn.g3(new d28(intent, intent2, (byte) 3));
    }

    @Override
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
