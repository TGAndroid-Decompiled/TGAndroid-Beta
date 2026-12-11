package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class x9a extends wz0 implements nu7 {
    public final int O1;
    public final f5b P1;
    public final HashSet Q1;
    public final y94 R1;
    public final FrameLayout S1;
    public final l61 T1;
    public uz5 U1;
    public final s45 V1;
    public final s45 W1;
    public rhc X1;
    public xv5 Y1;
    public boolean Z1;
    public int a2;

    public x9a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.r71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x9a.<init>(org.telegram.ui.ActionBar.e, long, int, r71):void");
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, false, new cq8(this, (byte) 20), this.H0);
        this.X1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131750202, null);
    }

    public final void T0() {
        this.j1.setPadding(am.M(9.0f) + this.Y1.a + this.s0, 0, am.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        xv5 xv5Var = this.Y1;
        int i = xv5Var.a;
        int i2 = this.s0;
        int i3 = xv5Var.d;
        this.S1.setPadding(i + i2, 0, xv5Var.c + i2, i3);
    }

    public final boolean U0() {
        ye9 ye9Var = this.j1;
        if (ye9Var != null && ye9Var.H) {
            for (int i = 0; i < ye9Var.getChildCount(); i++) {
                if (ye9Var.getChildAt(i) instanceof ao4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final kbd V(kbd kbdVar) {
        this.Y1 = am.I0(kbdVar, false);
        T0();
        return kbd.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rhc rhcVar;
        if (i == ru7.J3 && (rhcVar = this.X1) != null) {
            rhcVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        ru7.f(this.a).n(this, ru7.J3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            s45 s45Var = this.V1;
            if (s45Var != null) {
                s45Var.a(jwb.w0(jwb.d6, this.H0));
            }
            s45 s45Var2 = this.W1;
            if (s45Var2 != null) {
                s45Var2.a(jwb.w0(jwb.a7, this.H0));
            }
            int w0 = jwb.w0(jwb.a7, this.H0);
            if (this.Z1 && w0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = w0;
            o0(w0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
