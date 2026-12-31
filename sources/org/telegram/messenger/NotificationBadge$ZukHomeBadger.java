package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements ks7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        pm.h3(new dr7(this, dd8.h(i, "app_badge_count"), (byte) 6));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
