package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class wm4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public wm4(FirebaseMessaging firebaseMessaging, byte b) {
        this.a = b;
        this.b = firebaseMessaging;
    }

    @Override
    public final void onSuccess(Object obj) {
        boolean z;
        byte b = this.a;
        FirebaseMessaging firebaseMessaging = this.b;
        switch (b) {
            case 0:
                vac vacVar = (vac) obj;
                if (firebaseMessaging.f.z() && vacVar.g.a() != null) {
                    synchronized (vacVar) {
                        z = vacVar.f;
                    }
                    if (!z) {
                        vacVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                gm2 gm2Var = (gm2) obj;
                if (gm2Var != null) {
                    b5f.b(gm2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
