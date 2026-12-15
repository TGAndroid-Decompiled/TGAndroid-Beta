package defpackage;

import android.view.View;
public final class wk1 extends e61 {
    public final byte k;
    public final Object l;

    public wk1(l19 l19Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = l19Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((yd2) obj).s2();
                return;
            case 1:
                ((yd2) obj).s2();
                return;
            default:
                ((l19) obj).invalidateSelf();
                return;
        }
    }

    public wk1(yd2 yd2Var, yd2 yd2Var2, byte b) {
        super(yd2Var);
        this.k = b;
        this.l = yd2Var2;
    }
}
