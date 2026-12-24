package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class wk3 implements xz1, pnb {
    public final om3 a;

    public wk3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override
    public final boolean C0() {
        return false;
    }

    @Override
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        om3 om3Var = this.a;
        bm.h3(new yj3(om3Var, (byte) 18), 100L);
        cqa cqaVar = om3Var.I2;
        if (cqaVar != null) {
            if (z) {
                if (cqaVar.h) {
                    cqaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            uj3 uj3Var = om3Var.J2;
            if (uj3Var != null) {
                bm.r(uj3Var);
            }
            uj3 uj3Var2 = new uj3(this, charSequence, (byte) 2);
            om3Var.J2 = uj3Var2;
            bm.h3(uj3Var2, 1000L);
        }
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final ov1 I() {
        return null;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final boolean W0() {
        return false;
    }

    @Override
    public final tnb a(long j) {
        jj3 jj3Var;
        cl3 cl3Var = this.a.F0;
        if (cl3Var != null) {
            jj3Var = cl3Var.e(j);
        } else {
            jj3Var = null;
        }
        return tnb.c(jj3Var);
    }

    @Override
    public final void b(long j, fr9 fr9Var) {
        om3 om3Var = this.a;
        if (om3Var.F0 != null) {
            om3Var.S4(false, true);
            om3Var.R = true;
            om3Var.fragmentView.invalidate();
            if (j != 0 && j != om3Var.getUserConfig().e()) {
                om3Var.F0.k(j);
            } else {
                om3Var.F0.T.g1(0, 0);
            }
            om3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, fr9Var, (byte) 2));
            return;
        }
        fr9Var.run();
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final int g() {
        return 0;
    }

    @Override
    public final TLRPC.Peer h() {
        return null;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem o0() {
        return null;
    }

    @Override
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
        om3 om3Var = this.a;
        ArrayList arrayList = om3Var.K2;
        if (om3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(dn7.a(((Long) om3Var.K2.get(i3)).longValue(), 0L));
            }
            om3Var.E2.r(om3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final boolean u0(long j) {
        return false;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers v() {
        return null;
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void I0() {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void h1() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m1() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(boolean z) {
    }

    @Override
    public final void O0(CharSequence charSequence) {
    }

    @Override
    public final void j0(int i) {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void m(float f) {
    }

    @Override
    public final void n(boolean z) {
    }

    @Override
    public final void n1(boolean z) {
    }

    @Override
    public final void x(float f, int i) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
