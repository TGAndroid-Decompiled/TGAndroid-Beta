package defpackage;

import android.net.Uri;
import android.os.Handler;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
public final class z4b {
    public final b15 a;
    public final t29 b = new t29(this, (byte) 13);
    public final njb c = new njb(new Handler(xec.z(), null));
    public Uri d;
    public e44 e;
    public kp f;
    public x4b g;
    public njb h;
    public vy6 i;
    public boolean j;

    public z4b(b15 b15Var) {
        this.a = b15Var;
    }

    public static nb6 a(g08 g08Var, long j, long j2) {
        mb6 mb6Var = new mb6(g08Var.a, g08Var.b, j);
        p4b p4bVar = g08Var.d;
        mb6Var.d = p4bVar.c;
        mb6Var.e = p4bVar.d;
        mb6Var.f = j2;
        mb6Var.g = p4bVar.b;
        return new nb6(mb6Var);
    }

    public final void b() {
        yye.p(this.j);
        Uri uri = this.d;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        e44 e44Var = this.e;
        e44Var.getClass();
        th5 th5Var = (th5) e44Var.b;
        yye.p(th5Var.k);
        String str = th5Var.l;
        String valueOf = String.valueOf(th5Var.c.b());
        xyd.a("_HLS_pathway", str);
        xyd.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(wb9.g(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        g08 g08Var = new g08(this.a.createDataSource(), new w73(build, 1, null, map, 0L, -1L, null, 0), 8, new w9f((byte) 26));
        vy6 vy6Var = this.i;
        vy6Var.getClass();
        vy6Var.w0(g08Var, this.b, 0);
    }
}
