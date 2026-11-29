package defpackage;

import android.view.View;
public final class wfa implements zt3 {
    public final byte a;
    public final int[] b;
    public final kp7 c;
    public final View d;

    public wfa(kp7 kp7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = kp7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                ((dha) kp7Var).L0((hha) view, iArr, f / 1000.0f);
                return;
            default:
                ((lga) kp7Var).d.L0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
