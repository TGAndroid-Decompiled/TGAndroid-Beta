package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements rr7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        ol.d3(new rp7(this, my6.j(i, "app_badge_count"), (byte) 9));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
