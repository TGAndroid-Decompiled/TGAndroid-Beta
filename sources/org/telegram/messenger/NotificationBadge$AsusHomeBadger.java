package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;
public class NotificationBadge$AsusHomeBadger implements zp7 {
    @Override
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", bq7.d.getPackageName());
        intent.putExtra("badge_count_class_name", bq7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (bq7.a(intent)) {
            hl.d3(new hk(intent, (byte) 3));
        }
    }

    @Override
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
