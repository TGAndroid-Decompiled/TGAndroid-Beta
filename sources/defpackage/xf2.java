package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class xf2 implements bne {
    public boolean a = false;
    public final ig2 b;

    public xf2(ig2 ig2Var) {
        this.b = ig2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        ig2 ig2Var = this.b;
        gg2 gg2Var = ig2Var.p1;
        if (f == 0.0f && !this.a) {
            if (gg2Var != null && (arrayList = gg2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((hg2) obj).c = ig2Var.F1 ? 1 : 0;
                }
            }
            if (!ig2Var.H1) {
                for (int i2 = 0; i2 < gg2Var.b(); i2++) {
                    ((hg2) gg2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        ic9 ic9Var = ig2Var.x1;
        int i3 = yle.xi;
        int u0 = yle.u0(i3, ig2Var.K0);
        ig2Var.c2 = u0;
        ic9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        ig2Var.u0(yle.u0(yle.U6, ig2Var.K0));
        if (ig2Var.H1) {
            for (int i4 = 0; i4 < gg2Var.b(); i4++) {
                ((hg2) gg2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            ig2Var.H1 = false;
            this.a = false;
        }
        ig2Var.P0();
        p8a p8aVar = ig2Var.R1;
        if (p8aVar != null) {
            int M = nm.M(0.0f);
            int u02 = yle.u0(yle.X5, ig2Var.K0);
            int p = so2.p(yle.u0(i3, ig2Var.K0), 76);
            p8aVar.setBackground(yle.h0(M, M, M, M, u02, p, p));
        }
        vo voVar = ig2Var.S1;
        if (voVar != null) {
            voVar.setTextColor(yle.u0(i3, ig2Var.K0));
        }
        int u03 = yle.u0(yle.b5, ig2Var.K0);
        ig2Var.d2 = u03;
        ig2Var.p0(u03);
    }

    @Override
    public final void b() {
        this.b.D0();
    }
}
