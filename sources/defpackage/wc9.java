package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class wc9 {
    public xc9 a;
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

    public static int b(od9 od9Var) {
        int i = od9Var.l;
        int i2 = i & 14;
        if (od9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = od9Var.d;
            int b = od9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(od9 od9Var, v59 v59Var, v59 v59Var2);

    public boolean c(od9 od9Var, List list) {
        return od9Var.a instanceof pm3;
    }

    public final void d(od9 od9Var) {
        xc9 xc9Var = this.a;
        if (xc9Var != null) {
            RecyclerView recyclerView = (RecyclerView) xc9Var.b;
            boolean z = true;
            od9Var.q(true);
            View view = od9Var.a;
            if (od9Var.j != null && od9Var.k == null) {
                od9Var.j = null;
            }
            od9Var.k = null;
            if ((od9Var.l & 16) == 0) {
                dj2 dj2Var = recyclerView.b;
                recyclerView.D0();
                n17 n17Var = recyclerView.e;
                oi2 oi2Var = (oi2) n17Var.c;
                fw8 fw8Var = (fw8) n17Var.b;
                int indexOfChild = ((RecyclerView) fw8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    n17Var.C0(view);
                } else if (oi2Var.y(indexOfChild)) {
                    oi2Var.A(indexOfChild);
                    n17Var.C0(view);
                    fw8Var.V(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    od9 V = RecyclerView.V(view);
                    dj2Var.l(V);
                    dj2Var.i(V);
                }
                recyclerView.E0(!z);
                if (!z && od9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lb9 lb9Var = (lb9) arrayList.get(i);
            lb9Var.a.o(lb9Var.b, lb9Var.c, lb9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(od9 od9Var);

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

    public v59 l(ld9 ld9Var, od9 od9Var, int i, List list) {
        v59 v59Var = new v59((byte) 4);
        View view = od9Var.a;
        v59Var.b = view.getLeft();
        v59Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return v59Var;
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
