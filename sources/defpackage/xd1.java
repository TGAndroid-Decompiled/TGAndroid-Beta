package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import android.widget.FrameLayout;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import org.telegram.ui.ActionBar.e;
public final class xd1 {
    public final Object a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public xd1(Context context, xn2 xn2Var, g55 g55Var, mef mefVar, Executor executor, pg3 pg3Var, boolean z, boolean z2, boolean z3) {
        this.a = context;
        this.c = xn2Var;
        this.d = g55Var;
        this.e = mefVar;
        this.g = executor;
        this.f = pg3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.b = z2;
        dx5 dx5Var = new dx5(new wb4(g55Var, mefVar, z, z2));
        sparseArray.put(1, dx5Var);
        sparseArray.put(4, dx5Var);
        sparseArray.put(2, new dx5(new zl0(g55Var, mefVar, z3)));
        sparseArray.put(3, new dx5(new lie(g55Var, mefVar)));
    }

    public static ih6 a(w88 w88Var, long j, long j2) {
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        return new ih6(hh6Var);
    }

    public final void b() {
        this.i = null;
        o41 o41Var = (o41) this.j;
        if (o41Var != null) {
            o41Var.b();
            this.j = null;
        }
    }

    public final void c() {
        wyh.q(this.b);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        zd3 zd3Var = (zd3) this.f;
        zd3Var.getClass();
        jn5 jn5Var = (jn5) zd3Var.b;
        wyh.q(jn5Var.k);
        String str = jn5Var.l;
        String valueOf = String.valueOf(jn5Var.c.b());
        seh.a("_HLS_pathway", str);
        seh.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(lj9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        w88 w88Var = new w88(((t15) this.a).createDataSource(), new o93(build, 1, null, map, 0L, -1L, null, 0), 8, new yji((byte) 27));
        d57 d57Var = (d57) this.j;
        d57Var.getClass();
        d57Var.q0(w88Var, (h39) this.c, 0);
    }

    public final void d() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            dx5 dx5Var = (dx5) sparseArray.get(sparseArray.keyAt(i));
            if (!dx5Var.d) {
                dx5Var.d = true;
                dx5Var.a.l();
                nf3 nf3Var = dx5Var.b;
                if (nf3Var != null) {
                    nf3Var.release();
                }
            }
        }
    }

    public final void e(int r19, defpackage.kw4 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd1.e(int, kw4):void");
    }

    public final void f(long j, long j2, boolean z) {
        boolean z2;
        o41 f;
        ule uleVar = (ule) this.e;
        Context context = (Context) this.a;
        if (!z) {
            b();
            return;
        }
        if (((i41) this.i) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            i41 i41Var = new i41(context, uleVar);
            this.i = i41Var;
            i41Var.a.setAutoRepeat(true);
            ((i41) this.i).a.f(2131624005, 32, 32, null);
            ((i41) this.i).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            i41 i41Var2 = (i41) this.i;
            String str = (String) this.g;
            if (str == null) {
                str = fj6.a0(null, null, 2131744128, (String) this.f);
            }
            i41Var2.setMultilineTitle(str);
            m41 m41Var = new m41(uleVar, context, true);
            m41Var.b = new nt0(this, (byte) 25);
            ((i41) this.i).setButton(m41Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = o41.g(eVar, (i41) this.i, -1);
            } else {
                f = o41.f((FrameLayout) this.c, (i41) this.i, -1);
            }
            this.j = f;
        }
        if (j2 > 0) {
            ((i41) this.i).c.c(fj6.a0(null, null, 2131744126, nm.j0(Math.min(j, j2), false, false), nm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((o41) this.j).k(this.b);
        }
    }

    public xd1(e eVar, String str, Runnable runnable) {
        this.b = true;
        this.a = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.f = str;
        this.h = runnable;
    }

    public xd1(Context context, FrameLayout frameLayout, ule uleVar, String str, Runnable runnable) {
        this.b = true;
        this.a = context;
        this.c = frameLayout;
        this.d = null;
        this.e = uleVar;
        this.f = str;
        this.h = runnable;
    }

    public xd1(t15 t15Var) {
        this.a = t15Var;
        this.c = new h39(this, (byte) 17);
        this.d = new krb(new Handler(lbf.B(), null));
    }
}
