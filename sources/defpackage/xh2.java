package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class xh2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public xh2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(ub9 ub9Var, boolean z) {
        RecyclerView.n(ub9Var);
        if (ub9Var.e(16384)) {
            ub9Var.p(0, 16384);
            hlc.l(ub9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            xa9 xa9Var = recyclerView.x;
            if (xa9Var != null) {
                xa9Var.A(ub9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(ub9Var);
            }
        }
        ub9Var.t = null;
        mb9 mb9Var = (mb9) this.g;
        if (mb9Var == null) {
            mb9Var = new mb9();
            this.g = mb9Var;
        }
        int i = ub9Var.f;
        ArrayList arrayList = mb9Var.b(i).a;
        if (((lb9) mb9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        ub9Var.o();
        arrayList.add(ub9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        rb9 rb9Var = recyclerView.v0;
        if (i >= 0 && i < rb9Var.b()) {
            if (!rb9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = jl9.l(i, "invalid position ", ". State item count is ");
        l.append(rb9Var.b());
        l.append(recyclerView.D());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final xh2 c(r00 r00Var) {
        return new xh2((np4) this.c, (np4) this.d, this.a, this.b, r00Var, (k20) this.f, (xvb) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((np4) this.c).t, "audio/raw");
    }

    public final void e(xa9 xa9Var, xa9 xa9Var2) {
        ((ArrayList) this.c).clear();
        f();
        mb9 mb9Var = (mb9) this.g;
        if (mb9Var == null) {
            mb9Var = new mb9();
            this.g = mb9Var;
        }
        if (xa9Var != null) {
            mb9Var.b--;
        }
        if (mb9Var.b == 0) {
            mb9Var.a();
        }
        if (xa9Var2 != null) {
            mb9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        pn pnVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = pnVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        pnVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((ub9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ub9 V = RecyclerView.V(view);
        if (V.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (V.k()) {
            V.p.l(V);
        } else if (V.s()) {
            V.l &= -33;
        }
        i(V);
        if (recyclerView.d0 != null && !V.i()) {
            recyclerView.d0.f(V);
        }
    }

    public final void i(defpackage.ub9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh2.i(ub9):void");
    }

    public final void j(View view) {
        cb9 cb9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        ub9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (cb9Var = recyclerView.d0) != null && !cb9Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            wd6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.ub9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh2.k(int, long):ub9");
    }

    public final void l(ub9 ub9Var) {
        if (ub9Var.q) {
            ((ArrayList) this.d).remove(ub9Var);
        } else {
            ((ArrayList) this.c).remove(ub9Var);
        }
        ub9Var.p = null;
        ub9Var.q = false;
        ub9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        fb9 fb9Var = ((RecyclerView) this.h).y;
        if (fb9Var != null) {
            i = fb9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public xh2(np4 np4Var, np4 np4Var2, int i, int i2, r00 r00Var, k20 k20Var, xvb xvbVar, Object obj) {
        this.c = np4Var;
        this.d = np4Var2;
        this.a = i;
        this.b = i2;
        this.e = r00Var;
        this.f = k20Var;
        this.g = xvbVar;
        this.h = obj;
    }

    public xh2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
