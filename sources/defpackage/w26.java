package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
public final class w26 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public w26(Context context, rq2 rq2Var, l95 l95Var, ozc ozcVar, Executor executor, qj3 qj3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = rq2Var;
        this.d = l95Var;
        this.e = ozcVar;
        this.g = executor;
        this.f = qj3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        v26 v26Var = new v26(new qf4(l95Var, ozcVar, z, z2));
        sparseArray.put(1, v26Var);
        sparseArray.put(4, v26Var);
        sparseArray.put(2, new v26(new ym0(l95Var, ozcVar, z3)));
        sparseArray.put(3, new v26(new s3c(l95Var, ozcVar)));
    }

    public static on6 a(de8 de8Var, long j, long j2) {
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        return new on6(nn6Var);
    }

    public final void b() {
        tjf.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        sp4 sp4Var = (sp4) this.f;
        sp4Var.getClass();
        bt5 bt5Var = (bt5) sp4Var.b;
        tjf.q(bt5Var.k);
        String str = bt5Var.l;
        String valueOf = String.valueOf(bt5Var.c.b());
        fle.a("_HLS_pathway", str);
        fle.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(eq9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        de8 de8Var = new de8(((w55) this.b).createDataSource(), new qc3(build, 1, null, map, 0L, -1L, null, 0), 8, new mqf((byte) 27));
        ma7 ma7Var = (ma7) this.j;
        ma7Var.getClass();
        ma7Var.C0(de8Var, (ap8) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            v26 v26Var = (v26) sparseArray.get(sparseArray.keyAt(i));
            if (!v26Var.d) {
                v26Var.d = true;
                v26Var.a.l();
                oi3 oi3Var = v26Var.b;
                if (oi3Var != null) {
                    oi3Var.release();
                }
            }
        }
    }

    public final void d(int r19, defpackage.n05 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w26.d(int, n05):void");
    }

    public w26(w55 w55Var) {
        this.b = w55Var;
        this.c = new ap8(this, (byte) 23);
        this.d = new a0c(new Handler(swc.B(), null));
    }
}
