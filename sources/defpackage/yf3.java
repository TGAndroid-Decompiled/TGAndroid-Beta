package defpackage;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
public final class yf3 implements vq5, wq5 {
    public final ee6 a;
    public final Context b;
    public final vc9 c;
    public final Set d;
    public final Executor e;

    public yf3(Context context, String str, Set set, vc9 vc9Var, Executor executor) {
        this.a = new ee6(new mu2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = vc9Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        yq5 yq5Var = (yq5) this.a.get();
        if (yq5Var.g(currentTimeMillis)) {
            yq5Var.e();
            return 3;
        }
        return 1;
    }

    public final Task b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = gj0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new xf3(this, (byte) 0));
    }

    public final void c() {
        boolean z;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z = gj0.k(this.b);
        } else {
            z = true;
        }
        if (!z) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.e, new xf3(this, (byte) 1));
    }
}
