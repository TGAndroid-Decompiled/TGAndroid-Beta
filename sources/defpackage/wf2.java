package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class wf2 implements dke {
    public boolean a = false;
    public final hg2 b;

    public wf2(hg2 hg2Var) {
        this.b = hg2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        hg2 hg2Var = this.b;
        fg2 fg2Var = hg2Var.p1;
        if (f == 0.0f && !this.a) {
            if (fg2Var != null && (arrayList = fg2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((gg2) obj).c = hg2Var.F1 ? 1 : 0;
                }
            }
            if (!hg2Var.H1) {
                for (int i2 = 0; i2 < fg2Var.b(); i2++) {
                    ((gg2) fg2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        pa9 pa9Var = hg2Var.x1;
        int i3 = aje.xi;
        int u0 = aje.u0(i3, hg2Var.K0);
        hg2Var.c2 = u0;
        pa9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        hg2Var.u0(aje.u0(aje.U6, hg2Var.K0));
        if (hg2Var.H1) {
            for (int i4 = 0; i4 < fg2Var.b(); i4++) {
                ((gg2) fg2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            hg2Var.H1 = false;
            this.a = false;
        }
        hg2Var.P0();
        u6a u6aVar = hg2Var.R1;
        if (u6aVar != null) {
            int M = nm.M(0.0f);
            int u02 = aje.u0(aje.X5, hg2Var.K0);
            int p = ro2.p(aje.u0(i3, hg2Var.K0), 76);
            u6aVar.setBackground(aje.h0(M, M, M, M, u02, p, p));
        }
        vo voVar = hg2Var.S1;
        if (voVar != null) {
            voVar.setTextColor(aje.u0(i3, hg2Var.K0));
        }
        int u03 = aje.u0(aje.b5, hg2Var.K0);
        hg2Var.d2 = u03;
        hg2Var.p0(u03);
    }

    @Override
    public final void b() {
        this.b.D0();
    }
}
