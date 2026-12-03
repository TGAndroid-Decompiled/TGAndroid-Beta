package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class yfd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public yfd(ti0 ti0Var, r39 r39Var, String str) {
        this.a = (byte) 3;
        this.b = r39Var;
        this.c = str;
        Objects.requireNonNull(ti0Var);
        this.d = ti0Var;
    }

    private final Object a() {
        ojd ojdVar;
        int readInt;
        String str;
        ti0 ti0Var = (ti0) this.b;
        kv2 kv2Var = (kv2) this.c;
        jv2 jv2Var = (jv2) this.d;
        if (!ti0Var.n()) {
            fj0 fj0Var = zud.h;
            ti0Var.y(2, 4, fj0Var);
            kv2Var.d(fj0Var);
            return null;
        }
        String str2 = jv2Var.a;
        try {
            gsd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (ti0Var.a) {
                ojdVar = ti0Var.i;
            }
            if (ojdVar == null) {
                ti0Var.g(kv2Var, str2, zud.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = ti0Var.n;
            Context context = ti0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = ti0Var.n;
                String str3 = ti0Var.c;
                String str4 = ti0Var.d;
                long longValue = ti0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    gsd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((djd) ojdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = gsd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                djd djdVar = (djd) ojdVar;
                Parcel X = djdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = djdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            fj0 a = zud.a(readInt, str);
            if (readInt == 0) {
                gsd.g("BillingClient", "Successfully consumed purchase.");
                kv2Var.d(a);
                return null;
            }
            ti0Var.g(kv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            ti0Var.g(kv2Var, str2, zud.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            ti0Var.g(kv2Var, str2, zud.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yfd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yfd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        ojd ojdVar;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((SharedPreferences) this.b).getBoolean((String) this.c, ((Boolean) this.d).booleanValue()));
            case 1:
                return a();
            case 2:
                return b();
            case 3:
                return c();
            case 4:
                return Integer.valueOf(((SharedPreferences) this.b).getInt((String) this.c, ((Integer) this.d).intValue()));
            case 5:
                return Long.valueOf(((SharedPreferences) this.b).getLong((String) this.c, ((Long) this.d).longValue()));
            case 6:
                return ((SharedPreferences) this.b).getString((String) this.c, (String) this.d);
            default:
                ti0 ti0Var = (ti0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (ti0Var.a) {
                        ojdVar = ti0Var.i;
                    }
                    if (ojdVar == null) {
                        return gsd.c(zud.h, 107);
                    }
                    return ((djd) ojdVar).a0(ti0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    fj0 fj0Var = zud.h;
                    String a = hud.a(e);
                    c = gsd.c(fj0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    fj0 fj0Var2 = zud.f;
                    String a2 = hud.a(e2);
                    c = gsd.c(fj0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public yfd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
