package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class z6f {
    public static m57 a(kc3 kc3Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        qc3 qc3Var;
        rkb rkbVar = new rkb(kc3Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        tjf.l(parse, "The uri must be set.");
        qc3 qc3Var2 = new qc3(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        qc3 qc3Var3 = qc3Var2;
        while (true) {
            try {
                oc3 oc3Var = new oc3(rkbVar, qc3Var3);
                try {
                    b = k81.b(oc3Var);
                    qc3Var = qc3Var2;
                } catch (uu5 e) {
                    e = e;
                }
                try {
                    nn6 nn6Var = new nn6(-1L, qc3Var, SystemClock.elapsedRealtime());
                    nn6Var.d = rkbVar.c;
                    nn6Var.e = rkbVar.d;
                    nn6Var.g = b.length;
                    on6 on6Var = new on6(nn6Var);
                    at4 at4Var = new at4(b, (byte) 10);
                    at4Var.c = on6Var;
                    m57 m57Var = new m57(at4Var);
                    swc.h(oc3Var);
                    return m57Var;
                } catch (uu5 e2) {
                    e = e2;
                    qc3Var2 = qc3Var;
                    try {
                        int i2 = e.c;
                        String str2 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(0);
                        }
                        if (str2 != null) {
                            i++;
                            pc3 a = qc3Var3.a();
                            a.a = Uri.parse(str2);
                            qc3Var3 = a.a();
                            swc.h(oc3Var);
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        swc.h(oc3Var);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    swc.h(oc3Var);
                    throw th32;
                }
                swc.h(oc3Var);
            } catch (Exception e3) {
                throw new n57(qc3Var2, rkbVar.c, rkbVar.a.getResponseHeaders(), rkbVar.b, e3);
            }
        }
    }

    public static boolean b(Throwable th) {
        if (Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(")) {
            return true;
        }
        return false;
    }

    public static boolean c(Throwable th) {
        if (Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(")) {
            return true;
        }
        return false;
    }
}
