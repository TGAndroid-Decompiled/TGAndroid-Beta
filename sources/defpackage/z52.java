package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class z52 extends ih6 {
    public final byte E = 0;
    public final nt7 F;

    public z52(gh6 gh6Var, Context context, hvb hvbVar, boolean z) {
        super(hvbVar, context, false, z);
        this.F = gh6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        nt7 nt7Var = this.F;
        switch (b) {
            case 0:
                c62 c62Var = (c62) nt7Var;
                z52 z52Var = c62Var.i0;
                usa usaVar = c62Var.N;
                if (usaVar != null) {
                    usaVar.setShowSearchProgress(z52Var.w);
                }
                TextView textView = c62Var.M;
                if (textView != null) {
                    textView.setText(ag6.a0(null, null, 2131747843, z52Var.h));
                }
                super.f();
                return;
            default:
                gh6 gh6Var = (gh6) nt7Var;
                usa usaVar2 = gh6Var.r;
                if (usaVar2 != null) {
                    usaVar2.setShowSearchProgress(gh6Var.T.w);
                }
                TextView textView2 = gh6Var.n;
                if (textView2 != null) {
                    textView2.setText(ag6.a0(null, null, 2131747843, gh6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public z52(c62 c62Var, Context context, hvb hvbVar, boolean z) {
        super(hvbVar, context, z, false);
        this.F = c62Var;
    }
}
