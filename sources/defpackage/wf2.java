package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class wf2 implements rwb {
    public boolean a = false;
    public final jg2 b;

    public wf2(jg2 jg2Var) {
        this.b = jg2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        jg2 jg2Var = this.b;
        hg2 hg2Var = jg2Var.m1;
        if (f == 0.0f && !this.a) {
            if (hg2Var != null && (arrayList = hg2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ig2) obj).c = jg2Var.C1 ? 1 : 0;
                }
            }
            if (!jg2Var.E1) {
                for (int i2 = 0; i2 < hg2Var.b(); i2++) {
                    ((ig2) hg2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        d99 d99Var = jg2Var.u1;
        int i3 = svb.Di;
        int w0 = svb.w0(i3, jg2Var.H0);
        jg2Var.Z1 = w0;
        d99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        jg2Var.t0(svb.w0(svb.a7, jg2Var.H0));
        if (jg2Var.E1) {
            for (int i4 = 0; i4 < hg2Var.b(); i4++) {
                ((ig2) hg2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            jg2Var.E1 = false;
            this.a = false;
        }
        jg2Var.O0();
        ku kuVar = jg2Var.O1;
        if (kuVar != null) {
            int M = ul.M(0.0f);
            int w02 = svb.w0(svb.d6, jg2Var.H0);
            int o = qo2.o(svb.w0(i3, jg2Var.H0), 76);
            kuVar.setBackground(svb.i0(M, M, M, M, w02, o, o));
        }
        ao aoVar = jg2Var.P1;
        if (aoVar != null) {
            aoVar.setTextColor(svb.w0(i3, jg2Var.H0));
        }
        int w03 = svb.w0(svb.h5, jg2Var.H0);
        jg2Var.a2 = w03;
        jg2Var.o0(w03);
    }

    @Override
    public final void b() {
        this.b.C0();
    }
}
