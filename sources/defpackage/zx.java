package defpackage;

import org.telegram.ui.NotificationsSettingsActivity;
public final class zx implements Runnable {
    public final byte a;
    public boolean b;
    public final Object c;

    public zx(Object obj, byte b) {
        this.a = b;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                this.b = false;
                return;
            case 1:
                if (!this.b) {
                    this.b = true;
                    ((gw1) obj).presentFragment(new NotificationsSettingsActivity());
                    return;
                }
                return;
            default:
                ww7 ww7Var = (ww7) obj;
                ww7Var.a(this.b);
                ww7Var.postDelayed(this, ww7Var.N);
                return;
        }
    }
}
