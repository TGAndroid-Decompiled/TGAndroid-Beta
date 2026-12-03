package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class wz6 extends xz6 {
    public final Object a = new Object();
    public Executor b;
    public ap3 c;
    public bz6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(bz6 bz6Var, ArrayList arrayList) {
        if (bz6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new uz6(this, this.c, bz6Var, arrayList, (byte) 1));
                } else {
                    this.d = bz6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        h7d.j("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
