package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;
public class NotificationBadge$AdwHomeBadger implements r28 {
    @Override
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", u28.d.getPackageName());
        intent.putExtra("CNAME", u28.d.getClassName());
        intent.putExtra("COUNT", i);
        if (u28.a(intent)) {
            an.h3(new am(intent, (byte) 1));
        }
    }

    @Override
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
