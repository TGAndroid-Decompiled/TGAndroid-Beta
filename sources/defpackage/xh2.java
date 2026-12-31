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

    public final void a(rc9 rc9Var, boolean z) {
        RecyclerView.p(rc9Var);
        if (rc9Var.e(16384)) {
            rc9Var.p(0, 16384);
            fqf.l(rc9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            vb9 vb9Var = recyclerView.x;
            if (vb9Var != null) {
                vb9Var.A(rc9Var);
            }
            if (recyclerView.y0 != null) {
                recyclerView.f.R(rc9Var);
            }
        }
        rc9Var.t = null;
        jc9 jc9Var = (jc9) this.g;
        if (jc9Var == null) {
            jc9Var = new jc9();
            this.g = jc9Var;
        }
        int i = rc9Var.f;
        ArrayList arrayList = jc9Var.b(i).a;
        if (((ic9) jc9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        rc9Var.o();
        arrayList.add(rc9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        oc9 oc9Var = recyclerView.y0;
        if (i >= 0 && i < oc9Var.b()) {
            if (!oc9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder n = loa.n(i, "invalid position ", ". State item count is ");
        n.append(oc9Var.b());
        n.append(recyclerView.F());
        throw new IndexOutOfBoundsException(n.toString());
    }

    public final xh2 c(o20 o20Var) {
        return new xh2((qq4) this.c, (qq4) this.d, this.a, this.b, o20Var, (g40) this.f, (zye) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((qq4) this.c).t, "audio/raw");
    }

    public final void e(vb9 vb9Var, vb9 vb9Var2) {
        ((ArrayList) this.c).clear();
        f();
        jc9 jc9Var = (jc9) this.g;
        if (jc9Var == null) {
            jc9Var = new jc9();
            this.g = jc9Var;
        }
        if (vb9Var != null) {
            jc9Var.b--;
        }
        if (jc9Var.b == 0) {
            jc9Var.a();
        }
        if (vb9Var2 != null) {
            jc9Var.b++;
        }
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.U0;
        ep epVar = ((RecyclerView) this.h).x0;
        int[] iArr2 = epVar.b;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        epVar.e = 0;
    }

    public final void g(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        a((rc9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        rc9 X = RecyclerView.X(view);
        if (X.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (X.k()) {
            X.p.l(X);
        } else if (X.s()) {
            X.l &= -33;
        }
        i(X);
        if (recyclerView.g0 != null && !X.i()) {
            recyclerView.g0.f(X);
        }
    }

    public final void i(defpackage.rc9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh2.i(rc9):void");
    }

    public final void j(View view) {
        ac9 ac9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        rc9 X = RecyclerView.X(view);
        if (!X.e(12) && X.m() && (ac9Var = recyclerView.g0) != null && !ac9Var.c(X, X.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            X.p = this;
            X.q = true;
            arrayList.add(X);
        } else if (X.h() && !X.j() && !recyclerView.x.b) {
            qf6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
        } else {
            X.p = this;
            X.q = false;
            ((ArrayList) this.c).add(X);
        }
    }

    public final defpackage.rc9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh2.k(int, long):rc9");
    }

    public final void l(rc9 rc9Var) {
        if (rc9Var.q) {
            ((ArrayList) this.d).remove(rc9Var);
        } else {
            ((ArrayList) this.c).remove(rc9Var);
        }
        rc9Var.p = null;
        rc9Var.q = false;
        rc9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        cc9 cc9Var = ((RecyclerView) this.h).y;
        if (cc9Var != null) {
            i = cc9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public xh2(qq4 qq4Var, qq4 qq4Var2, int i, int i2, o20 o20Var, g40 g40Var, zye zyeVar, Object obj) {
        this.c = qq4Var;
        this.d = qq4Var2;
        this.a = i;
        this.b = i2;
        this.e = o20Var;
        this.f = g40Var;
        this.g = zyeVar;
        this.h = obj;
    }

    public xh2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
