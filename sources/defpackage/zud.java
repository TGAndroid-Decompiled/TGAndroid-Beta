package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import j$.util.Objects;
import java.util.concurrent.Callable;
public final class zud implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zud(qj0 qj0Var, ge9 ge9Var, String str) {
        this.a = (byte) 3;
        this.b = ge9Var;
        this.c = str;
        Objects.requireNonNull(qj0Var);
        this.d = qj0Var;
    }

    private final Object a() {
        lyd lydVar;
        int readInt;
        String str;
        qj0 qj0Var = (qj0) this.b;
        jx2 jx2Var = (jx2) this.c;
        ix2 ix2Var = (ix2) this.d;
        if (!qj0Var.n()) {
            bk0 bk0Var = s9e.h;
            qj0Var.x(2, 4, bk0Var);
            jx2Var.d(bk0Var);
            return null;
        }
        String str2 = ix2Var.a;
        try {
            z6e.g("BillingClient", "Consuming purchase with token: ".concat(str2));
            synchronized (qj0Var.a) {
                lydVar = qj0Var.i;
            }
            if (lydVar == null) {
                qj0Var.g(jx2Var, str2, s9e.h, 107, "Service has been reset to null.", null);
                return null;
            }
            boolean z = qj0Var.n;
            Context context = qj0Var.g;
            if (z) {
                String packageName = context.getPackageName();
                boolean z2 = qj0Var.n;
                String str3 = qj0Var.c;
                String str4 = qj0Var.d;
                long longValue = qj0Var.A.longValue();
                Bundle bundle = new Bundle();
                if (z2) {
                    z6e.b(bundle, str3, str4, longValue);
                }
                Bundle Z = ((ayd) lydVar).Z(packageName, str2, bundle);
                readInt = Z.getInt("RESPONSE_CODE");
                str = z6e.f("BillingClient", Z);
            } else {
                String packageName2 = context.getPackageName();
                ayd aydVar = (ayd) lydVar;
                Parcel X = aydVar.X();
                X.writeInt(3);
                X.writeString(packageName2);
                X.writeString(str2);
                Parcel Y = aydVar.Y(X, 5);
                readInt = Y.readInt();
                Y.recycle();
                str = "";
            }
            bk0 a = s9e.a(readInt, str);
            if (readInt == 0) {
                z6e.g("BillingClient", "Successfully consumed purchase.");
                jx2Var.d(a);
                return null;
            }
            qj0Var.g(jx2Var, str2, a, 23, "Error consuming purchase with token. Response code: " + readInt, null);
            return null;
        } catch (DeadObjectException e) {
            qj0Var.g(jx2Var, str2, s9e.h, 29, "Error consuming purchase!", e);
            return null;
        } catch (Exception e2) {
            qj0Var.g(jx2Var, str2, s9e.f, 29, "Error consuming purchase!", e2);
            return null;
        }
    }

    private final java.lang.Object b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zud.b():java.lang.Object");
    }

    private final java.lang.Object c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zud.c():java.lang.Object");
    }

    @Override
    public final Object call() {
        Bundle c;
        lyd lydVar;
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
                qj0 qj0Var = (qj0) this.b;
                String str = (String) this.c;
                String str2 = (String) this.d;
                try {
                    synchronized (qj0Var.a) {
                        lydVar = qj0Var.i;
                    }
                    if (lydVar == null) {
                        return z6e.c(107, s9e.h);
                    }
                    return ((ayd) lydVar).a0(qj0Var.g.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    bk0 bk0Var = s9e.h;
                    String a = a9e.a(e);
                    c = z6e.c(5, bk0Var);
                    if (a != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a);
                    }
                    return c;
                } catch (Exception e2) {
                    bk0 bk0Var2 = s9e.f;
                    String a2 = a9e.a(e2);
                    c = z6e.c(5, bk0Var2);
                    if (a2 != null) {
                        c.putString("ADDITIONAL_LOG_DETAILS", a2);
                    }
                    return c;
                }
        }
    }

    public zud(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
