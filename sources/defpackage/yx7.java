package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class yx7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final ky7 c;
    public final View d;

    public yx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, ky7 ky7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = ky7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        ky7 ky7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.x0(ky7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.n0(ky7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.t0(ky7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.u0(ky7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.n0(ky7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.x0(ky7Var, view, true);
                return;
        }
    }

    public yx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, ky7 ky7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = ky7Var;
        this.d = view;
    }
}
