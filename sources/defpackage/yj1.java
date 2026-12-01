package defpackage;

import android.view.View;
public final class yj1 extends h51 {
    public final byte k;
    public final Object l;

    public yj1(zw8 zw8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = zw8Var;
    }

    @Override
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((yc2) obj).r2();
                return;
            case 1:
                ((yc2) obj).r2();
                return;
            default:
                ((zw8) obj).invalidateSelf();
                return;
        }
    }

    public yj1(yc2 yc2Var, yc2 yc2Var2, byte b) {
        super(yc2Var);
        this.k = b;
        this.l = yc2Var2;
    }
}
