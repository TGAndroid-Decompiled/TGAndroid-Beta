package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
public final class yj2 {
    public int a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public yj2(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = null;
        this.e = new ArrayList();
        this.f = DesugarCollections.unmodifiableList(arrayList);
        this.a = 2;
        this.b = 2;
    }

    public final void a(hh9 hh9Var, boolean z) {
        RecyclerView.o(hh9Var);
        if (hh9Var.e(16384)) {
            hh9Var.p(0, 16384);
            vrc.l(hh9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            lg9 lg9Var = recyclerView.x;
            if (lg9Var != null) {
                lg9Var.A(hh9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.v(hh9Var);
            }
        }
        hh9Var.t = null;
        zg9 zg9Var = (zg9) this.g;
        if (zg9Var == null) {
            zg9Var = new zg9();
            this.g = zg9Var;
        }
        int i = hh9Var.f;
        ArrayList arrayList = zg9Var.b(i).a;
        if (((yg9) zg9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        hh9Var.o();
        arrayList.add(hh9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        eh9 eh9Var = recyclerView.v0;
        if (i >= 0 && i < eh9Var.b()) {
            if (!eh9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = ss9.l(i, "invalid position ", ". State item count is ");
        l.append(eh9Var.b());
        l.append(recyclerView.E());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final yj2 c(z10 z10Var) {
        return new yj2((is4) this.c, (is4) this.d, this.a, this.b, z10Var, (r30) this.f, (l2c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((is4) this.c).t, "audio/raw");
    }

    public final void e(lg9 lg9Var, lg9 lg9Var2) {
        ((ArrayList) this.c).clear();
        f();
        zg9 zg9Var = (zg9) this.g;
        if (zg9Var == null) {
            zg9Var = new zg9();
            this.g = zg9Var;
        }
        if (lg9Var != null) {
            zg9Var.b--;
        }
        if (zg9Var.b == 0) {
            zg9Var.a();
        }
        if (lg9Var2 != null) {
            zg9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.R0;
        qo qoVar = ((RecyclerView) this.h).u0;
        int[] iArr2 = qoVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        qoVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((hh9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        hh9 W = RecyclerView.W(view);
        if (W.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (W.k()) {
            W.p.l(W);
        } else if (W.s()) {
            W.l &= -33;
        }
        i(W);
        if (recyclerView.d0 != null && !W.i()) {
            recyclerView.d0.f(W);
        }
    }

    public final void i(defpackage.hh9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj2.i(hh9):void");
    }

    public final void j(View view) {
        qg9 qg9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        hh9 W = RecyclerView.W(view);
        if (!W.e(12) && W.m() && (qg9Var = recyclerView.d0) != null && !qg9Var.c(W, W.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            W.p = this;
            W.q = true;
            arrayList.add(W);
        } else if (W.h() && !W.j() && !recyclerView.x.b) {
            ji6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.E()));
        } else {
            W.p = this;
            W.q = false;
            ((ArrayList) this.c).add(W);
        }
    }

    public final defpackage.hh9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj2.k(int, long):hh9");
    }

    public final void l(hh9 hh9Var) {
        if (hh9Var.q) {
            ((ArrayList) this.d).remove(hh9Var);
        } else {
            ((ArrayList) this.c).remove(hh9Var);
        }
        hh9Var.p = null;
        hh9Var.q = false;
        hh9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        sg9 sg9Var = ((RecyclerView) this.h).y;
        if (sg9Var != null) {
            i = sg9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public yj2(is4 is4Var, is4 is4Var2, int i, int i2, z10 z10Var, r30 r30Var, l2c l2cVar, Object obj) {
        this.c = is4Var;
        this.d = is4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = l2cVar;
        this.h = obj;
    }

    public yj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
