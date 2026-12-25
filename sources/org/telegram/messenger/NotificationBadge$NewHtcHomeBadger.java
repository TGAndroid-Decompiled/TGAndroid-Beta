package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;
public class NotificationBadge$NewHtcHomeBadger implements j28 {
    @Override
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", l28.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", l28.d.getPackageName());
        intent2.putExtra("count", i);
        if (!l28.a(intent) && !l28.a(intent2)) {
            return;
        }
        cn.g3(new t18(intent, intent2, (byte) 2));
    }

    @Override
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
