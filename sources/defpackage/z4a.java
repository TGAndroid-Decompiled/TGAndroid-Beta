package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class z4a extends nz0 implements kp7 {
    public final int S1;
    public final vza T1;
    public final HashSet U1;
    public final t84 V1;
    public final FrameLayout W1;
    public final c61 X1;
    public bw5 Y1;
    public final h15 Z1;
    public final h15 a2;
    public ncc b2;
    public gs5 c2;
    public boolean d2;
    public int e2;

    public z4a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.i71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z4a.<init>(org.telegram.ui.ActionBar.e, long, int, i71):void");
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, false, new tl8(this, (byte) 18), this.J0);
        this.b2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131750176, null);
    }

    @Override
    public final t5d Z(t5d t5dVar) {
        this.c2 = hm.H0(t5dVar, false);
        Z0();
        return t5d.b;
    }

    public final void Z0() {
        this.n1.setPadding(hm.L(9.0f) + this.c2.a + this.u0, 0, hm.L(9.0f) + this.c2.c + this.u0, this.c2.d);
        gs5 gs5Var = this.c2;
        int i = gs5Var.a;
        int i2 = this.u0;
        int i3 = gs5Var.d;
        this.W1.setPadding(i + i2, 0, gs5Var.c + i2, i3);
    }

    public final boolean a1() {
        u99 u99Var = this.n1;
        if (u99Var != null && u99Var.H) {
            for (int i = 0; i < u99Var.getChildCount(); i++) {
                if (u99Var.getChildAt(i) instanceof xl4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ncc nccVar;
        if (i == op7.H3 && (nccVar = this.b2) != null) {
            nccVar.O(true);
            if (a1()) {
                this.T1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        op7.f(this.a).n(this, op7.H3);
        super.dismiss();
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            h15 h15Var = this.Z1;
            if (h15Var != null) {
                h15Var.a(brb.v0(brb.d6, this.J0));
            }
            h15 h15Var2 = this.a2;
            if (h15Var2 != null) {
                h15Var2.a(brb.v0(brb.a7, this.J0));
            }
            int v0 = brb.v0(brb.a7, this.J0);
            if (this.d2 && v0 == this.e2) {
                return;
            }
            this.d2 = true;
            this.e2 = v0;
            t0(v0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
