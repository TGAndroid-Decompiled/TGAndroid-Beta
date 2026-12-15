package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements gv7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        bm.f3(new gl7(this, e37.j(i, "app_badge_count"), (byte) 21));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
