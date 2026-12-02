package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public abstract class xc9 {
    public yc9 a;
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

    public static int b(pd9 pd9Var) {
        int i = pd9Var.l;
        int i2 = i & 14;
        if (pd9Var.h()) {
            return 4;
        }
        if ((i & 4) == 0) {
            int i3 = pd9Var.d;
            int b = pd9Var.b();
            if (i3 != -1 && b != -1 && i3 != b) {
                return i2 | 2048;
            }
            return i2;
        }
        return i2;
    }

    public abstract boolean a(pd9 pd9Var, w59 w59Var, w59 w59Var2);

    public boolean c(pd9 pd9Var, List list) {
        return pd9Var.a instanceof pm3;
    }

    public final void d(pd9 pd9Var) {
        yc9 yc9Var = this.a;
        if (yc9Var != null) {
            RecyclerView recyclerView = (RecyclerView) yc9Var.b;
            boolean z = true;
            pd9Var.q(true);
            View view = pd9Var.a;
            if (pd9Var.j != null && pd9Var.k == null) {
                pd9Var.j = null;
            }
            pd9Var.k = null;
            if ((pd9Var.l & 16) == 0) {
                dj2 dj2Var = recyclerView.b;
                recyclerView.D0();
                o17 o17Var = recyclerView.e;
                oi2 oi2Var = (oi2) o17Var.c;
                gw8 gw8Var = (gw8) o17Var.b;
                int indexOfChild = ((RecyclerView) gw8Var.b).indexOfChild(view);
                if (indexOfChild == -1) {
                    o17Var.C0(view);
                } else if (oi2Var.y(indexOfChild)) {
                    oi2Var.A(indexOfChild);
                    o17Var.C0(view);
                    gw8Var.V(indexOfChild);
                } else {
                    z = false;
                }
                if (z) {
                    pd9 V = RecyclerView.V(view);
                    dj2Var.l(V);
                    dj2Var.i(V);
                }
                recyclerView.E0(!z);
                if (!z && pd9Var.l()) {
                    recyclerView.removeDetachedView(view, false);
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mb9 mb9Var = (mb9) arrayList.get(i);
            mb9Var.a.o(mb9Var.b, mb9Var.c, mb9Var.d, false);
        }
        arrayList.clear();
    }

    public abstract void f(pd9 pd9Var);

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

    public w59 l(md9 md9Var, pd9 pd9Var, int i, List list) {
        w59 w59Var = new w59((byte) 4);
        View view = pd9Var.a;
        w59Var.b = view.getLeft();
        w59Var.c = view.getTop();
        view.getRight();
        view.getBottom();
        return w59Var;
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
