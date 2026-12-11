package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class z39 implements ig6 {
    public final c49 E;
    public final Uri b;
    public final hab c;
    public final x27 d;
    public final c49 e;
    public final st2 f;
    public volatile boolean n;
    public long s;
    public dac x;
    public boolean y;
    public final e31 h = new Object();
    public boolean r = true;
    public final long a = dg6.h.getAndIncrement();
    public u93 w = b(0, null);

    public z39(c49 c49Var, Uri uri, o93 o93Var, x27 x27Var, c49 c49Var2, st2 st2Var) {
        this.E = c49Var;
        this.b = uri;
        this.c = new hab(o93Var);
        this.d = x27Var;
        this.e = c49Var2;
        this.f = st2Var;
    }

    @Override
    public final void a() {
        g93 g93Var;
        la4 la4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                u93 b = b(j, str);
                this.w = b;
                long open = this.c.open(b);
                if (this.n) {
                    return;
                }
                List list = (List) this.c.a.getResponseHeaders().get("ETag");
                if (list != null && !list.isEmpty()) {
                    str = (String) list.get(0);
                } else {
                    str = null;
                }
                if (open != -1) {
                    open += j;
                    c49 c49Var = this.E;
                    c49Var.I.post(new w39(c49Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = er5.d(this.c.a.getResponseHeaders());
                hab habVar = this.c;
                er5 er5Var = this.E.K;
                if (er5Var != null && (i = er5Var.f) != -1) {
                    g93Var = new cr5(habVar, i, this);
                    dac y = this.E.y(new b49(0, true));
                    this.x = y;
                    y.g(c49.m0);
                } else {
                    g93Var = habVar;
                }
                this.d.W(g93Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (la4Var = (la4) this.d.c) != null) {
                    la4 a = la4Var.a();
                    if (a instanceof dn7) {
                        ((dn7) a).t = true;
                    }
                }
                if (this.r) {
                    x27 x27Var = this.d;
                    long j3 = this.s;
                    la4 la4Var2 = (la4) x27Var.c;
                    la4Var2.getClass();
                    la4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        st2 st2Var = this.f;
                        synchronized (st2Var) {
                            while (!st2Var.b) {
                                st2Var.a.getClass();
                                st2Var.wait();
                            }
                        }
                        x27 x27Var2 = this.d;
                        e31 e31Var = this.h;
                        la4 la4Var3 = (la4) x27Var2.c;
                        la4Var3.getClass();
                        kd3 kd3Var = (kd3) x27Var2.d;
                        kd3Var.getClass();
                        i2 = la4Var3.b(kd3Var, e31Var);
                        long O = this.d.O();
                        if (O > this.E.s + j) {
                            this.f.d();
                            c49 c49Var2 = this.E;
                            c49Var2.I.post(c49Var2.H);
                            j = O;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                hqe.a(this.c);
            } finally {
                if (i2 != 1 && this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                hqe.a(this.c);
            }
        }
    }

    public final u93 b(long j, String str) {
        Map map = c49.l0;
        if (str != null && !str.startsWith("W/")) {
            jq jqVar = new jq(4);
            jqVar.x(map.entrySet());
            jqVar.w("If-Range", str);
            map = jqVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        g5f.l(uri, "The uri must be set.");
        return new u93(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
