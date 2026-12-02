package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class x2b {
    public final e a;
    public final long b;
    public final t31 c;
    public final n31 d;
    public final r31 e;
    public final b3b f;
    public int g;
    public long h;
    public sa i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final w2b p;

    public x2b(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final x2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                x2b x2bVar = this.b;
                switch (b) {
                    case 0:
                        x2bVar.a();
                        return;
                    default:
                        if (!x2bVar.n && !x2bVar.o && x2bVar.m) {
                            x2bVar.n = true;
                            sa saVar = x2bVar.i;
                            if (saVar != null) {
                                saVar.a(x2bVar.k);
                            }
                            if (x2bVar.e != null) {
                                x2bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.p = r2;
        this.a = eVar;
        this.b = j;
        Context q = c3b.q(eVar);
        n31 n31Var = new n31(q, eVar.getResourceProvider());
        this.d = n31Var;
        n31Var.a.f(2131624223, 32, 32, null);
        ?? m31Var = new m31(q, eVar.getResourceProvider());
        this.f = m31Var;
        m31Var.b = 3000L;
        int i = xtb.xj;
        stb resourceProvider = eVar.getResourceProvider();
        cqa cqaVar = new cqa((byte) 8);
        cqa cqaVar2 = new cqa((byte) 9);
        int P = vub.P(i, -1, 0, 0.0f, resourceProvider);
        cqaVar2.a(P, m31Var);
        pub w = vub.w(101, m31Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = cqaVar;
        w.o = cqaVar2;
        w.m = false;
        w.g = P;
        r31 r31Var = new r31(eVar.getResourceProvider(), q, true, false);
        this.e = r31Var;
        r31Var.e(pf6.M0(2131744666, null));
        r31Var.b = new Runnable(this) {
            public final x2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                x2b x2bVar = this.b;
                switch (b) {
                    case 0:
                        x2bVar.a();
                        return;
                    default:
                        if (!x2bVar.n && !x2bVar.o && x2bVar.m) {
                            x2bVar.n = true;
                            sa saVar = x2bVar.i;
                            if (saVar != null) {
                                saVar.a(x2bVar.k);
                            }
                            if (x2bVar.e != null) {
                                x2bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        r31Var.addView((View) m31Var, tye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        r31Var.e.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(30.0f), ol.M(8.0f));
        n31Var.setButton(r31Var);
        t31 b = b41.b0(eVar).b(n31Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final x2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                x2b x2bVar = this.b;
                switch (b2) {
                    case 0:
                        x2bVar.a();
                        return;
                    default:
                        if (!x2bVar.n && !x2bVar.o && x2bVar.m) {
                            x2bVar.n = true;
                            sa saVar = x2bVar.i;
                            if (saVar != null) {
                                saVar.a(x2bVar.k);
                            }
                            if (x2bVar.e != null) {
                                x2bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        ol.r(r2);
        ol.e3(r2, 3000L);
    }

    public final void a() {
        if (!this.n && !this.o) {
            this.o = true;
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
            if (this.e != null) {
                this.c.b();
            }
        }
    }
}
