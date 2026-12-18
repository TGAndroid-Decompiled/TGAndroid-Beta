package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public final class zb9 implements nm6 {
    public final cc9 H;
    public final Uri b;
    public final sjb c;
    public final p97 d;
    public final cc9 e;
    public final kv2 f;
    public volatile boolean n;
    public long s;
    public rkc x;
    public boolean y;
    public final w31 h = new Object();
    public boolean r = true;
    public final long a = im6.h.getAndIncrement();
    public ob3 w = b(0, null);

    public zb9(cc9 cc9Var, Uri uri, ib3 ib3Var, p97 p97Var, cc9 cc9Var2, kv2 kv2Var) {
        this.H = cc9Var;
        this.b = uri;
        this.c = new sjb(ib3Var);
        this.d = p97Var;
        this.e = cc9Var2;
        this.f = kv2Var;
    }

    @Override
    public final void a() {
        ab3 ab3Var;
        pe4 pe4Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.n) {
            try {
                long j = this.h.a;
                ob3 b = b(j, str);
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
                    cc9 cc9Var = this.H;
                    cc9Var.L.post(new wb9(cc9Var, (byte) 0));
                }
                long j2 = open;
                this.H.N = ww5.d(this.c.a.getResponseHeaders());
                sjb sjbVar = this.c;
                ww5 ww5Var = this.H.N;
                if (ww5Var != null && (i = ww5Var.f) != -1) {
                    ab3Var = new uw5(sjbVar, i, this);
                    rkc A = this.H.A(new bc9(0, true));
                    this.x = A;
                    A.g(cc9.p0);
                } else {
                    ab3Var = sjbVar;
                }
                this.d.a0(ab3Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.H.N != null && (pe4Var = (pe4) this.d.c) != null) {
                    pe4 a = pe4Var.a();
                    if (a instanceof xt7) {
                        ((xt7) a).t = true;
                    }
                }
                if (this.r) {
                    p97 p97Var = this.d;
                    long j3 = this.s;
                    pe4 pe4Var2 = (pe4) p97Var.c;
                    pe4Var2.getClass();
                    pe4Var2.d(j, j3);
                    this.r = false;
                }
                while (i2 == 0 && !this.n) {
                    try {
                        this.f.a();
                        p97 p97Var2 = this.d;
                        w31 w31Var = this.h;
                        pe4 pe4Var3 = (pe4) p97Var2.c;
                        pe4Var3.getClass();
                        tf3 tf3Var = (tf3) p97Var2.d;
                        tf3Var.getClass();
                        i2 = pe4Var3.b(tf3Var, w31Var);
                        long R = this.d.R();
                        if (R > this.H.s + j) {
                            this.f.d();
                            cc9 cc9Var2 = this.H;
                            cc9Var2.L.post(cc9Var2.K);
                            j = R;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.R() != -1) {
                    this.h.a = this.d.R();
                }
                o3f.a(this.c);
            } finally {
                if (i2 != 1 && this.d.R() != -1) {
                    this.h.a = this.d.R();
                }
                o3f.a(this.c);
            }
        }
    }

    public final ob3 b(long j, String str) {
        Map map = cc9.o0;
        if (str != null && !str.startsWith("W/")) {
            lq lqVar = new lq(4);
            lqVar.y(map.entrySet());
            lqVar.x("If-Range", str);
            map = lqVar.f();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.H.r;
        Uri uri = this.b;
        nif.l(uri, "The uri must be set.");
        return new ob3(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override
    public final void g() {
        this.n = true;
    }
}
