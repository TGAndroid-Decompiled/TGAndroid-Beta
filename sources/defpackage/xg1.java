package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class xg1 implements kqc {
    public final ei3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final fo2 e;
    public final fo2 f;

    public xg1(Context context, fo2 fo2Var, fo2 fo2Var2) {
        w96 w96Var = new w96();
        b80 b80Var = b80.a;
        w96Var.c(wj0.class, b80Var);
        w96Var.c(sa0.class, b80Var);
        i80 i80Var = i80.a;
        w96Var.c(or6.class, i80Var);
        w96Var.c(xc0.class, i80Var);
        c80 c80Var = c80.a;
        w96Var.c(xn2.class, c80Var);
        w96Var.c(ta0.class, c80Var);
        a80 a80Var = a80.a;
        w96Var.c(xl.class, a80Var);
        w96Var.c(qa0.class, a80Var);
        h80 h80Var = h80.a;
        w96Var.c(lr6.class, h80Var);
        w96Var.c(wc0.class, h80Var);
        d80 d80Var = d80.a;
        w96Var.c(uu2.class, d80Var);
        w96Var.c(ua0.class, d80Var);
        g80 g80Var = g80.a;
        w96Var.c(pf4.class, g80Var);
        w96Var.c(pc0.class, g80Var);
        f80 f80Var = f80.a;
        w96Var.c(of4.class, f80Var);
        w96Var.c(oc0.class, f80Var);
        j80 j80Var = j80.a;
        w96Var.c(lz7.class, j80Var);
        w96Var.c(zc0.class, j80Var);
        e80 e80Var = e80.a;
        w96Var.c(oe4.class, e80Var);
        w96Var.c(nc0.class, e80Var);
        w96Var.d = true;
        this.a = new ei3(w96Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(t81.c);
        this.e = fo2Var2;
        this.f = fo2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(y50.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.lc0 a(defpackage.lc0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg1.a(lc0):lc0");
    }
}
