package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements j28 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        cn.g3(new t18(this, hd9.i(i, "app_badge_count"), (byte) 3));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
