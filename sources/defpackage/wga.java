package defpackage;

import android.view.View;
public final class wga implements et3 {
    public final byte a;
    public final int[] b;
    public final hq7 c;
    public final View d;

    public wga(hq7 hq7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = hq7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                ((dia) hq7Var).L0((gia) view, iArr, f / 1000.0f);
                return;
            default:
                ((lha) hq7Var).d.L0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
