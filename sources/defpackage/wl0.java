package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class wl0 {
    public final Context a;

    public wl0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                return;
            case 2:
                this.a = context;
                return;
            default:
                this.a = context.getApplicationContext();
                return;
        }
    }

    public static d73 a(wl0 wl0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return wl0Var.c();
        }
        if (obj instanceof t45) {
            for (c73 c73Var : ((t45) obj).a) {
                if (c73Var instanceof v45) {
                    return wl0Var.c();
                }
            }
        }
        Context context = wl0Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            r73 r73Var = null;
            if (i >= 34) {
                r73 r73Var2 = new r73(context);
                if (r73Var2.isAvailableOnDevice()) {
                    r73Var = r73Var2;
                }
                if (r73Var == null) {
                    return wl0Var.c();
                }
                return r73Var;
            } else if (i > 33) {
                return null;
            } else {
                return wl0Var.c();
            }
        }
        return wl0Var.c();
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final d73 c() {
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
        List<String> k = bq2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        d73 d73Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                d73 d73Var2 = (d73) newInstance;
                if (!d73Var2.isAvailableOnDevice()) {
                    continue;
                } else if (d73Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    d73Var = d73Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return d73Var;
    }
}
