package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class x72 extends zp6 {
    public final byte H = 0;
    public final a38 I;

    public x72(xp6 xp6Var, Context context, krd krdVar, boolean z) {
        super(krdVar, context, false, z);
        this.I = xp6Var;
    }

    @Override
    public final void f() {
        byte b = this.H;
        a38 a38Var = this.I;
        switch (b) {
            case 0:
                a82 a82Var = (a82) a38Var;
                x72 x72Var = a82Var.l0;
                u4b u4bVar = a82Var.Q;
                if (u4bVar != null) {
                    u4bVar.setShowSearchProgress(x72Var.w);
                }
                TextView textView = a82Var.P;
                if (textView != null) {
                    textView.setText(qo6.a0(null, null, 2131747734, x72Var.h));
                }
                super.f();
                return;
            default:
                xp6 xp6Var = (xp6) a38Var;
                u4b u4bVar2 = xp6Var.r;
                if (u4bVar2 != null) {
                    u4bVar2.setShowSearchProgress(xp6Var.W.w);
                }
                TextView textView2 = xp6Var.n;
                if (textView2 != null) {
                    textView2.setText(qo6.a0(null, null, 2131747734, xp6Var.W.h));
                }
                super.f();
                return;
        }
    }

    public x72(a82 a82Var, Context context, krd krdVar, boolean z) {
        super(krdVar, context, z, false);
        this.I = a82Var;
    }
}
