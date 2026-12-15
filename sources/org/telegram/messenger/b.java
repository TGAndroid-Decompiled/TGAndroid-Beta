package org.telegram.messenger;

import android.text.TextUtils;
import org.telegram.messenger.PushListenerController;
public final class b implements PushListenerController.IPushListenerServiceProvider {
    public static final b b = new Object();
    public Boolean a;

    @Override
    public final String getLogTitle() {
        return "Google Play Services";
    }

    @Override
    public final int getPushType() {
        return 2;
    }

    @Override
    public final boolean hasServices() {
        boolean z;
        Boolean bool = this.a;
        if (bool == null) {
            try {
                if (d65.e.c(a.b, e65.a) == 0) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean valueOf = Boolean.valueOf(z);
                this.a = valueOf;
                bool = valueOf;
            } catch (Exception e) {
                bg4.g(e, true);
                bool = Boolean.FALSE;
                this.a = bool;
            }
        }
        return bool.booleanValue();
    }

    @Override
    public final void onRequestPushToken() {
        if (!TextUtils.isEmpty(goa.f)) {
            boolean z = o21.a;
        } else if (o21.a) {
            bg4.b("FCM Registration not found.");
        }
        Utilities.e.b(new i49(this, (byte) 4));
    }
}
