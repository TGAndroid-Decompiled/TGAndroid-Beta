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

    public final void a(cj9 cj9Var, boolean z) {
        RecyclerView.p(cj9Var);
        if (cj9Var.e(16384)) {
            cj9Var.p(0, 16384);
            cvc.l(cj9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            gi9 gi9Var = recyclerView.x;
            if (gi9Var != null) {
                gi9Var.A(cj9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.w(cj9Var);
            }
        }
        cj9Var.t = null;
        ui9 ui9Var = (ui9) this.g;
        if (ui9Var == null) {
            ui9Var = new ui9();
            this.g = ui9Var;
        }
        int i = cj9Var.f;
        ArrayList arrayList = ui9Var.b(i).a;
        if (((ti9) ui9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        cj9Var.o();
        arrayList.add(cj9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        zi9 zi9Var = recyclerView.v0;
        if (i >= 0 && i < zi9Var.b()) {
            if (!zi9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder m = nu9.m(i, "invalid position ", ". State item count is ");
        m.append(zi9Var.b());
        m.append(recyclerView.F());
        throw new IndexOutOfBoundsException(m.toString());
    }

    public final yj2 c(z10 z10Var) {
        return new yj2((is4) this.c, (is4) this.d, this.a, this.b, z10Var, (r30) this.f, (y4c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((is4) this.c).t, "audio/raw");
    }

    public final void e(gi9 gi9Var, gi9 gi9Var2) {
        ((ArrayList) this.c).clear();
        f();
        ui9 ui9Var = (ui9) this.g;
        if (ui9Var == null) {
            ui9Var = new ui9();
            this.g = ui9Var;
        }
        if (gi9Var != null) {
            ui9Var.b--;
        }
        if (ui9Var.b == 0) {
            ui9Var.a();
        }
        if (gi9Var2 != null) {
            ui9Var.b++;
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
        a((cj9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        cj9 X = RecyclerView.X(view);
        if (X.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (X.k()) {
            X.p.l(X);
        } else if (X.s()) {
            X.l &= -33;
        }
        i(X);
        if (recyclerView.d0 != null && !X.i()) {
            recyclerView.d0.f(X);
        }
    }

    public final void i(defpackage.cj9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj2.i(cj9):void");
    }

    public final void j(View view) {
        li9 li9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        cj9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (li9Var = recyclerView.d0) != null && !li9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
        } else if (X.h() && !X.j() && !recyclerView.x.b) {
            vi6.i("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
        } else {
            X.p = this;
            X.q = false;
            ((ArrayList) this.c).add(X);
        }
    }

    public final defpackage.cj9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj2.k(int, long):cj9");
    }

    public final void l(cj9 cj9Var) {
        if (cj9Var.q) {
            ((ArrayList) this.d).remove(cj9Var);
        } else {
            ((ArrayList) this.c).remove(cj9Var);
        }
        cj9Var.p = null;
        cj9Var.q = false;
        cj9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        ni9 ni9Var = ((RecyclerView) this.h).y;
        if (ni9Var != null) {
            i = ni9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public yj2(is4 is4Var, is4 is4Var2, int i, int i2, z10 z10Var, r30 r30Var, y4c y4cVar, Object obj) {
        this.c = is4Var;
        this.d = is4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = y4cVar;
        this.h = obj;
    }

    public yj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
