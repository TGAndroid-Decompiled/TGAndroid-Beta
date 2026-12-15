package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class y6b {
    public final e a;
    public final long b;
    public final e41 c;
    public final y31 d;
    public final c41 e;
    public final c7b f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final x6b p;

    public y6b(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final y6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                y6b y6bVar = this.b;
                switch (b) {
                    case 0:
                        y6bVar.a();
                        return;
                    default:
                        if (!y6bVar.n && !y6bVar.o && y6bVar.m) {
                            y6bVar.n = true;
                            va vaVar = y6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(y6bVar.k);
                            }
                            if (y6bVar.e != null) {
                                y6bVar.c.b();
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
        Context q = d7b.q(eVar);
        y31 y31Var = new y31(q, eVar.getResourceProvider());
        this.d = y31Var;
        y31Var.a.f(2131624224, 32, 32, null);
        ?? x31Var = new x31(q, eVar.getResourceProvider());
        this.f = x31Var;
        x31Var.b = 3000L;
        int i = cyb.pj;
        yxb resourceProvider = eVar.getResourceProvider();
        jja jjaVar = new jja((byte) 15);
        jja jjaVar2 = new jja((byte) 16);
        int P = ezb.P(i, -1, 0, 0.0f, resourceProvider);
        jjaVar2.e(P, x31Var);
        yyb w = ezb.w(101, x31Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = jjaVar;
        w.o = jjaVar2;
        w.m = false;
        w.g = P;
        c41 c41Var = new c41(eVar.getResourceProvider(), q, true, false);
        this.e = c41Var;
        c41Var.e(hi6.M0(2131744583, null));
        c41Var.b = new Runnable(this) {
            public final y6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                y6b y6bVar = this.b;
                switch (b) {
                    case 0:
                        y6bVar.a();
                        return;
                    default:
                        if (!y6bVar.n && !y6bVar.o && y6bVar.m) {
                            y6bVar.n = true;
                            va vaVar = y6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(y6bVar.k);
                            }
                            if (y6bVar.e != null) {
                                y6bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        c41Var.addView((View) x31Var, h3f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b = m41.b0(eVar).b(y31Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final y6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                y6b y6bVar = this.b;
                switch (b2) {
                    case 0:
                        y6bVar.a();
                        return;
                    default:
                        if (!y6bVar.n && !y6bVar.o && y6bVar.m) {
                            y6bVar.n = true;
                            va vaVar = y6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(y6bVar.k);
                            }
                            if (y6bVar.e != null) {
                                y6bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        bm.r(r2);
        bm.g3(r2, 3000L);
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
