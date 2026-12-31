package defpackage;

import android.view.View;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class wu7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final iv7 c;
    public final View d;

    public wu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, iv7 iv7Var, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = iv7Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        iv7 iv7Var = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                notificationsCustomSettingsActivity.w0(iv7Var, view, false);
                return;
            case 1:
                notificationsCustomSettingsActivity.m0(iv7Var, view);
                return;
            case 2:
                notificationsCustomSettingsActivity.s0(iv7Var, view);
                return;
            case 3:
                notificationsCustomSettingsActivity.t0(iv7Var, view);
                return;
            case 4:
                notificationsCustomSettingsActivity.m0(iv7Var, view);
                return;
            default:
                notificationsCustomSettingsActivity.w0(iv7Var, view, true);
                return;
        }
    }

    public wu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, iv7 iv7Var, View view, boolean z, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = iv7Var;
        this.d = view;
    }
}
