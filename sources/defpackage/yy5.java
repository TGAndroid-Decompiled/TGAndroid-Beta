package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class yy5 {
    public static final d16[] d;
    public final String a;
    public final ThreadLocal b;
    public final dp8 c;

    static {
        s19 s19Var = new s19(ta1.NO_RECEIVER, yy5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        ce9.a.getClass();
        d = new d16[]{s19Var};
    }

    public yy5(Context context, String str) {
        dp8 dp8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        gw8 gw8Var = new gw8(new nu4(this) {
            public final yy5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                yy5 yy5Var = this.b;
                switch (b) {
                    case 0:
                        xz2 xz2Var = (xz2) obj;
                        xz2Var.getClass();
                        String b2 = ce9.a(yy5.class).b();
                        Log.w(b2, "CorruptionException in " + yy5Var.a + " DataStore running in process " + Process.myPid(), xz2Var);
                        return new tn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = yy5Var.a;
                        LinkedHashSet linkedHashSet = fpa.a;
                        linkedHashSet.getClass();
                        return ln2.a(new dpa(context2, str2, gpa.a, new w93(linkedHashSet, null, (byte) 3), new ulb(3, null)));
                }
            }
        }, (byte) 5);
        nu4 nu4Var = new nu4(this) {
            public final yy5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                yy5 yy5Var = this.b;
                switch (b) {
                    case 0:
                        xz2 xz2Var = (xz2) obj;
                        xz2Var.getClass();
                        String b2 = ce9.a(yy5.class).b();
                        Log.w(b2, "CorruptionException in " + yy5Var.a + " DataStore running in process " + Process.myPid(), xz2Var);
                        return new tn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = yy5Var.a;
                        LinkedHashSet linkedHashSet = fpa.a;
                        linkedHashSet.getClass();
                        return ln2.a(new dpa(context2, str2, gpa.a, new w93(linkedHashSet, null, (byte) 3), new ulb(3, null)));
                }
            }
        };
        qe3 qe3Var = dr3.a;
        qd3 qd3Var = qd3.c;
        ez5 ez5Var = new ez5();
        qd3Var.getClass();
        vy2 a = hle.a(jke.c(qd3Var, ez5Var));
        h66 h66Var = new h66(str, gw8Var, nu4Var, a);
        d[0].getClass();
        dp8 dp8Var2 = (dp8) h66Var.c;
        if (dp8Var2 == null) {
            synchronized (h66Var.b) {
                if (((dp8) h66Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    ep8 ep8Var = new ep8((byte) 0, applicationContext, h66Var);
                    h66Var.c = new dp8(new dp8(new oa3(new vf4(lpf.d, tf4.c, new uf4(ep8Var, (byte) 2)), ln2.a(new kj1((List) nu4Var.invoke(applicationContext), null, (byte) 3)), gw8Var, a)));
                }
                dp8Var = (dp8) h66Var.c;
                dp8Var.getClass();
            }
            dp8Var2 = dp8Var;
        }
        this.c = dp8Var2;
    }

    public final void a(nu4 nu4Var) {
        tn7 tn7Var = (tn7) e1e.a(new kj1(this, nu4Var, null, (byte) 6));
    }

    public final Object b(fp8 fp8Var, Long l) {
        fp8Var.getClass();
        return e1e.a(new wy5(this, fp8Var, l, null, (byte) 0));
    }
}
