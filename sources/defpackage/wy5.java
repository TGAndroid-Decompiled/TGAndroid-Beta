package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;
public final class wy5 {
    public static final b16[] d;
    public final String a;
    public final ThreadLocal b;
    public final cp8 c;

    static {
        r19 r19Var = new r19(sa1.NO_RECEIVER, wy5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        be9.a.getClass();
        d = new b16[]{r19Var};
    }

    public wy5(Context context, String str) {
        cp8 cp8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        fw8 fw8Var = new fw8(new lu4(this) {
            public final wy5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                wy5 wy5Var = this.b;
                switch (b) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        String b2 = be9.a(wy5.class).b();
                        Log.w(b2, "CorruptionException in " + wy5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new sn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = wy5Var.a;
                        LinkedHashSet linkedHashSet = epa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new cpa(context2, str2, fpa.a, new v93(linkedHashSet, null, (byte) 3), new tlb(3, null)));
                }
            }
        }, (byte) 5);
        lu4 lu4Var = new lu4(this) {
            public final wy5 b;

            {
                this.b = this;
            }

            @Override
            public final Object invoke(Object obj) {
                byte b = r2;
                wy5 wy5Var = this.b;
                switch (b) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        String b2 = be9.a(wy5.class).b();
                        Log.w(b2, "CorruptionException in " + wy5Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new sn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = wy5Var.a;
                        LinkedHashSet linkedHashSet = epa.a;
                        linkedHashSet.getClass();
                        return kn2.a(new cpa(context2, str2, fpa.a, new v93(linkedHashSet, null, (byte) 3), new tlb(3, null)));
                }
            }
        };
        pe3 pe3Var = cr3.a;
        pd3 pd3Var = pd3.c;
        cz5 cz5Var = new cz5();
        pd3Var.getClass();
        uy2 a = hle.a(jke.c(pd3Var, cz5Var));
        f66 f66Var = new f66(str, fw8Var, lu4Var, a);
        d[0].getClass();
        cp8 cp8Var2 = (cp8) f66Var.c;
        if (cp8Var2 == null) {
            synchronized (f66Var.b) {
                if (((cp8) f66Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    dp8 dp8Var = new dp8((byte) 0, applicationContext, f66Var);
                    f66Var.c = new cp8(new cp8(new na3(new tf4(lpf.d, rf4.c, new sf4(dp8Var, (byte) 2)), kn2.a(new jj1((List) lu4Var.invoke(applicationContext), null, (byte) 3)), fw8Var, a)));
                }
                cp8Var = (cp8) f66Var.c;
                cp8Var.getClass();
            }
            cp8Var2 = cp8Var;
        }
        this.c = cp8Var2;
    }

    public final void a(lu4 lu4Var) {
        sn7 sn7Var = (sn7) e1e.a(new jj1(this, lu4Var, null, (byte) 6));
    }

    public final Object b(ep8 ep8Var, Long l) {
        ep8Var.getClass();
        return e1e.a(new uy5(this, ep8Var, l, null, (byte) 0));
    }
}
