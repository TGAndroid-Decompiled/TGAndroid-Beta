package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class ye1 implements wcc {
    public final kt4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final jl2 e;
    public final jl2 f;

    public ye1(Context context, jl2 jl2Var, jl2 jl2Var2) {
        g16 g16Var = new g16();
        k60 k60Var = k60.a;
        g16Var.a(ei0.class, k60Var);
        g16Var.a(b90.class, k60Var);
        r60 r60Var = r60.a;
        g16Var.a(vi6.class, r60Var);
        g16Var.a(gb0.class, r60Var);
        l60 l60Var = l60.a;
        g16Var.a(bl2.class, l60Var);
        g16Var.a(c90.class, l60Var);
        j60 j60Var = j60.a;
        g16Var.a(qk.class, j60Var);
        g16Var.a(z80.class, j60Var);
        q60 q60Var = q60.a;
        g16Var.a(si6.class, q60Var);
        g16Var.a(fb0.class, q60Var);
        m60 m60Var = m60.a;
        g16Var.a(wr2.class, m60Var);
        g16Var.a(d90.class, m60Var);
        p60 p60Var = p60.a;
        g16Var.a(ha4.class, p60Var);
        g16Var.a(ya0.class, p60Var);
        o60 o60Var = o60.a;
        g16Var.a(ga4.class, o60Var);
        g16Var.a(xa0.class, o60Var);
        s60 s60Var = s60.a;
        g16Var.a(aq7.class, s60Var);
        g16Var.a(ib0.class, s60Var);
        n60 n60Var = n60.a;
        g16Var.a(k94.class, n60Var);
        g16Var.a(wa0.class, n60Var);
        g16Var.d = true;
        this.a = new kt4(g16Var, (byte) 8);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(u61.c);
        this.e = jl2Var2;
        this.f = jl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(f10.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.ua0 a(defpackage.ua0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye1.a(ua0):ua0");
    }
}
