package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class zfd implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zfd(si0 si0Var, r39 r39Var, String str) {
        this.a = (byte) 3;
        this.b = r39Var;
        this.c = str;
        Objects.requireNonNull(si0Var);
        this.d = si0Var;
    }

    private final Object a() {
        pjd pjdVar;
        int readInt;
        String str;
        si0 si0Var = (si0) this.b;
        jv2 jv2Var = (jv2) this.c;
        iv2 iv2Var = (iv2) this.d;
        if (!si0Var.n()) {
            ej0 ej0Var = avd.h;
            si0Var.y(2, 4, ej0Var);
            jv2Var.d(ej0Var);
            return null;
        }
        String str2 = iv2Var.a;
        try {
            hsd.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (si0Var.a) {
                pjdVar = si0Var.i;
            }
            if (pjdVar == null) {
                si0Var.g(jv2Var, str2, avd.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = si0Var.n;
            Context context = si0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = si0Var.n;
                String str3 = si0Var.c;
                String str4 = si0Var.d;
                long longValue = si0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    hsd.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((ejd) pjdVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = hsd.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                ejd ejdVar = (ejd) pjdVar;
                Parcel X = ejdVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = ejdVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            ej0 a = avd.a(readInt, str);
            if (readInt == 0) {
                hsd.g("BillingClient", "Successfully consumed purchase.");
                jv2Var.d(a);
                return null;
            }
            si0Var.g(jv2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            si0Var.g(jv2Var, str2, avd.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            si0Var.g(jv2Var, str2, avd.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zfd.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zfd.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        pjd pjdVar;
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
                si0 si0Var = (si0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (si0Var.a) {
                        pjdVar = si0Var.i;
                    }
                    if (pjdVar == null) {
                        return hsd.c(avd.h, 107);
                    }
                    return ((ejd) pjdVar).a0(si0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    ej0 ej0Var = avd.h;
                    String a = iud.a(e);
                    c = hsd.c(ej0Var, 5);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    ej0 ej0Var2 = avd.f;
                    String a2 = iud.a(e2);
                    c = hsd.c(ej0Var2, 5);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public zfd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
