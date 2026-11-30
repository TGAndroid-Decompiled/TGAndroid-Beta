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
        r0f.h(context);
        synchronized (y25.class) {
            y25Var = b;
            if (y25Var == null) {
                mef.a(context);
                y25Var = new y25(context);
                b = y25Var;
            }
        }
        return y25Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y25.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static dwe c(PackageInfo packageInfo, dwe... dweVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            k1f k1fVar = new k1f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < dweVarArr.length; i++) {
                if (dweVarArr[i].equals(k1fVar)) {
                    return dweVarArr[i];
                }
            }
        }
        return null;
    }
}
