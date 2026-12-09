package defpackage;

import android.view.View;
import java.io.Serializable;
public final class yj1 implements ysa, vd, elc {
    public final vk1 a;

    public yj1(vk1 vk1Var) {
        this.a = vk1Var;
    }

    @Override
    public final int b() {
        return this.a.R0;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        vk1 vk1Var = this.a;
        zj1 zj1Var = vk1Var.s1;
        int i = vk1Var.o0;
        long j = vk1Var.p0;
        int i2 = ((sgc) obj).d;
        if (i2 == 1) {
            if (vk1Var.r0 < xi7.s1(i).n4.e2.f()) {
                if (vk1Var.q0 != null) {
                    hab habVar = vk1Var.m0;
                    fa6 fa6Var = new fa6(30, vk1Var.o0, vk1Var.n0, vk1Var.getContext(), habVar);
                    fa6Var.n1(j);
                    fa6Var.l1(vk1Var.q0, true);
                    xi7.s1(i).G0().b(j, vk1Var.q0, new y0(vk1Var, fa6Var, (byte) 17));
                    return;
                }
                return;
            }
            vk1Var.j1 = !vk1Var.j1;
            bm.r(zj1Var);
            bm.g3(zj1Var, 1000L);
            vk1Var.X0.h3.O(true);
        } else if (i2 == 4) {
            vk1Var.m0.presentFragment(new yh1(j));
        }
    }

    @Override
    public final void m(de deVar, int i) {
        this.a.m0.presentFragment(new fgc(6, null));
    }
}
