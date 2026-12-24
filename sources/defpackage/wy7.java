package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class wy7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final iz7 c;
    public final View d;

    public wy7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, iz7 iz7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = iz7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        iz7 iz7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.q0(iz7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.f0(iz7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.l0(iz7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.m0(iz7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.f0(iz7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.q0(iz7Var, view, true);
                return;
        }
    }

    public wy7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, iz7 iz7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = iz7Var;
        this.d = view;
    }
}
