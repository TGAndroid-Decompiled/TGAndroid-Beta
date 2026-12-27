package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class yo9 {
    public qs8 a;
    public ArrayList b;
    public short c;
    public short d;
    public short e;
    public short f;
    public short g;
    public Interpolator h;
    public Interpolator i;
    public Interpolator j;
    public Interpolator k;
    public short l;

    public static int b(pp9 pp9Var) {
        int i = pp9Var.l;
        int i2 = i & 14;
        if (pp9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = pp9Var.d;
            int b = pp9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(pp9 pp9Var, ai9 ai9Var, ai9 ai9Var2);

    public boolean c(pp9 pp9Var, List list) {
        return pp9Var.a instanceof xq3;
    }

    public final void d(pp9 pp9Var) {
        qs8 qs8Var = this.a;
        if (qs8Var != null) {
            RecyclerView recyclerView = (RecyclerView) qs8Var.b;
            boolean z = true;
            pp9Var.q(true);
            View view = pp9Var.a;
            if (pp9Var.j != null && pp9Var.k == null) {
                pp9Var.j = null;
            }
            pp9Var.k = null;
            if ((pp9Var.l & 16) == 0) {
                vl2 vl2Var = recyclerView.b;
                recyclerView.F0();
                ta7 ta7Var = recyclerView.e;
                gl2 gl2Var = (gl2) ta7Var.c;
                kc5 kc5Var = (kc5) ta7Var.b;
                int indexOfChild = ((RecyclerView) kc5Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    ta7Var.D0(view);
                } else if (gl2Var.F(indexOfChild)) {
                    gl2Var.H(indexOfChild);
                    ta7Var.D0(view);
                    kc5Var.g1(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    pp9 X = RecyclerView.X(view);
                    vl2Var.l(X);
                    vl2Var.i(X);
                }
                recyclerView.G0(!z);
                if (!z && pp9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pn9 pn9Var = (pn9) arrayList.get(i);
            pn9Var.a.d(pn9Var.b, pn9Var.c, pn9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(pp9 pp9Var);

    public abstract void g();

    public long h() {
        return this.c;
    }

    public long i() {
        return Math.max(this.f, this.g);
    }

    public long j() {
        return this.e;
    }

    public abstract boolean k();

    public ai9 l(mp9 mp9Var, pp9 pp9Var, int i, List list) {
        ai9 ai9Var = new ai9((byte) 4);
        View view = pp9Var.a;
        ai9Var.b = view.getLeft();
        ai9Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return ai9Var;
    }

    public abstract void m();

    public final void n(long j) {
        ?? r1 = (int) j;
        this.c = r1;
        this.e = r1;
        this.d = r1;
        this.f = r1;
        this.g = r1;
    }

    public final void o(Interpolator interpolator) {
        this.h = interpolator;
        this.i = interpolator;
        this.j = interpolator;
        this.k = interpolator;
    }
}
