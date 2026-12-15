package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
public abstract class wue {
    public static uy6 a(ca3 ca3Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Map map2;
        List list;
        byte[] b;
        ia3 ia3Var;
        ybb ybbVar = new ybb(ca3Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        m7f.l(parse, "The uri must be set.");
        ia3 ia3Var2 = new ia3(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        ia3 ia3Var3 = ia3Var2;
        while (true) {
            try {
                ga3 ga3Var = new ga3(ybbVar, ia3Var3);
                try {
                    b = v61.b(ga3Var);
                    ia3Var = ia3Var2;
                } catch (xo5 e) {
                    e = e;
                }
                try {
                    bh6 bh6Var = new bh6(-1L, ia3Var, SystemClock.elapsedRealtime());
                    bh6Var.d = ybbVar.c;
                    bh6Var.e = ybbVar.d;
                    bh6Var.g = b.length;
                    ch6 ch6Var = new ch6(bh6Var);
                    rq4 rq4Var = new rq4(b);
                    rq4Var.c = ch6Var;
                    uy6 uy6Var = new uy6(rq4Var);
                    String str2 = pmc.a;
                    try {
                        ga3Var.close();
                    } catch (IOException unused) {
                    }
                    return uy6Var;
                } catch (xo5 e2) {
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
                            String str4 = pmc.a;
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
                        String str5 = pmc.a;
                        try {
                            ga3Var.close();
                        } catch (IOException unused3) {
                        }
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th32 = th;
                    String str52 = pmc.a;
                    ga3Var.close();
                    throw th32;
                }
            } catch (Exception e3) {
                throw new vy6(ia3Var2, ybbVar.c, ybbVar.a.getResponseHeaders(), ybbVar.b, e3);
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
