package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class wc0 implements zr7 {
    public final byte a;
    public final Object b;

    public wc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xc0 xc0Var = (xc0) obj;
                if (xc0Var.g && i == xc0Var.e) {
                    xc0Var.b(objArr);
                    return;
                }
                return;
            case 1:
                ej6 ej6Var = (ej6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                ds7.e().n(this, 309);
                if (intValue == 200) {
                    try {
                        ej6Var.G = (GoogleSignInAccount) rue.b(intent).getResult(no.class);
                        ej6Var.h(null);
                        return;
                    } catch (no e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                gk6 gk6Var = (gk6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                ds7.e().n(this, 309);
                if (intValue2 == 200) {
                    try {
                        gk6Var.E = (GoogleSignInAccount) rue.b(intent2).getResult(no.class);
                        gk6Var.h(null);
                        return;
                    } catch (no e2) {
                        ue4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
