package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
public final class y7c {
    public static volatile d63 e;
    public final xj2 a;
    public final xj2 b;
    public final ad3 c;
    public final ba0 d;

    public y7c(xj2 xj2Var, xj2 xj2Var2, ad3 ad3Var, ba0 ba0Var, hba hbaVar) {
        this.a = xj2Var;
        this.b = xj2Var2;
        this.c = ad3Var;
        this.d = ba0Var;
        ((Executor) hbaVar.a).execute(new snc(hbaVar, (byte) 28));
    }

    public static y7c a() {
        d63 d63Var = e;
        if (d63Var != null) {
            return (y7c) d63Var.f.mo24get();
        }
        wtb.i("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (y7c.class) {
                if (e == null) {
                    wbd wbdVar = new wbd((byte) 24);
                    context.getClass();
                    wbdVar.b = context;
                    e = wbdVar.W0();
                }
            }
        }
    }

    public final w7c c(r51 r51Var) {
        Set singleton;
        byte[] bytes;
        if (km8.A(r51Var)) {
            singleton = DesugarCollections.unmodifiableSet(r51.d);
        } else {
            singleton = Collections.singleton(new w34("proto"));
        }
        vy6 a = ta0.a();
        r51Var.getClass();
        a.b = "cct";
        String str = r51Var.a;
        String str2 = r51Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = me4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new w7c(singleton, a.t(), this);
    }
}
