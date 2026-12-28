package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements mv7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        nm.h3(new wu7(this, g59.i(i, "app_badge_count"), (byte) 3));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
