package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class zb0 implements ap7 {
    public final byte a;
    public final Object b;

    public zb0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ac0 ac0Var = (ac0) obj;
                if (ac0Var.g && i == ac0Var.e) {
                    ac0Var.b(objArr);
                    return;
                }
                return;
            case 1:
                ig6 ig6Var = (ig6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                ep7.e().n(this, 309);
                if (intValue == 200) {
                    try {
                        ig6Var.G = (GoogleSignInAccount) pqe.b(intent).getResult(zn.class);
                        ig6Var.h(null);
                        return;
                    } catch (zn e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                kh6 kh6Var = (kh6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                ep7.e().n(this, 309);
                if (intValue2 == 200) {
                    try {
                        kh6Var.E = (GoogleSignInAccount) pqe.b(intent2).getResult(zn.class);
                        kh6Var.h(null);
                        return;
                    } catch (zn e2) {
                        yc4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
