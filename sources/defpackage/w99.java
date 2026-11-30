package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class w99 {
    public us8 a;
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

    public static int b(na9 na9Var) {
        int i = na9Var.l;
        int i2 = i & 14;
        if (na9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = na9Var.d;
            int b = na9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(na9 na9Var, u29 u29Var, u29 u29Var2);

    public boolean c(na9 na9Var, List list) {
        return na9Var.a instanceof cl3;
    }

    public final void d(na9 na9Var) {
        us8 us8Var = this.a;
        if (us8Var != null) {
            RecyclerView recyclerView = (RecyclerView) us8Var.b;
            boolean z = true;
            na9Var.q(true);
            View view = na9Var.a;
            if (na9Var.j != null && na9Var.k == null) {
                na9Var.j = null;
            }
            na9Var.k = null;
            if ((na9Var.l & 16) == 0) {
                wh2 wh2Var = recyclerView.b;
                recyclerView.C0();
                vy6 vy6Var = recyclerView.e;
                hh2 hh2Var = (hh2) vy6Var.c;
                r29 r29Var = (r29) vy6Var.b;
                int indexOfChild = ((RecyclerView) r29Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    vy6Var.A0(view);
                } else if (hh2Var.w(indexOfChild)) {
                    hh2Var.y(indexOfChild);
                    vy6Var.A0(view);
                    r29Var.N(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    na9 V = RecyclerView.V(view);
                    wh2Var.l(V);
                    wh2Var.i(V);
                }
                recyclerView.D0(!z);
                if (!z && na9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            l89 l89Var = (l89) arrayList.get(i);
            l89Var.a.k(l89Var.b, l89Var.c, l89Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(na9 na9Var);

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

    public u29 l(ka9 ka9Var, na9 na9Var, int i, List list) {
        u29 u29Var = new u29((byte) 4);
        View view = na9Var.a;
        u29Var.b = view.getLeft();
        u29Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return u29Var;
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
