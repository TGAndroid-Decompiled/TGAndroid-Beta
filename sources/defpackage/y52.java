package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class y52 extends nk6 {
    public final byte H = 0;
    public final ax7 I;

    public y52(lk6 lk6Var, Context context, ule uleVar, boolean z) {
        super(uleVar, context, false, z);
        this.I = lk6Var;
    }

    @Override
    public final void f() {
        byte b = this.H;
        ax7 ax7Var = this.I;
        switch (b) {
            case 0:
                b62 b62Var = (b62) ax7Var;
                y52 y52Var = b62Var.l0;
                nva nvaVar = b62Var.Q;
                if (nvaVar != null) {
                    nvaVar.setShowSearchProgress(y52Var.w);
                }
                TextView textView = b62Var.P;
                if (textView != null) {
                    textView.setText(fj6.a0(null, null, 2131747701, y52Var.h));
                }
                super.f();
                return;
            default:
                lk6 lk6Var = (lk6) ax7Var;
                nva nvaVar2 = lk6Var.r;
                if (nvaVar2 != null) {
                    nvaVar2.setShowSearchProgress(lk6Var.W.w);
                }
                TextView textView2 = lk6Var.n;
                if (textView2 != null) {
                    textView2.setText(fj6.a0(null, null, 2131747701, lk6Var.W.h));
                }
                super.f();
                return;
        }
    }

    public y52(b62 b62Var, Context context, ule uleVar, boolean z) {
        super(uleVar, context, z, false);
        this.I = b62Var;
    }
}
