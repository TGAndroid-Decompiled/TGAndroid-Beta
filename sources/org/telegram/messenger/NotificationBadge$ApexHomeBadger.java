package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;
public class NotificationBadge$ApexHomeBadger implements lw7 {
    @Override
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", nw7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", nw7.d.getClassName());
        if (nw7.a(intent)) {
            bm.g3(new bl(intent, (byte) 2));
        }
    }

    @Override
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
