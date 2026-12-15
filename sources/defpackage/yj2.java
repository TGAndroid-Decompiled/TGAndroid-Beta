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

    public final void a(bh9 bh9Var, boolean z) {
        RecyclerView.o(bh9Var);
        if (bh9Var.e(16384)) {
            bh9Var.p(0, 16384);
            jrc.l(bh9Var.a, null);
        }
        if (z) {
            RecyclerView recyclerView = (RecyclerView) this.h;
            fg9 fg9Var = recyclerView.x;
            if (fg9Var != null) {
                fg9Var.A(bh9Var);
            }
            if (recyclerView.v0 != null) {
                recyclerView.f.o(bh9Var);
            }
        }
        bh9Var.t = null;
        tg9 tg9Var = (tg9) this.g;
        if (tg9Var == null) {
            tg9Var = new tg9();
            this.g = tg9Var;
        }
        int i = bh9Var.f;
        ArrayList arrayList = tg9Var.b(i).a;
        if (((sg9) tg9Var.a.get(i)).b <= arrayList.size()) {
            return;
        }
        bh9Var.o();
        arrayList.add(bh9Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        yg9 yg9Var = recyclerView.v0;
        if (i >= 0 && i < yg9Var.b()) {
            if (!yg9Var.g) {
                return i;
            }
            return recyclerView.d.f(i, 0);
        }
        StringBuilder l = ms9.l(i, "invalid position ", ". State item count is ");
        l.append(yg9Var.b());
        l.append(recyclerView.E());
        throw new IndexOutOfBoundsException(l.toString());
    }

    public final yj2 c(z10 z10Var) {
        return new yj2((fs4) this.c, (fs4) this.d, this.a, this.b, z10Var, (r30) this.f, (a2c) this.g, this.h);
    }

    public final boolean d() {
        return Objects.equals(((fs4) this.c).t, "audio/raw");
    }

    public final void e(fg9 fg9Var, fg9 fg9Var2) {
        ((ArrayList) this.c).clear();
        f();
        tg9 tg9Var = (tg9) this.g;
        if (tg9Var == null) {
            tg9Var = new tg9();
            this.g = tg9Var;
        }
        if (fg9Var != null) {
            tg9Var.b--;
        }
        if (tg9Var.b == 0) {
            tg9Var.a();
        }
        if (fg9Var2 != null) {
            tg9Var.b++;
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
        a((bh9) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        bh9 W = RecyclerView.W(view);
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

    public final void i(defpackage.bh9 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj2.i(bh9):void");
    }

    public final void j(View view) {
        kg9 kg9Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        bh9 W = RecyclerView.W(view);
        if (!W.e(12) && W.m() && (kg9Var = recyclerView.d0) != null && !kg9Var.c(W, W.d())) {
            ArrayList arrayList = (ArrayList) this.d;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.d = arrayList;
            }
            W.p = this;
            W.q = true;
            arrayList.add(W);
        } else if (W.h() && !W.j() && !recyclerView.x.b) {
            ei6.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.E()));
        } else {
            W.p = this;
            W.q = false;
            ((ArrayList) this.c).add(W);
        }
    }

    public final defpackage.bh9 k(int r29, long r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj2.k(int, long):bh9");
    }

    public final void l(bh9 bh9Var) {
        if (bh9Var.q) {
            ((ArrayList) this.d).remove(bh9Var);
        } else {
            ((ArrayList) this.c).remove(bh9Var);
        }
        bh9Var.p = null;
        bh9Var.q = false;
        bh9Var.l &= -33;
    }

    public final void m() {
        int i;
        ArrayList arrayList = (ArrayList) this.e;
        mg9 mg9Var = ((RecyclerView) this.h).y;
        if (mg9Var != null) {
            i = mg9Var.i;
        } else {
            i = 0;
        }
        this.b = this.a + i;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.b; size--) {
            g(size);
        }
    }

    public yj2(fs4 fs4Var, fs4 fs4Var2, int i, int i2, z10 z10Var, r30 r30Var, a2c a2cVar, Object obj) {
        this.c = fs4Var;
        this.d = fs4Var2;
        this.a = i;
        this.b = i2;
        this.e = z10Var;
        this.f = r30Var;
        this.g = a2cVar;
        this.h = obj;
    }

    public yj2(String str, Uri uri, String str2) {
        this.c = str;
        this.g = uri;
        this.d = str2;
    }
}
