package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements sw7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        nm.h3(new lv7(this, y69.i(i, "app_badge_count"), (byte) 6));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
