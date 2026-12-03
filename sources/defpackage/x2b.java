package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class x2b {
    public final e a;
    public final long b;
    public final u31 c;
    public final o31 d;
    public final s31 e;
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
        o31 o31Var = new o31(q, eVar.getResourceProvider());
        this.d = o31Var;
        o31Var.a.f(2131624223, 32, 32, null);
        ?? n31Var = new n31(q, eVar.getResourceProvider());
        this.f = n31Var;
        n31Var.b = 3000L;
        int i = wtb.xj;
        stb resourceProvider = eVar.getResourceProvider();
        cqa cqaVar = new cqa((byte) 8);
        cqa cqaVar2 = new cqa((byte) 9);
        int P = uub.P(i, -1, 0, 0.0f, resourceProvider);
        cqaVar2.a(P, n31Var);
        oub w = uub.w(101, n31Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = cqaVar;
        w.o = cqaVar2;
        w.m = false;
        w.g = P;
        s31 s31Var = new s31(eVar.getResourceProvider(), q, true, false);
        this.e = s31Var;
        s31Var.e(qf6.M0(2131744663, null));
        s31Var.b = new Runnable(this) {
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
        s31Var.addView((View) n31Var, sye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        s31Var.e.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(30.0f), pl.M(8.0f));
        o31Var.setButton(s31Var);
        u31 b = c41.b0(eVar).b(o31Var, -1);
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
        pl.r(r2);
        pl.f3(r2, 3000L);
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
