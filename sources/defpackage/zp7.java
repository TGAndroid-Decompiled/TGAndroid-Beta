package defpackage;

import android.os.Looper;
import java.util.Map;
public class zp7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final i1a b = new i1a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final bx3 j;

    public zp7() {
        Object obj = k;
        this.f = obj;
        this.j = new bx3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        irb.b(go4.x("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(ig6 ig6Var) {
        if (ig6Var.b) {
            if (!ig6Var.e()) {
                ig6Var.a(false);
                return;
            }
            int i = ig6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            ig6Var.c = i2;
            ig6Var.a.A2(this.e);
        }
    }

    public final void c(ig6 ig6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (ig6Var != null) {
                b(ig6Var);
                ig6Var = null;
            } else {
                i1a i1aVar = this.b;
                g1a g1aVar = new g1a(i1aVar);
                i1aVar.c.put(g1aVar, Boolean.FALSE);
                while (g1aVar.hasNext()) {
                    b((ig6) ((Map.Entry) g1aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(v96 v96Var, fz7 fz7Var) {
        Object obj;
        a("observe");
        if (v96Var.m().b != m96.a) {
            hg6 hg6Var = new hg6(this, v96Var, fz7Var);
            i1a i1aVar = this.b;
            f1a h = i1aVar.h(fz7Var);
            if (h != null) {
                obj = h.b;
            } else {
                f1a f1aVar = new f1a(fz7Var, hg6Var);
                i1aVar.d++;
                f1a f1aVar2 = i1aVar.b;
                if (f1aVar2 == null) {
                    i1aVar.a = f1aVar;
                    i1aVar.b = f1aVar;
                } else {
                    f1aVar2.c = f1aVar;
                    f1aVar.d = f1aVar2;
                    i1aVar.b = f1aVar;
                }
                obj = null;
            }
            ig6 ig6Var = (ig6) obj;
            if (ig6Var != null) {
                if (ig6Var.d(v96Var)) {
                    return;
                }
                ei6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            v96Var.m().a(hg6Var);
        }
    }

    public final void g(Object obj) {
        boolean z;
        synchronized (this.a) {
            if (this.f == k) {
                z = true;
            } else {
                z = false;
            }
            this.f = obj;
        }
        if (!z) {
            return;
        }
        ws.a().b(this.j);
    }

    public void h(fz7 fz7Var) {
        a("removeObserver");
        ig6 ig6Var = (ig6) this.b.i(fz7Var);
        if (ig6Var == null) {
            return;
        }
        ig6Var.c();
        ig6Var.a(false);
    }

    public final void i(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public void e() {
    }

    public void f() {
    }
}
