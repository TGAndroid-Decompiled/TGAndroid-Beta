package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class w35 {
    public static w35 b;
    public final Context a;

    public w35(Context context) {
        this.a = context.getApplicationContext();
    }

    public static w35 a(Context context) {
        w35 w35Var;
        w1f.h(context);
        synchronized (w35.class) {
            w35Var = b;
            if (w35Var == null) {
                off.a(context);
                w35Var = new w35(context);
                b = w35Var;
            }
        }
        return w35Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w35.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static fxe c(PackageInfo packageInfo, fxe... fxeVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            m2f m2fVar = new m2f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < fxeVarArr.length; i++) {
                if (fxeVarArr[i].equals(m2fVar)) {
                    return fxeVarArr[i];
                }
            }
        }
        return null;
    }
}
