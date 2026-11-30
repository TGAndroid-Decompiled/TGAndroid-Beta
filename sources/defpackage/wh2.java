package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class wh2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public wh2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(na9 na9Var, boolean z) {
        RecyclerView.n(na9Var);
        if (na9Var.e(16384)) {
            na9Var.p(0, 16384);
            zjc.l(na9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            r99 r99Var = recyclerView.x;
            if (r99Var != null) {
                r99Var.A(na9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.r(na9Var);
            }
        }
        na9Var.t = null;
        fa9 fa9Var = (fa9) this.g;
        if (fa9Var == null) {
            fa9Var = new fa9();
            this.g = fa9Var;
        }
        int i = na9Var.f;
        ArrayList arrayList = fa9Var.b(i).a;
        if (((ea9) fa9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        na9Var.o();
        arrayList.add(na9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        ka9 ka9Var = recyclerView.v0;
        if (i >= 0 && i < ka9Var.b()) {
            if (!ka9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = ck9.m(i, "invalid position ", ". State item count is ");
        m.append(ka9Var.b());
        m.append(recyclerView.D());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final wh2 c(r00 r00Var) {
        return new wh2((ip4) this.c, (ip4) this.d, this.a, this.b, r00Var, (k20) this.f, (qub) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((ip4) this.c).t, "audio/raw");
    }

    public final void e(r99 r99Var, r99 r99Var2) {
        ((ArrayList) this.c).clear();
        f();
        fa9 fa9Var = (fa9) this.g;
        if (fa9Var == null) {
            fa9Var = new fa9();
            this.g = fa9Var;
        }
        if (r99Var != null) {
            fa9Var.b--;
        }
        if (fa9Var.b == 0) {
            fa9Var.a();
        }
        if (r99Var2 != null) {
            fa9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        on onVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = onVar.a;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        onVar.d = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((na9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        na9 V = RecyclerView.V(view);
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

    public final void i(defpackage.na9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.i(na9):void");
    }

    public final void j(View view) {
        w99 w99Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        na9 V = RecyclerView.V(view);
        if (!V.e(12) && V.m() && (w99Var = recyclerView.d0) != null && !w99Var.c(V, V.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            V.p = this;
            V.q = true;
            arrayList.add(V);
        } else if (V.h() && !V.j() && !recyclerView.x.b) {
            kr5.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.D()));
        } else {
            V.p = this;
            V.q = false;
            ((ArrayList) this.c).add(V);
        }
    }

    public final defpackage.na9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.k(int, long):na9");
    }

    public final void l(na9 na9Var) {
        if (na9Var.q) {
            ((ArrayList) this.d).remove(na9Var);
        } else {
            ((ArrayList) this.c).remove(na9Var);
        }
        na9Var.p = null;
        na9Var.q = false;
        na9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        y99 y99Var = ((RecyclerView) this.h).y;
        if (y99Var != null) {
            i = y99Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public wh2(ip4 ip4Var, ip4 ip4Var2, int i, int i2, r00 r00Var, k20 k20Var, qub qubVar, Object obj) {
        this.c = ip4Var;
        this.d = ip4Var2;
        this.a = i;
        this.b = i2;
        this.e = r00Var;
        this.f = k20Var;
        this.g = qubVar;
        this.h = obj;
    }

    public wh2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
