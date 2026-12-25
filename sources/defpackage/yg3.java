package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;
public final class yg3 implements kv2 {
    public final byte a;
    public final eh9 b;

    public yg3(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override
    public final Object w(pq2 pq2Var) {
        FirebaseMessaging lambda$getComponents$0;
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                return new ah3((Context) pq2Var.a(Context.class), ((fr4) pq2Var.a(fr4.class)).d(), pq2Var.H(xr5.class), pq2Var.c(jj3.class), (Executor) pq2Var.g(eh9Var));
            default:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(eh9Var, pq2Var);
                return lambda$getComponents$0;
        }
    }
}
