package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class xx6 extends yx6 {
    public final Object a = new Object();
    public Executor b;
    public ci4 c;
    public cx6 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(cx6 cx6Var, ArrayList arrayList) {
        if (cx6Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new vx6(this, this.c, cx6Var, arrayList, (byte) 1));
                } else {
                    this.d = cx6Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        w3d.j("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
