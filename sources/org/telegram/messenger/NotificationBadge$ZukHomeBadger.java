package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements zp7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        hl.d3(new co7(this, uv6.j(i, "app_badge_count"), (byte) 9));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
