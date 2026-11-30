package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class zb0 implements hq7 {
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
                nh6 nh6Var = (nh6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                lq7.e().n(this, 309);
                if (intValue == 200) {
                    try {
                        nh6Var.G = (GoogleSignInAccount) nse.b(intent).getResult(ao.class);
                        nh6Var.h(null);
                        return;
                    } catch (ao e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                pi6 pi6Var = (pi6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                lq7.e().n(this, 309);
                if (intValue2 == 200) {
                    try {
                        pi6Var.E = (GoogleSignInAccount) nse.b(intent2).getResult(ao.class);
                        pi6Var.h(null);
                        return;
                    } catch (ao e2) {
                        ed4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
