package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class xc0 implements nt7 {
    public final byte a;
    public final Object b;

    public xc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc0 yc0Var = (yc0) obj;
                if (yc0Var.g && i == yc0Var.e) {
                    yc0Var.b(objArr);
                    return;
                }
                return;
            case 1:
                qj6 qj6Var = (qj6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                rt7.e().n(this, 311);
                if (intValue == 200) {
                    try {
                        qj6Var.G = (GoogleSignInAccount) hwe.b(intent).getResult(oo.class);
                        qj6Var.h(null);
                        return;
                    } catch (oo e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                sk6 sk6Var = (sk6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                rt7.e().n(this, 311);
                if (intValue2 == 200) {
                    try {
                        sk6Var.E = (GoogleSignInAccount) hwe.b(intent2).getResult(oo.class);
                        sk6Var.h(null);
                        return;
                    } catch (oo e2) {
                        ef4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
