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

    public final void a(eh9 eh9Var, boolean z) {
        RecyclerView.o(eh9Var);
        if (eh9Var.e(16384)) {
            eh9Var.p(0, 16384);
            rrc.l(eh9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            ig9 ig9Var = recyclerView.x;
            if (ig9Var != null) {
                ig9Var.A(eh9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.v(eh9Var);
            }
        }
        eh9Var.t = null;
        wg9 wg9Var = (wg9) this.g;
        if (wg9Var == null) {
            wg9Var = new wg9();
            this.g = wg9Var;
        }
        int i = eh9Var.f;
        ArrayList arrayList = wg9Var.b(i).a;
        if (((vg9) wg9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        eh9Var.o();
        arrayList.add(eh9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        bh9 bh9Var = recyclerView.v0;
        if (i >= 0 && i < bh9Var.b()) {
            if (!bh9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = ps9.l(i, "invalid position ", ". State item count is ");
        l.append(bh9Var.b());
        l.append(recyclerView.E());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final yj2 c(z10 z10Var) {
        return new yj2((hs4) this.c, (hs4) this.d, this.a, this.b, z10Var, (r30) this.f, (h2c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((hs4) this.c).t, "audio/raw");
    }

    public final void e(ig9 ig9Var, ig9 ig9Var2) {
        ((ArrayList) this.c).clear();
        f();
        wg9 wg9Var = (wg9) this.g;
        if (wg9Var == null) {
            wg9Var = new wg9();
            this.g = wg9Var;
        }
        if (ig9Var != null) {
            wg9Var.b--;
        }
        if (wg9Var.b == 0) {
            wg9Var.a();
        }
        if (ig9Var2 != null) {
            wg9Var.b++;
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
        a((eh9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        eh9 W = RecyclerView.W(view);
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

    public final void i(defpackage.eh9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj2.i(eh9):void");
    }

    public final void j(View view) {
        ng9 ng9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        eh9 W = RecyclerView.W(view);
        if (!W.e(12) && W.m() && (ng9Var = recyclerView.d0) != null && !ng9Var.c(W, W.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            W.p = this;
            W.q = true;
            arrayList.add(W);
        } else if (W.h() && !W.j() && !recyclerView.x.b) {
            gi6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.E()));
        } else {
            W.p = this;
            W.q = false;
            ((ArrayList) this.c).add(W);
        }
    }

    public final defpackage.eh9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj2.k(int, long):eh9");
    }

    public final void l(eh9 eh9Var) {
        if (eh9Var.q) {
            ((ArrayList) this.d).remove(eh9Var);
        } else {
            ((ArrayList) this.c).remove(eh9Var);
        }
        eh9Var.p = null;
        eh9Var.q = false;
        eh9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        pg9 pg9Var = ((RecyclerView) this.h).y;
        if (pg9Var != null) {
            i = pg9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public yj2(hs4 hs4Var, hs4 hs4Var2, int i, int i2, z10 z10Var, r30 r30Var, h2c h2cVar, Object obj) {
        this.c = hs4Var;
        this.d = hs4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = h2cVar;
        this.h = obj;
    }

    public yj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
