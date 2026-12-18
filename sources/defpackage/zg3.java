package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class zg3 implements rb7 {
    public final pp2 a;
    public final yk2 b;
    public jsf c;
    public boolean d;

    public zg3(Context context, uf3 uf3Var) {
        yk2 yk2Var = new yk2(context, (byte) 21);
        jsf jsfVar = new jsf((byte) 18);
        this.b = yk2Var;
        this.c = jsfVar;
        pp2 pp2Var = new pp2(uf3Var, jsfVar);
        this.a = pp2Var;
        if (yk2Var != ((yk2) pp2Var.e)) {
            pp2Var.e = yk2Var;
            ((HashMap) pp2Var.c).clear();
            ((HashMap) pp2Var.d).clear();
        }
    }

    public static rb7 e(Class cls, yk2 yk2Var) {
        try {
            return (rb7) cls.getConstructor(gb3.class).newInstance(yk2Var);
        } catch (Exception e) {
            ffa.o(e);
            return null;
        }
    }

    @Override
    public final rb7 a() {
        pp2 pp2Var = this.a;
        synchronized (((uf3) pp2Var.b)) {
        }
        for (rb7 rb7Var : ((HashMap) pp2Var.d).values()) {
            rb7Var.a();
        }
        return this;
    }

    @Override
    public final rb7 b(jsf jsfVar) {
        this.c = jsfVar;
        pp2 pp2Var = this.a;
        pp2Var.f = jsfVar;
        uf3 uf3Var = (uf3) pp2Var.b;
        synchronized (uf3Var) {
            uf3Var.b = jsfVar;
        }
        for (rb7 rb7Var : ((HashMap) pp2Var.d).values()) {
            rb7Var.b(jsfVar);
        }
        return this;
    }

    @Override
    public final rb7 c() {
        synchronized (((uf3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final ni0 d(g57 g57Var) {
        Uri parse;
        boolean z;
        b57 b57Var;
        y47 y47Var;
        x47 x47Var;
        g57 g57Var2 = g57Var;
        g57Var2.b.getClass();
        String scheme = g57Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(g57Var2.b.b, "application/x-image-uri");
        b57 b57Var2 = g57Var2.b;
        if (!equals) {
            int O = ovc.O(b57Var2.a, b57Var2.b);
            if (g57Var2.b.h != -9223372036854775807L) {
                uf3 uf3Var = (uf3) this.a.b;
                synchronized (uf3Var) {
                    uf3Var.c = true;
                }
                this.a.G();
            }
            try {
                pp2 pp2Var = this.a;
                HashMap hashMap = (HashMap) pp2Var.d;
                rb7 rb7Var = (rb7) hashMap.get(Integer.valueOf(O));
                if (rb7Var == null) {
                    rb7Var = (rb7) pp2Var.s(O).get();
                    rb7Var.b((jsf) pp2Var.f);
                    rb7Var.a();
                    rb7Var.c();
                    hashMap.put(Integer.valueOf(O), rb7Var);
                }
                z47 a = g57Var2.c.a();
                a57 a57Var = g57Var2.c;
                if (a57Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (a57Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (a57Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (a57Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (a57Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                a57 a57Var2 = new a57(a);
                if (!a57Var2.equals(g57Var2.c)) {
                    t47 t47Var = new t47();
                    t47Var.f = g57Var2.e.a();
                    t47Var.b = g57Var2.a;
                    t47Var.k = g57Var2.d;
                    t47Var.l = g57Var2.c.a();
                    t47Var.m = g57Var2.f;
                    b57 b57Var3 = g57Var2.b;
                    if (b57Var3 != null) {
                        t47Var.d = b57Var3.f;
                        t47Var.c = b57Var3.b;
                        t47Var.e = b57Var3.a;
                        t47Var.h = b57Var3.e;
                        t47Var.i = b57Var3.g;
                        y47 y47Var2 = b57Var3.c;
                        if (y47Var2 != null) {
                            ?? obj = new Object();
                            obj.a = y47Var2.a;
                            obj.b = y47Var2.b;
                            obj.c = y47Var2.c;
                            obj.d = y47Var2.d;
                            obj.e = y47Var2.e;
                            obj.f = y47Var2.f;
                            obj.g = y47Var2.g;
                            obj.h = y47Var2.h;
                            x47Var = obj;
                        } else {
                            x47Var = new x47();
                        }
                        t47Var.g = x47Var;
                        t47Var.j = b57Var3.d;
                        t47Var.a = b57Var3.h;
                    }
                    t47Var.l = a57Var2.a();
                    g57Var2 = t47Var.a();
                }
                ni0 d = rb7Var.d(g57Var2);
                uz5 uz5Var = g57Var2.b.g;
                if (!uz5Var.isEmpty()) {
                    ni0[] ni0VarArr = new ni0[uz5Var.size() + 1];
                    ni0VarArr[0] = d;
                    for (int i = 0; i < uz5Var.size(); i++) {
                        dw4 dw4Var = new dw4();
                        dw4Var.s = ns7.n(((f57) uz5Var.get(i)).b);
                        dw4Var.d = ((f57) uz5Var.get(i)).c;
                        dw4Var.e = ((f57) uz5Var.get(i)).d;
                        dw4Var.f = ((f57) uz5Var.get(i)).e;
                        dw4Var.b = ((f57) uz5Var.get(i)).f;
                        dw4Var.a = ((f57) uz5Var.get(i)).g;
                        ew4 ew4Var = new ew4(dw4Var);
                        oa2 oa2Var = new oa2(this, ew4Var, (byte) 23);
                        yk2 yk2Var = this.b;
                        td8 td8Var = new td8(oa2Var, (byte) 23);
                        re3 re3Var = new re3((byte) 2);
                        ?? obj2 = new Object();
                        if (this.c.s(ew4Var)) {
                            dw4 a2 = ew4Var.a();
                            a2.s = ns7.n("application/x-media3-cues");
                            a2.k = ew4Var.t;
                            a2.T = this.c.b1(ew4Var);
                            ew4Var = new ew4(a2);
                        }
                        ew4 ew4Var2 = ew4Var;
                        int i2 = i + 1;
                        String uri = ((f57) uz5Var.get(i)).a.toString();
                        u47 u47Var = new u47();
                        x47 x47Var2 = new x47();
                        List list = Collections.EMPTY_LIST;
                        xu4 xu4Var = uz5.b;
                        hp9 hp9Var = hp9.e;
                        z47 z47Var = new z47();
                        c57 c57Var = c57.d;
                        if (uri == null) {
                            parse = null;
                        } else {
                            parse = Uri.parse(uri);
                        }
                        if (x47Var2.b != null && x47Var2.a == null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        nif.q(z);
                        if (parse != null) {
                            if (x47Var2.a != null) {
                                y47Var = new y47(x47Var2);
                            } else {
                                y47Var = null;
                            }
                            b57Var = new b57(parse, null, y47Var, null, list, null, hp9Var, -9223372036854775807L);
                        } else {
                            b57Var = null;
                        }
                        g57 g57Var3 = new g57("", new v47(u47Var), b57Var, new a57(z47Var), o57.M, c57Var);
                        g57Var3.b.getClass();
                        ni0VarArr[i2] = new ec9(g57Var3, yk2Var, td8Var, re3Var.s(g57Var3), obj2, 1048576, ew4Var2);
                    }
                    d = new gf7(ni0VarArr);
                }
                boolean z2 = this.d;
                w47 w47Var = g57Var2.e;
                if (w47Var.b != 0 || w47Var.d != Long.MIN_VALUE || w47Var.f) {
                    w84 w84Var = new w84(d);
                    w47 w47Var2 = g57Var2.e;
                    nif.q(!w84Var.c);
                    w84Var.e = w47Var2.a();
                    nif.q(!w84Var.c);
                    w84Var.b = z2;
                    w84Var.c = true;
                    d = new bn2(w84Var);
                }
                g57Var2.b.getClass();
                if (g57Var2.b.d == null) {
                    return d;
                }
                v0e.g("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                ffa.o(e);
                return null;
            }
        }
        long j = b57Var2.h;
        String str = ovc.a;
        throw null;
    }
}
