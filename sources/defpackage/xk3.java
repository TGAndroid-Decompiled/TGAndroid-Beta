package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class xk3 implements e02, qlb {
    public final om3 a;

    public xk3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override
    public final vv1 A() {
        return null;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final boolean U0() {
        return false;
    }

    @Override
    public final ulb a(long j) {
        kj3 kj3Var;
        dl3 dl3Var = this.a.F0;
        if (dl3Var != null) {
            kj3Var = dl3Var.e(j);
        } else {
            kj3Var = null;
        }
        return ulb.c(kj3Var);
    }

    @Override
    public final void b(long j, j0b j0bVar) {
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
            om3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, j0bVar, (byte) 2));
            return;
        }
        j0bVar.run();
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final TLRPC.Peer g() {
        return null;
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        om3 om3Var = this.a;
        ArrayList arrayList = om3Var.K2;
        if (om3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(bm7.a(((Long) om3Var.K2.get(i3)).longValue(), 0L));
            }
            om3Var.E2.r(om3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem q0() {
        return null;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers s() {
        return null;
    }

    @Override
    public final boolean s0(long j) {
        return false;
    }

    @Override
    public final boolean v0() {
        return false;
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        om3 om3Var = this.a;
        bm.g3(new yj3(om3Var, (byte) 18), 100L);
        eoa eoaVar = om3Var.I2;
        if (eoaVar != null) {
            if (z) {
                if (eoaVar.h) {
                    eoaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            vj3 vj3Var = om3Var.J2;
            if (vj3Var != null) {
                bm.r(vj3Var);
            }
            vj3 vj3Var2 = new vj3(this, charSequence, (byte) 2);
            om3Var.J2 = vj3Var2;
            bm.g3(vj3Var2, 1000L);
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void L0() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void P0() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void T0(CharSequence charSequence) {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i1() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void m0(int i) {
    }

    @Override
    public final void m1() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void q1(boolean z) {
    }

    @Override
    public final void u1() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void v(float f, int i) {
    }

    @Override
    public final void S0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
