package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class z8a extends mz0 implements nt7 {
    public final int O1;
    public final f4b P1;
    public final HashSet Q1;
    public final r94 R1;
    public final FrameLayout S1;
    public final b61 T1;
    public ny5 U1;
    public final h35 V1;
    public final h35 W1;
    public ahc X1;
    public nu5 Y1;
    public boolean Z1;
    public int a2;

    public z8a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.h71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8a.<init>(org.telegram.ui.ActionBar.e, long, int, h71):void");
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, false, new zo8(this, (byte) 20), this.H0);
        this.X1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(pl.M(9.0f) + this.Y1.a + this.s0, 0, pl.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        nu5 nu5Var = this.Y1;
        int i = nu5Var.a;
        int i2 = this.s0;
        int i3 = nu5Var.d;
        this.S1.setPadding(i + i2, 0, nu5Var.c + i2, i3);
    }

    public final boolean U0() {
        td9 td9Var = this.j1;
        if (td9Var != null && td9Var.H) {
            for (int i = 0; i < td9Var.getChildCount(); i++) {
                if (td9Var.getChildAt(i) instanceof vn4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final tad V(tad tadVar) {
        this.Y1 = pl.I0(tadVar, false);
        T0();
        return tad.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ahc ahcVar;
        if (i == rt7.J3 && (ahcVar = this.X1) != null) {
            ahcVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        rt7.f(this.a).n(this, rt7.J3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            h35 h35Var = this.V1;
            if (h35Var != null) {
                h35Var.a(lvb.v0(lvb.d6, this.H0));
            }
            h35 h35Var2 = this.W1;
            if (h35Var2 != null) {
                h35Var2.a(lvb.v0(lvb.a7, this.H0));
            }
            int v0 = lvb.v0(lvb.a7, this.H0);
            if (this.Z1 && v0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = v0;
            o0(v0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
