package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class zza {
    public final e a;
    public final long b;
    public final v31 c;
    public final p31 d;
    public final t31 e;
    public final d0b f;
    public int g;
    public long h;
    public sa i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final yza p;

    public zza(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final zza b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                zza zzaVar = this.b;
                switch (b) {
                    case 0:
                        zzaVar.a();
                        return;
                    default:
                        if (!zzaVar.n && !zzaVar.o && zzaVar.m) {
                            zzaVar.n = true;
                            sa saVar = zzaVar.i;
                            if (saVar != null) {
                                saVar.a(zzaVar.k);
                            }
                            if (zzaVar.e != null) {
                                zzaVar.c.b();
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
        Context q = e0b.q(eVar);
        p31 p31Var = new p31(q, eVar.getResourceProvider());
        this.d = p31Var;
        p31Var.a.f(2131624221, 32, 32, null);
        ?? o31Var = new o31(q, eVar.getResourceProvider());
        this.f = o31Var;
        o31Var.b = 3000L;
        int i = brb.xj;
        wqb resourceProvider = eVar.getResourceProvider();
        vpa vpaVar = new vpa((byte) 4);
        vpa vpaVar2 = new vpa((byte) 5);
        int P = asb.P(i, -1, 0, 0.0f, resourceProvider);
        vpaVar2.a(P, o31Var);
        urb w = asb.w(101, o31Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = vpaVar;
        w.o = vpaVar2;
        w.m = false;
        w.g = P;
        t31 t31Var = new t31(eVar.getResourceProvider(), q, true, false);
        this.e = t31Var;
        t31Var.e(nd6.M0(2131744648, null));
        t31Var.b = new Runnable(this) {
            public final zza b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                zza zzaVar = this.b;
                switch (b) {
                    case 0:
                        zzaVar.a();
                        return;
                    default:
                        if (!zzaVar.n && !zzaVar.o && zzaVar.m) {
                            zzaVar.n = true;
                            sa saVar = zzaVar.i;
                            if (saVar != null) {
                                saVar.a(zzaVar.k);
                            }
                            if (zzaVar.e != null) {
                                zzaVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        t31Var.addView((View) o31Var, dve.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        t31Var.e.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(30.0f), hm.L(8.0f));
        p31Var.setButton(t31Var);
        v31 b = d41.b0(eVar).b(p31Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final zza b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                zza zzaVar = this.b;
                switch (b2) {
                    case 0:
                        zzaVar.a();
                        return;
                    default:
                        if (!zzaVar.n && !zzaVar.o && zzaVar.m) {
                            zzaVar.n = true;
                            sa saVar = zzaVar.i;
                            if (saVar != null) {
                                saVar.a(zzaVar.k);
                            }
                            if (zzaVar.e != null) {
                                zzaVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        hm.r(r2);
        hm.d3(r2, 3000L);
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
