package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class vz6 extends wz6 {
    public final Object a = new Object();
    public Executor b;
    public zo3 c;
    public az6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(az6 az6Var, ArrayList arrayList) {
        if (az6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new tz6(this, this.c, az6Var, arrayList, (byte) 1));
                } else {
                    this.d = az6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        g7d.j("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
