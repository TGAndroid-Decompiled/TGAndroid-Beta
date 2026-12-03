package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class z52 extends wg6 {
    public final byte E = 0;
    public final zr7 F;

    public z52(ug6 ug6Var, Context context, rtb rtbVar, boolean z) {
        super(rtbVar, context, false, z);
        this.F = ug6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        zr7 zr7Var = this.F;
        switch (b) {
            case 0:
                c62 c62Var = (c62) zr7Var;
                z52 z52Var = c62Var.i0;
                hra hraVar = c62Var.N;
                if (hraVar != null) {
                    hraVar.setShowSearchProgress(z52Var.w);
                }
                TextView textView = c62Var.M;
                if (textView != null) {
                    textView.setText(of6.a0(null, null, 2131747883, z52Var.h));
                }
                super.f();
                return;
            default:
                ug6 ug6Var = (ug6) zr7Var;
                hra hraVar2 = ug6Var.r;
                if (hraVar2 != null) {
                    hraVar2.setShowSearchProgress(ug6Var.T.w);
                }
                TextView textView2 = ug6Var.n;
                if (textView2 != null) {
                    textView2.setText(of6.a0(null, null, 2131747883, ug6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public z52(c62 c62Var, Context context, rtb rtbVar, boolean z) {
        super(rtbVar, context, z, false);
        this.F = c62Var;
    }
}
