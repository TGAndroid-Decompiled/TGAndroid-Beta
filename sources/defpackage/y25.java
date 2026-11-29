package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class y25 {
    public static y25 b;
    public final Context a;

    public y25(Context context) {
        this.a = context.getApplicationContext();
    }

    public static y25 a(Context context) {
        y25 y25Var;
        hze.h(context);
        synchronized (y25.class) {
            y25Var = b;
            if (y25Var == null) {
                gdf.a(context);
                y25Var = new y25(context);
                b = y25Var;
            }
        }
        return y25Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y25.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static wue c(PackageInfo packageInfo, wue... wueVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            d0f d0fVar = new d0f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < wueVarArr.length; i++) {
                if (wueVarArr[i].equals(d0fVar)) {
                    return wueVarArr[i];
                }
            }
        }
        return null;
    }
}
