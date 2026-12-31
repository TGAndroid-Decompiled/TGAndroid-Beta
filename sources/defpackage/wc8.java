package defpackage;

import android.view.KeyEvent;
public final class wc8 implements qw4, m8, qk {
    public final byte a;
    public final ad8 b;

    public wc8(ad8 ad8Var, byte b) {
        this.a = b;
        this.b = ad8Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        ad8 ad8Var = this.b;
        switch (b) {
            case 3:
                ad8Var.f0(ad8Var.b, ad8Var.c, z, i);
                ad8Var.finishFragment();
                return;
            default:
                ad8Var.f0(ad8Var.b, ad8Var.c, z, i);
                ad8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(ds6 ds6Var) {
        byte b = this.a;
        ad8 ad8Var = this.b;
        switch (b) {
            case 0:
                return ad8Var.b.containsValue(ds6Var);
            default:
                return ad8Var.b.containsValue(ds6Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ad8 ad8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ad8Var = this.b).O) != null && o8Var.isShowing()) {
            ad8Var.O.d(true);
        }
    }
}
