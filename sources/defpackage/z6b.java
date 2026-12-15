package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class z6b {
    public final e a;
    public final long b;
    public final e41 c;
    public final y31 d;
    public final c41 e;
    public final d7b f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final y6b p;

    public z6b(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final z6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                z6b z6bVar = this.b;
                switch (b) {
                    case 0:
                        z6bVar.a();
                        return;
                    default:
                        if (!z6bVar.n && !z6bVar.o && z6bVar.m) {
                            z6bVar.n = true;
                            va vaVar = z6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(z6bVar.k);
                            }
                            if (z6bVar.e != null) {
                                z6bVar.c.b();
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
        Context q = e7b.q(eVar);
        y31 y31Var = new y31(q, eVar.getResourceProvider());
        this.d = y31Var;
        y31Var.a.f(2131624224, 32, 32, null);
        ?? x31Var = new x31(q, eVar.getResourceProvider());
        this.f = x31Var;
        x31Var.b = 3000L;
        int i = eyb.pj;
        ayb resourceProvider = eVar.getResourceProvider();
        kja kjaVar = new kja((byte) 15);
        kja kjaVar2 = new kja((byte) 16);
        int P = gzb.P(i, -1, 0, 0.0f, resourceProvider);
        kjaVar2.e(P, x31Var);
        azb w = gzb.w(101, x31Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = kjaVar;
        w.o = kjaVar2;
        w.m = false;
        w.g = P;
        c41 c41Var = new c41(eVar.getResourceProvider(), q, true, false);
        this.e = c41Var;
        c41Var.e(ii6.M0(2131744583, null));
        c41Var.b = new Runnable(this) {
            public final z6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                z6b z6bVar = this.b;
                switch (b) {
                    case 0:
                        z6bVar.a();
                        return;
                    default:
                        if (!z6bVar.n && !z6bVar.o && z6bVar.m) {
                            z6bVar.n = true;
                            va vaVar = z6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(z6bVar.k);
                            }
                            if (z6bVar.e != null) {
                                z6bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        c41Var.addView((View) x31Var, j3f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b = m41.b0(eVar).b(y31Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final z6b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                z6b z6bVar = this.b;
                switch (b2) {
                    case 0:
                        z6bVar.a();
                        return;
                    default:
                        if (!z6bVar.n && !z6bVar.o && z6bVar.m) {
                            z6bVar.n = true;
                            va vaVar = z6bVar.i;
                            if (vaVar != null) {
                                vaVar.a(z6bVar.k);
                            }
                            if (z6bVar.e != null) {
                                z6bVar.c.b();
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
