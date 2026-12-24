package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class xd3 implements om5, pm5 {
    public final m96 a;
    public final Context b;
    public final x79 c;
    public final Set d;
    public final Executor e;

    public xd3(Context context, String str, Set set, x79 x79Var, Executor executor) {
        this.a = new m96(new ft2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = x79Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        rm5 rm5Var = (rm5) this.a.get();
        if (rm5Var.g(currentTimeMillis)) {
            rm5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = ui0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new wd3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = ui0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new wd3(this, (byte) 1));
    }
}
