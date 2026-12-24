package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements lw7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        bm.g3(new im7(this, j47.j(i, "app_badge_count"), (byte) 24));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
