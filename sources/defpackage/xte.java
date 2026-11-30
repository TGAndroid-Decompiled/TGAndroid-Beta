package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
public abstract class xte {
    public static k06 a() {
        String a;
        j06 j06Var = (j06) rh7.c().a(j06.class);
        qde qdeVar = j06Var.b;
        qdeVar.getClass();
        g5f g5fVar = j06Var.a;
        k06 k06Var = new k06(qdeVar, g5fVar, (Executor) j06Var.c.a.get());
        ?? obj = new Object();
        obj.c = k06Var.f;
        ewd ewdVar = new ewd((byte) 6);
        ewdVar.c = k06.e();
        obj.d = new vve(ewdVar);
        qx qxVar = new qx((hba) obj, 1);
        Task task = g5fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = x36.c.a(g5fVar.g);
        }
        mqb.c(1, new fd1(g5fVar, qxVar, xoe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 2));
        ((qde) k06Var.d.get()).b.incrementAndGet();
        return k06Var;
    }
}
