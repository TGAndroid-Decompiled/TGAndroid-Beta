package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class yc5 {
    public static yc5 b;
    public final Context a;

    public yc5(Context context) {
        this.a = context.getApplicationContext();
    }

    public static yc5 a(Context context) {
        yc5 yc5Var;
        rjf.h(context);
        synchronized (yc5.class) {
            yc5Var = b;
            if (yc5Var == null) {
                lwf.a(context);
                yc5Var = new yc5(context);
                b = yc5Var;
            }
        }
        return yc5Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc5.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static bef c(PackageInfo packageInfo, bef... befVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            ijf ijfVar = new ijf(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < befVarArr.length; i++) {
                if (befVarArr[i].equals(ijfVar)) {
                    return befVarArr[i];
                }
            }
        }
        return null;
    }
}
