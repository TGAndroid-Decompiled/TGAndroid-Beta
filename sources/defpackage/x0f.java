package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class x0f {
    public static x46 a() {
        String a;
        w46 w46Var = (w46) zl7.c().a(w46.class);
        sje sjeVar = w46Var.b;
        sjeVar.getClass();
        hbf hbfVar = w46Var.a;
        x46 x46Var = new x46(sjeVar, hbfVar, (Executor) w46Var.c.a.get());
        ?? obj = new Object();
        obj.c = x46Var.f;
        r0e r0eVar = new r0e((byte) 8);
        r0eVar.c = x46.e();
        obj.d = new u1f(r0eVar);
        ny nyVar = new ny((k7d) obj, 1);
        Task task = hbfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = m86.c.a(hbfVar.g);
        }
        gwb.c(1, new ne1(hbfVar, nyVar, wue.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((sje) x46Var.d.get()).b).incrementAndGet();
        return x46Var;
    }
}
