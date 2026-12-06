package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class y43 implements ucd {
    public final Context a;

    public y43(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context;
                return;
            default:
                context.getClass();
                this.a = context;
                return;
        }
    }

    public static m43 b(y43 y43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return y43Var.c();
        }
        if (obj instanceof yy4) {
            for (l43 l43Var : ((yy4) obj).a) {
                if (l43Var instanceof az4) {
                    return y43Var.c();
                }
            }
        }
        Context context = y43Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            b53 b53Var = null;
            if (i >= 34) {
                b53 b53Var2 = new b53(context);
                if (b53Var2.isAvailableOnDevice()) {
                    b53Var = b53Var2;
                }
                if (b53Var == null) {
                    return y43Var.c();
                }
                return b53Var;
            } else if (i > 33) {
                return null;
            } else {
                return y43Var.c();
            }
        }
        return y43Var.c();
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final m43 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List<String> k = nn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        m43 m43Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                m43 m43Var2 = (m43) newInstance;
                if (!m43Var2.isAvailableOnDevice()) {
                    continue;
                } else if (m43Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    m43Var = m43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return m43Var;
    }
}
