package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class z29 implements ef6 {
    public final c39 E;
    public final Uri b;
    public final q9b c;
    public final f27 d;
    public final c39 e;
    public final ot2 f;
    public volatile boolean n;
    public long s;
    public p9c x;
    public boolean y;
    public final z21 h = new Object();
    public boolean r = true;
    public final long a = ze6.h.getAndIncrement();
    public r93 w = b(0, null);

    public z29(c39 c39Var, Uri uri, l93 l93Var, f27 f27Var, c39 c39Var2, ot2 ot2Var) {
        this.E = c39Var;
        this.b = uri;
        this.c = new q9b(l93Var);
        this.d = f27Var;
        this.e = c39Var2;
        this.f = ot2Var;
    }

    @Override
    public final void a() {
        d93 d93Var;
        ia4 ia4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                r93 b = b(j, str);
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
                    c39 c39Var = this.E;
                    c39Var.I.post(new w29(c39Var, (byte) 0));
                }
                long j2 = open;
                this.E.K = bq5.d(this.c.a.getResponseHeaders());
                q9b q9bVar = this.c;
                bq5 bq5Var = this.E.K;
                if (bq5Var != null && (i = bq5Var.f) != -1) {
                    d93Var = new zp5(q9bVar, i, this);
                    p9c y = this.E.y(new b39(0, true));
                    this.x = y;
                    y.g(c39.m0);
                } else {
                    d93Var = q9bVar;
                }
                this.d.X(d93Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.E.K != null && (ia4Var = (ia4) this.d.c) != null) {
                    ia4 a = ia4Var.a();
                    if (a instanceof km7) {
                        ((km7) a).t = true;
                    }
                }
                if (this.r) {
                    f27 f27Var = this.d;
                    long j3 = this.s;
                    ia4 ia4Var2 = (ia4) f27Var.c;
                    ia4Var2.getClass();
                    ia4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        ot2 ot2Var = this.f;
                        synchronized (ot2Var) {
                            while (!ot2Var.b) {
                                ot2Var.a.getClass();
                                ot2Var.wait();
                            }
                        }
                        f27 f27Var2 = this.d;
                        z21 z21Var = this.h;
                        ia4 ia4Var3 = (ia4) f27Var2.c;
                        ia4Var3.getClass();
                        hd3 hd3Var = (hd3) f27Var2.d;
                        hd3Var.getClass();
                        i2 = ia4Var3.b(hd3Var, z21Var);
                        long O = this.d.O();
                        if (O > this.E.s + j) {
                            this.f.d();
                            c39 c39Var2 = this.E;
                            c39Var2.I.post(c39Var2.H);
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
                wpe.a(this.c);
            } finally {
                if (i2 != 1 && this.d.O() != -1) {
                    this.h.a = this.d.O();
                }
                wpe.a(this.c);
            }
        }
    }

    public final r93 b(long j, String str) {
        Map map = c39.l0;
        if (str != null && !str.startsWith("W/")) {
            cq cqVar = new cq(4);
            cqVar.y(map.entrySet());
            cqVar.x("If-Range", str);
            map = cqVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.E.r;
        Uri uri = this.b;
        u4f.l(uri, "The uri must be set.");
        return new r93(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void c() {
        this.n = true;
    }
}
