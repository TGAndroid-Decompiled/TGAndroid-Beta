package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
public class NotificationBadge$ZukHomeBadger implements yq7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override
    public final void a(int i) {
        gl.d3(new bp7(this, rw6.j(i, "app_badge_count"), (byte) 8));
    }

    @Override
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
