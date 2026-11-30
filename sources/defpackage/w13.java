package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
public final class w13 implements ws4 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public w13(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.a;
        edc edcVar = edc.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                b23 b23Var = (b23) obj5;
                Context context = b23Var.e;
                Executor executor = (Executor) obj4;
                s23 s23Var = (s23) obj3;
                h13 h13Var = (h13) obj;
                PendingIntent pendingIntent = h13Var.a;
                m13 m13Var = h13Var.b;
                if (pendingIntent == null) {
                    if (m13Var == null) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal)) {
                            executor.execute(new u13(s23Var, (byte) 1));
                        }
                        return edcVar;
                    }
                } else {
                    Intent intent = new Intent(context, HiddenActivity.class);
                    b33.a(b23Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal)) {
                            Executor executor2 = b23Var.g;
                            if (executor2 != null) {
                                executor2.execute(new v13(b23Var, (byte) 0));
                            } else {
                                xt5.e("executor");
                                throw null;
                            }
                        }
                    }
                }
                if (m13Var != null) {
                    n13 a = lje.a(m13Var.a, m13Var.b);
                    if (a instanceof e23) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal)) {
                            executor.execute(new mv2(s23Var, (e23) a, (byte) 11));
                        }
                        return edcVar;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!o33.a(cancellationSignal)) {
                        executor.execute(new u13(s23Var, (byte) 0));
                    }
                }
                return edcVar;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                ow4 ow4Var = (ow4) obj5;
                Context context2 = ow4Var.e;
                Executor executor3 = (Executor) obj4;
                s23 s23Var2 = (s23) obj3;
                u98 u98Var = (u98) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!o33.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, HiddenActivity.class);
                    b33.a(ow4Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", u98Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal2)) {
                            executor3.execute(new u13(s23Var2, (byte) 9));
                        }
                    }
                }
                return edcVar;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                kn8 kn8Var = (kn8) obj3;
                dm7 dm7Var = (dm7) obj;
                ((wh5) obj6).getClass();
                kn8 kn8Var2 = wh5.c;
                kn8 kn8Var3 = wh5.d;
                String str3 = "";
                if (((String) xue.a(dm7Var, kn8Var3, "")).equals(str)) {
                    kn8 d = wh5.d(dm7Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        wh5.f(dm7Var, str);
                        HashSet hashSet = new HashSet((Collection) xue.a(dm7Var, kn8Var, new HashSet()));
                        hashSet.add(str);
                        dm7Var.d(kn8Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) xue.a(dm7Var, kn8Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) xue.a(dm7Var, kn8Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : dm7Var.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((kn8) entry.getKey()).a;
                                    str4 = str5;
                                    hashSet2 = set;
                                }
                            }
                        }
                    }
                    obj2 = null;
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str4);
                    str3.getClass();
                    dm7Var.d(new kn8(str3), hashSet3);
                    longValue = longValue2 - 1;
                    dm7Var.d(kn8Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) xue.a(dm7Var, kn8Var, new HashSet()));
                hashSet4.add(str);
                dm7Var.d(kn8Var, hashSet4);
                dm7Var.d(kn8Var2, Long.valueOf(longValue + 1));
                dm7Var.d(kn8Var3, str);
                return obj2;
        }
    }
}
