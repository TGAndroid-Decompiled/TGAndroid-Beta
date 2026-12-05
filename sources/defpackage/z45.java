package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class z45 {
    public static z45 b;
    public final Context a;

    public z45(Context context) {
        this.a = context.getApplicationContext();
    }

    public static z45 a(Context context) {
        z45 z45Var;
        n4f.h(context);
        synchronized (z45.class) {
            z45Var = b;
            if (z45Var == null) {
                dif.a(context);
                z45Var = new z45(context);
                b = z45Var;
            }
        }
        return z45Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z45.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static uze c(PackageInfo packageInfo, uze... uzeVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            b5f b5fVar = new b5f(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < uzeVarArr.length; i++) {
                if (uzeVarArr[i].equals(b5fVar)) {
                    return uzeVarArr[i];
                }
            }
        }
        return null;
    }
}
