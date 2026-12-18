package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public abstract class y77 extends z77 {
    public final Object a = new Object();
    public Executor b;
    public ah3 c;
    public d77 d;
    public ArrayList e;

    public String j() {
        return null;
    }

    public String k() {
        return null;
    }

    public final void l(d77 d77Var, ArrayList arrayList) {
        if (d77Var != null) {
            synchronized (this.a) {
                Executor executor = this.b;
                if (executor != null) {
                    executor.execute(new w77(this, this.c, d77Var, arrayList, (byte) 1));
                } else {
                    this.d = d77Var;
                    this.e = new ArrayList(arrayList);
                }
            }
            return;
        }
        ild.c("groupRoute must not be null");
    }

    public abstract void m(String str);

    public abstract void n(String str);

    public abstract void o(List list);
}
