package defpackage;

import android.content.Context;
import android.widget.TextView;
public final class z52 extends xg6 {
    public final byte E = 0;
    public final as7 F;

    public z52(vg6 vg6Var, Context context, stb stbVar, boolean z) {
        super(stbVar, context, false, z);
        this.F = vg6Var;
    }

    @Override
    public final void f() {
        byte b = this.E;
        as7 as7Var = this.F;
        switch (b) {
            case 0:
                c62 c62Var = (c62) as7Var;
                z52 z52Var = c62Var.i0;
                ira iraVar = c62Var.N;
                if (iraVar != null) {
                    iraVar.setShowSearchProgress(z52Var.w);
                }
                TextView textView = c62Var.M;
                if (textView != null) {
                    textView.setText(pf6.a0(null, null, 2131747883, z52Var.h));
                }
                super.f();
                return;
            default:
                vg6 vg6Var = (vg6) as7Var;
                ira iraVar2 = vg6Var.r;
                if (iraVar2 != null) {
                    iraVar2.setShowSearchProgress(vg6Var.T.w);
                }
                TextView textView2 = vg6Var.n;
                if (textView2 != null) {
                    textView2.setText(pf6.a0(null, null, 2131747883, vg6Var.T.h));
                }
                super.f();
                return;
        }
    }

    public z52(c62 c62Var, Context context, stb stbVar, boolean z) {
        super(stbVar, context, z, false);
        this.F = c62Var;
    }
}
