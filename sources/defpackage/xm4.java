package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class xm4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public xm4(FirebaseMessaging firebaseMessaging, byte b) {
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
                xac xacVar = (xac) obj;
                if (firebaseMessaging.f.z() && xacVar.g.a() != null) {
                    synchronized (xacVar) {
                        z = xacVar.f;
                    }
                    if (!z) {
                        xacVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                gm2 gm2Var = (gm2) obj;
                if (gm2Var != null) {
                    d5f.b(gm2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
