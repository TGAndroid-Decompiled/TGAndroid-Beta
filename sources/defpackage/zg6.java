package defpackage;

import android.view.KeyEvent;
public final class zg6 implements m8, wd {
    public final byte a;
    public final gh6 b;

    public zg6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            gh6 gh6Var = this.b;
            if (gh6Var.s.isShowing()) {
                gh6Var.s.d(true);
            }
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        gh6 gh6Var = this.b;
        switch (b) {
            case 1:
                fh6 fh6Var = gh6Var.r;
                if (fh6Var != null) {
                    fh6Var.e();
                    return;
                }
                return;
            default:
                fh6 fh6Var2 = gh6Var.r;
                if (fh6Var2 != null) {
                    fh6Var2.g();
                    return;
                }
                return;
        }
    }
}
