package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class zr7 implements j99, fe {
    public final NotificationsSettingsActivity a;

    public zr7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        this.a.z0(f, i, view);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        this.a.B0();
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
