package defpackage;

import android.view.View;
public final class zk1 extends l61 {
    public final byte k;
    public final Object l;

    public zk1(t09 t09Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = t09Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((od2) obj).z2();
                return;
            case 1:
                ((od2) obj).z2();
                return;
            default:
                ((t09) obj).invalidateSelf();
                return;
        }
    }

    public zk1(od2 od2Var, od2 od2Var2, byte b) {
        super(od2Var);
        this.k = b;
        this.l = od2Var2;
    }
}
