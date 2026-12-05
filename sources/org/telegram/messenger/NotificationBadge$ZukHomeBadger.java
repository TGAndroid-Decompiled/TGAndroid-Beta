package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements ft7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        pl.e3(new mj7(this, wx6.j(i, "app_badge_count"), (byte) 19));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
