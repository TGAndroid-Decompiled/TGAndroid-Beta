package defpackage;

import android.view.View;
public final class xha implements yt3 {
    public final byte a;
    public final int[] b;
    public final gr7 c;
    public final View d;

    public xha(gr7 gr7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = gr7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(qua quaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        gr7 gr7Var = this.c;
        switch (b) {
            case 0:
                ((fja) gr7Var).F0((ija) view, iArr, f / 1000.0f);
                return;
            default:
                ((nia) gr7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
