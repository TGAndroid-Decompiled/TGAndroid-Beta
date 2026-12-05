package defpackage;

import android.view.View;
public final class yja implements uu3 {
    public final byte a;
    public final int[] b;
    public final nt7 c;
    public final View d;

    public yja(nt7 nt7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = nt7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(axa axaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                ((fla) nt7Var).F0((ila) view, iArr, f / 1000.0f);
                return;
            default:
                ((nka) nt7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
