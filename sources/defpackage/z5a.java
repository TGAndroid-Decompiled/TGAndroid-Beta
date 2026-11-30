package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class z5a extends oy0 implements hq7 {
    public final int S1;
    public final v0b T1;
    public final HashSet U1;
    public final b84 V1;
    public final FrameLayout W1;
    public final d51 X1;
    public jw5 Y1;
    public final g15 Z1;
    public final g15 a2;
    public jdc b2;
    public os5 c2;
    public boolean d2;
    public int e2;

    public z5a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.j61 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z5a.<init>(org.telegram.ui.ActionBar.e, long, int, j61):void");
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, false, new wl8(this, (byte) 19), this.J0);
        this.b2 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131750200, null);
    }

    @Override
    public final a7d Z(a7d a7dVar) {
        this.c2 = hl.I0(a7dVar, false);
        Z0();
        return a7d.b;
    }

    public final void Z0() {
        this.n1.setPadding(hl.M(9.0f) + this.c2.a + this.u0, 0, hl.M(9.0f) + this.c2.c + this.u0, this.c2.d);
        os5 os5Var = this.c2;
        int i = os5Var.a;
        int i2 = this.u0;
        int i3 = os5Var.d;
        this.W1.setPadding(i + i2, 0, os5Var.c + i2, i3);
    }

    public final boolean a1() {
        ra9 ra9Var = this.n1;
        if (ra9Var != null && ra9Var.H) {
            for (int i = 0; i < ra9Var.getChildCount(); i++) {
                if (ra9Var.getChildAt(i) instanceof ul4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jdc jdcVar;
        if (i == lq7.H3 && (jdcVar = this.b2) != null) {
            jdcVar.O(true);
            if (a1()) {
                this.T1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        lq7.f(this.a).n(this, lq7.H3);
        super.dismiss();
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            g15 g15Var = this.Z1;
            if (g15Var != null) {
                g15Var.a(xrb.v0(xrb.d6, this.J0));
            }
            g15 g15Var2 = this.a2;
            if (g15Var2 != null) {
                g15Var2.a(xrb.v0(xrb.a7, this.J0));
            }
            int v0 = xrb.v0(xrb.a7, this.J0);
            if (this.d2 && v0 == this.e2) {
                return;
            }
            this.d2 = true;
            this.e2 = v0;
            t0(v0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
