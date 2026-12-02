package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class xy5 {
    public static final c16[] d;
    public final String a;
    public final ThreadLocal b;
    public final dp8 c;

    static {
        s19 s19Var = new s19(sa1.NO_RECEIVER, xy5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        ce9.a.getClass();
        d = new c16[]{s19Var};
    }

    public xy5(Context context, String str) {
        dp8 dp8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        gw8 gw8Var = new gw8(new mu4(this) {
            public final xy5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                xy5 xy5Var = this.b;
                switch (b) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        String b2 = ce9.a(xy5.class).b();
                        Log.w(b2, "CorruptionException in " + xy5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new tn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = xy5Var.a;
                        LinkedHashSet linkedHashSet = fpa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new dpa(context2, str2, gpa.a, new v93(linkedHashSet, null, (byte) 3), new ulb(3, null)));
                }
            }
        }, (byte) 5);
        mu4 mu4Var = new mu4(this) {
            public final xy5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                xy5 xy5Var = this.b;
                switch (b) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        String b2 = ce9.a(xy5.class).b();
                        Log.w(b2, "CorruptionException in " + xy5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new tn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = xy5Var.a;
                        LinkedHashSet linkedHashSet = fpa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new dpa(context2, str2, gpa.a, new v93(linkedHashSet, null, (byte) 3), new ulb(3, null)));
                }
            }
        };
        pe3 pe3Var = cr3.a;
        pd3 pd3Var = pd3.c;
        dz5 dz5Var = new dz5();
        pd3Var.getClass();
        uy2 a = ile.a(kke.c(pd3Var, dz5Var));
        g66 g66Var = new g66(str, gw8Var, mu4Var, a);
        d[0].getClass();
        dp8 dp8Var2 = (dp8) g66Var.c;
        if (dp8Var2 == null) {
            synchronized (g66Var.b) {
                if (((dp8) g66Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    ep8 ep8Var = new ep8((byte) 0, applicationContext, g66Var);
                    g66Var.c = new dp8(new dp8(new na3(new uf4(mpf.d, sf4.c, new tf4(ep8Var, (byte) 2)), kn2.a(new jj1((List) mu4Var.invoke(applicationContext), null, (byte) 3)), gw8Var, a)));
                }
                dp8Var = (dp8) g66Var.c;
                dp8Var.getClass();
            }
            dp8Var2 = dp8Var;
        }
        this.c = dp8Var2;
    }

    public final void a(mu4 mu4Var) {
        tn7 tn7Var = (tn7) f1e.a(new jj1(this, mu4Var, null, (byte) 6));
    }

    public final Object b(fp8 fp8Var, Long l) {
        fp8Var.getClass();
        return f1e.a(new vy5(this, fp8Var, l, null, (byte) 0));
    }
}
