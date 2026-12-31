package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
public final class y55 {
    public static y55 b;
    public final Context a;

    public y55(Context context) {
        this.a = context.getApplicationContext();
    }

    public static y55 a(Context context) {
        y55 y55Var;
        z6i.h(context);
        synchronized (y55.class) {
            y55Var = b;
            if (y55Var == null) {
                oii.a(context);
                y55Var = new y55(context);
                b = y55Var;
            }
        }
        return y55Var;
    }

    public static final boolean b(android.content.pm.PackageInfo r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y55.b(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static f0i c(PackageInfo packageInfo, f0i... f0iVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            m5i m5iVar = new m5i(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < f0iVarArr.length; i++) {
                if (f0iVarArr[i].equals(m5iVar)) {
                    return f0iVarArr[i];
                }
            }
        }
        return null;
    }
}
