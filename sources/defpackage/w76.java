package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class w76 extends m76 {
    public cb4 a;
    public l76 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final z7b h;

    public w76(u76 u76Var) {
        new AtomicReference(null);
        this.a = new cb4();
        l76 l76Var = l76.b;
        this.b = l76Var;
        this.g = new ArrayList();
        this.c = new WeakReference(u76Var);
        this.h = new z7b(l76Var);
    }

    @Override
    public final void a(t76 t76Var) {
        r76 ge3Var;
        Object obj;
        u76 u76Var;
        k76 k76Var;
        d("addObserver");
        l76 l76Var = this.b;
        l76 l76Var2 = l76.a;
        if (l76Var != l76Var2) {
            l76Var2 = l76.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = x76.a;
        boolean z = t76Var instanceof r76;
        boolean z2 = t76Var instanceof qz3;
        boolean z3 = false;
        if (z && z2) {
            ge3Var = new ge3((qz3) t76Var, (r76) t76Var, (byte) 0);
        } else if (z2) {
            ge3Var = new ge3((qz3) t76Var, null, (byte) 0);
        } else if (z) {
            ge3Var = (r76) t76Var;
        } else {
            Class<?> cls = t76Var.getClass();
            if (x76.b(cls) == 2) {
                Object obj3 = x76.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    dy4[] dy4VarArr = new dy4[size];
                    if (size <= 0) {
                        ge3Var = new yc9(dy4VarArr, (byte) 1);
                    } else {
                        x76.a((Constructor) list.get(0), t76Var);
                        throw null;
                    }
                } else {
                    x76.a((Constructor) list.get(0), t76Var);
                    throw null;
                }
            } else {
                ge3Var = new ge3(t76Var);
            }
        }
        obj2.b = ge3Var;
        obj2.a = l76Var2;
        cb4 cb4Var = this.a;
        nz9 h = cb4Var.h(t76Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = cb4Var.e;
            nz9 nz9Var = new nz9(t76Var, obj2);
            cb4Var.d++;
            nz9 nz9Var2 = cb4Var.b;
            if (nz9Var2 == null) {
                cb4Var.a = nz9Var;
                cb4Var.b = nz9Var;
            } else {
                nz9Var2.c = nz9Var;
                nz9Var.d = nz9Var2;
                cb4Var.b = nz9Var;
            }
            hashMap2.put(t76Var, nz9Var);
            obj = null;
        }
        if (((v76) obj) != null || (u76Var = (u76) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        l76 c = c(t76Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(t76Var)) {
            l76 l76Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(l76Var3);
            i76 i76Var = k76.Companion;
            l76 l76Var4 = obj2.a;
            i76Var.getClass();
            l76Var4.getClass();
            int ordinal = l76Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        k76Var = null;
                    } else {
                        k76Var = k76.ON_RESUME;
                    }
                } else {
                    k76Var = k76.ON_START;
                }
            } else {
                k76Var = k76.ON_CREATE;
            }
            if (k76Var != null) {
                obj2.a(u76Var, k76Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(t76Var);
            } else {
                ka5.o(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(t76 t76Var) {
        t76Var.getClass();
        d("removeObserver");
        this.a.i(t76Var);
    }

    public final l76 c(t76 t76Var) {
        nz9 nz9Var;
        l76 l76Var;
        HashMap hashMap = this.a.e;
        l76 l76Var2 = null;
        if (hashMap.containsKey(t76Var)) {
            nz9Var = ((nz9) hashMap.get(t76Var)).d;
        } else {
            nz9Var = null;
        }
        if (nz9Var != null) {
            l76Var = ((v76) nz9Var.b).a;
        } else {
            l76Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            l76Var2 = (l76) f10.g(1, arrayList);
        }
        l76 l76Var3 = this.b;
        if (l76Var == null || l76Var.compareTo(l76Var3) >= 0) {
            l76Var = l76Var3;
        }
        if (l76Var2 != null && l76Var2.compareTo(l76Var) < 0) {
            return l76Var2;
        }
        return l76Var;
    }

    public final void d(String str) {
        ps.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(xg4.y("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(k76 k76Var) {
        k76Var.getClass();
        d("handleLifecycleEvent");
        f(k76Var.a());
    }

    public final void f(l76 l76Var) {
        l76 l76Var2 = this.b;
        if (l76Var2 != l76Var) {
            l76 l76Var3 = l76.b;
            l76 l76Var4 = l76.a;
            if (l76Var2 == l76Var3 && l76Var == l76Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(l76Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = l76Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == l76Var4) {
                    this.a = new cb4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w76.g():void");
    }
}
