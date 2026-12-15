package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class z65 {
    public static z65 b;
    public final Context a;

    public z65(Context context) {
        this.a = context.getApplicationContext();
    }

    public static z65 a(Context context) {
        z65 z65Var;
        z6f.h(context);
        synchronized (z65.class) {
            z65Var = b;
            if (z65Var == null) {
                mkf.a(context);
                z65Var = new z65(context);
                b = z65Var;
            }
        }
        return z65Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z65.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static c2f c(PackageInfo packageInfo, c2f... c2fVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            j7f j7fVar = new j7f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < c2fVarArr.length; i++) {
                if (c2fVarArr[i].equals(j7fVar)) {
                    return c2fVarArr[i];
                }
            }
        }
        return null;
    }
}
