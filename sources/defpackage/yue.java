package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class yue {
    public static wy6 a(ca3 ca3Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        ia3 ia3Var;
        acb acbVar = new acb(ca3Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        o7f.l(parse, "The uri must be set.");
        ia3 ia3Var2 = new ia3(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        ia3 ia3Var3 = ia3Var2;
        while (true) {
            try {
                ga3 ga3Var = new ga3(acbVar, ia3Var3);
                try {
                    b = v61.b(ga3Var);
                    ia3Var = ia3Var2;
                } catch (zo5 e) {
                    e = e;
                }
                try {
                    dh6 dh6Var = new dh6(-1L, ia3Var, SystemClock.elapsedRealtime());
                    dh6Var.d = acbVar.c;
                    dh6Var.e = acbVar.d;
                    dh6Var.g = b.length;
                    eh6 eh6Var = new eh6(dh6Var);
                    rq4 rq4Var = new rq4(b);
                    rq4Var.c = eh6Var;
                    wy6 wy6Var = new wy6(rq4Var);
                    String str2 = smc.a;
                    try {
                        ga3Var.close();
                    } catch (IOException unused) {
                    }
                    return wy6Var;
                } catch (zo5 e2) {
                    e = e2;
                    ia3Var2 = ia3Var;
                    try {
                        int i2 = e.c;
                        String str3 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str3 = (String) list.get(0);
                        }
                        if (str3 != null) {
                            i++;
                            ha3 a = ia3Var3.a();
                            a.a = Uri.parse(str3);
                            ia3Var3 = a.a();
                            String str4 = smc.a;
                            try {
                                ga3Var.close();
                            } catch (IOException unused2) {
                            }
                        } else {
                            throw e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        String str5 = smc.a;
                        try {
                            ga3Var.close();
                        } catch (IOException unused3) {
                        }
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    String str52 = smc.a;
                    ga3Var.close();
                    throw th32;
                }
            } catch (Exception e3) {
                throw new xy6(ia3Var2, acbVar.c, acbVar.a.getResponseHeaders(), acbVar.b, e3);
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
