package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements r28 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        an.h3(new y18(this, de9.i(i, "app_badge_count"), (byte) 4));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
