package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class z6a extends zy0 implements gr7 {
    public final int O1;
    public final w1b P1;
    public final HashSet Q1;
    public final w84 R1;
    public final FrameLayout S1;
    public final o51 T1;
    public hx5 U1;
    public final d25 V1;
    public final d25 W1;
    public lec X1;
    public kt5 Y1;
    public boolean Z1;
    public int a2;

    public z6a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.u61 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z6a.<init>(org.telegram.ui.ActionBar.e, long, int, u61):void");
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(qb9Var, getContext(), this.a, 0, false, new ym8(this, (byte) 19), this.H0);
        this.X1 = lecVar;
        lecVar.r = false;
        return lecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(gl.M(9.0f) + this.Y1.a + this.s0, 0, gl.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        kt5 kt5Var = this.Y1;
        int i = kt5Var.a;
        int i2 = this.s0;
        int i3 = kt5Var.d;
        this.S1.setPadding(i + i2, 0, kt5Var.c + i2, i3);
    }

    public final boolean U0() {
        qb9 qb9Var = this.j1;
        if (qb9Var != null && qb9Var.H) {
            for (int i = 0; i < qb9Var.getChildCount(); i++) {
                if (qb9Var.getChildAt(i) instanceof rm4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final b8d V(b8d b8dVar) {
        this.Y1 = gl.I0(b8dVar, false);
        T0();
        return b8d.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lec lecVar;
        if (i == kr7.H3 && (lecVar = this.X1) != null) {
            lecVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        kr7.f(this.a).n(this, kr7.H3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            d25 d25Var = this.V1;
            if (d25Var != null) {
                d25Var.a(zsb.v0(zsb.d6, this.H0));
            }
            d25 d25Var2 = this.W1;
            if (d25Var2 != null) {
                d25Var2.a(zsb.v0(zsb.a7, this.H0));
            }
            int v0 = zsb.v0(zsb.a7, this.H0);
            if (this.Z1 && v0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = v0;
            o0(v0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
