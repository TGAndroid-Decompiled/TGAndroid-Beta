package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;
public final class zl7 {
    public static final Object b = new Object();
    public static zl7 c;
    public ws2 a;

    public static zl7 c() {
        boolean z;
        zl7 zl7Var;
        synchronized (b) {
            if (c != null) {
                z = true;
            } else {
                z = false;
            }
            f5f.j("MlKitContext has not been initialized", z);
            zl7Var = c;
            f5f.h(zl7Var);
        }
        return zl7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static zl7 e(Context context, Executor executor) {
        boolean z;
        zl7 zl7Var;
        synchronized (b) {
            if (c == null) {
                z = true;
            } else {
                z = false;
            }
            f5f.j("MlKitContext is already initialized", z);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList x = new w27(context, new ou9(MlKitComponentDiscoveryService.class, (byte) 25), false, (byte) 15).x();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            p32 p32Var = ts2.q;
            arrayList.addAll(x);
            arrayList2.add(es2.c(context, Context.class, new Class[0]));
            arrayList2.add(es2.c(obj, zl7.class, new Class[0]));
            ws2 ws2Var = new ws2(executor, arrayList, arrayList2, p32Var);
            obj.a = ws2Var;
            ws2Var.m(true);
            zl7Var = c;
        }
        return zl7Var;
    }

    public final Object a(Class cls) {
        boolean z;
        if (c == this) {
            z = true;
        } else {
            z = false;
        }
        f5f.j("MlKitContext has been deleted", z);
        f5f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
