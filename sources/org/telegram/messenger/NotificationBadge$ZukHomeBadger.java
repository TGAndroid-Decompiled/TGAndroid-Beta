package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements i18 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        cm.f3(new j18(this, le9.j(i, "app_badge_count"), (byte) 1));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
