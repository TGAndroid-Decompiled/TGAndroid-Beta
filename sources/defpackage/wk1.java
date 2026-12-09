package defpackage;

import android.view.View;
public final class wk1 extends e61 {
    public final byte k;
    public final Object l;

    public wk1(p09 p09Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = p09Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((vd2) obj).q2();
                return;
            case 1:
                ((vd2) obj).q2();
                return;
            default:
                ((p09) obj).invalidateSelf();
                return;
        }
    }

    public wk1(vd2 vd2Var, vd2 vd2Var2, byte b) {
        super(vd2Var);
        this.k = b;
        this.l = vd2Var2;
    }
}
