package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class wf3 implements ju2 {
    public final byte a;
    public final kg9 b;

    public wf3(kg9 kg9Var, byte b) {
        this.a = b;
        this.b = kg9Var;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        kg9 kg9Var = this.b;
        switch (b) {
            case 0:
                return new yf3((Context) pp2Var.b(Context.class), ((aq4) pp2Var.b(aq4.class)).d(), pp2Var.H(uq5.class), pp2Var.e(gi3.class), (Executor) pp2Var.i(kg9Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(kg9Var, pp2Var);
                return lambda$getComponents$0;
        }
    }
}
