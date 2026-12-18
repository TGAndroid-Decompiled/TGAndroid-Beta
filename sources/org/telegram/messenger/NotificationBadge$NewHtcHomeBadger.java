package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;
public class NotificationBadge$NewHtcHomeBadger implements i18 {
    @Override
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", l18.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", l18.d.getPackageName());
        intent2.putExtra("count", i);
        if (!l18.a(intent) && !l18.a(intent2)) {
            return;
        }
        cm.f3(new j18(intent, intent2, (byte) 0));
    }

    @Override
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
