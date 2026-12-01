package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class wk4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public wk4(FirebaseMessaging firebaseMessaging, byte b) {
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
                q5c q5cVar = (q5c) obj;
                if (firebaseMessaging.f.z() && q5cVar.g.a() != null) {
                    synchronized (q5cVar) {
                        z = q5cVar.f;
                    }
                    if (!z) {
                        q5cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                yk2 yk2Var = (yk2) obj;
                if (yk2Var != null) {
                    jze.b(yk2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
