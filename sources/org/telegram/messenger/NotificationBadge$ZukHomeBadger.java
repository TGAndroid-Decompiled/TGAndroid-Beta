package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements mt7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        ul.e3(new sj7(this, ez6.j(i, "app_badge_count"), (byte) 18));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
