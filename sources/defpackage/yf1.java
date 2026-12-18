package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class yf1 implements eoc {
    public final ah3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final cn2 e;
    public final cn2 f;

    public yf1(Context context, cn2 cn2Var, cn2 cn2Var2) {
        o86 o86Var = new o86();
        b70 b70Var = b70.a;
        o86Var.a(wi0.class, b70Var);
        o86Var.a(s90.class, b70Var);
        i70 i70Var = i70.a;
        o86Var.a(fq6.class, i70Var);
        o86Var.a(xb0.class, i70Var);
        c70 c70Var = c70.a;
        o86Var.a(um2.class, c70Var);
        o86Var.a(t90.class, c70Var);
        a70 a70Var = a70.a;
        o86Var.a(xk.class, a70Var);
        o86Var.a(q90.class, a70Var);
        h70 h70Var = h70.a;
        o86Var.a(cq6.class, h70Var);
        o86Var.a(wb0.class, h70Var);
        d70 d70Var = d70.a;
        o86Var.a(rt2.class, d70Var);
        o86Var.a(u90.class, d70Var);
        g70 g70Var = g70.a;
        o86Var.a(le4.class, g70Var);
        o86Var.a(pb0.class, g70Var);
        f70 f70Var = f70.a;
        o86Var.a(ke4.class, f70Var);
        o86Var.a(ob0.class, f70Var);
        j70 j70Var = j70.a;
        o86Var.a(ay7.class, j70Var);
        o86Var.a(zb0.class, j70Var);
        e70 e70Var = e70.a;
        o86Var.a(jd4.class, e70Var);
        o86Var.a(nb0.class, e70Var);
        o86Var.d = true;
        this.a = new ah3(o86Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(t71.c);
        this.e = cn2Var2;
        this.f = cn2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(y40.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.lb0 a(defpackage.lb0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf1.a(lb0):lb0");
    }
}
