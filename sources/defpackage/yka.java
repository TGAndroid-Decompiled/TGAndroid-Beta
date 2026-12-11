package defpackage;

import android.view.View;
public final class yka implements av3 {
    public final byte a;
    public final int[] b;
    public final nu7 c;
    public final View d;

    public yka(nu7 nu7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                ((gma) nu7Var).F0((jma) view, iArr, f / 1000.0f);
                return;
            default:
                ((nla) nu7Var).d.F0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
