package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;
public final class ws7 implements ga9, fd {
    public final NotificationsSettingsActivity a;

    public ws7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        this.a.y0(f, i, view);
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        this.a.A0();
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
