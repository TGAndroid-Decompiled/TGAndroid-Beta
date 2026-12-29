package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class yth {
    public static i66 a() {
        String a;
        h66 h66Var = (h66) do7.c().a(h66.class);
        bch bchVar = h66Var.b;
        bchVar.getClass();
        n3i n3iVar = h66Var.a;
        i66 i66Var = new i66(bchVar, n3iVar, (Executor) h66Var.c.a.get());
        zzf zzfVar = new zzf((byte) 23, false);
        zzfVar.d = i66Var.f;
        zia ziaVar = new zia((byte) 24, false);
        ziaVar.c = i66.i();
        zzfVar.e = new cuh(ziaVar);
        cz czVar = new cz(zzfVar, 1);
        Task task = n3iVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = u96.c.a(n3iVar.g);
        }
        zkg.a(1, new ue1(n3iVar, czVar, enh.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, a, (byte) 3));
        ((AtomicInteger) ((bch) i66Var.d.get()).b).incrementAndGet();
        return i66Var;
    }
}
