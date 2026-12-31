package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class y66 extends o66 {
    public qa4 a;
    public n66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final k3b h;

    public y66(w66 w66Var) {
        new AtomicReference(null);
        this.a = new qa4();
        n66 n66Var = n66.b;
        this.b = n66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(w66Var);
        this.h = new k3b(n66Var);
    }

    @Override
    public final void a(v66 v66Var) {
        t66 cd3Var;
        Object obj;
        w66 w66Var;
        m66 m66Var;
        d("addObserver");
        n66 n66Var = this.b;
        n66 n66Var2 = n66.a;
        if (n66Var != n66Var2) {
            n66Var2 = n66.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = z66.a;
        boolean z = v66Var instanceof t66;
        boolean z2 = v66Var instanceof nz3;
        boolean z3 = false;
        if (z && z2) {
            cd3Var = new cd3((nz3) v66Var, (t66) v66Var, (byte) 0);
        } else if (z2) {
            cd3Var = new cd3((nz3) v66Var, null, (byte) 0);
        } else if (z) {
            cd3Var = (t66) v66Var;
        } else {
            Class<?> cls = v66Var.getClass();
            if (z66.b(cls) == 2) {
                Object obj3 = z66.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    ix4[] ix4VarArr = new ix4[size];
                    if (size <= 0) {
                        cd3Var = new oa9(ix4VarArr, (byte) 1);
                    } else {
                        z66.a((Constructor) list.get(0), v66Var);
                        throw null;
                    }
                } else {
                    z66.a((Constructor) list.get(0), v66Var);
                    throw null;
                }
            } else {
                cd3Var = new cd3(v66Var);
            }
        }
        obj2.b = cd3Var;
        obj2.a = n66Var2;
        qa4 qa4Var = this.a;
        jw9 c = qa4Var.c(v66Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = qa4Var.e;
            jw9 jw9Var = new jw9(v66Var, obj2);
            qa4Var.d++;
            jw9 jw9Var2 = qa4Var.b;
            if (jw9Var2 == null) {
                qa4Var.a = jw9Var;
                qa4Var.b = jw9Var;
            } else {
                jw9Var2.c = jw9Var;
                jw9Var.d = jw9Var2;
                qa4Var.b = jw9Var;
            }
            hashMap2.put(v66Var, jw9Var);
            obj = null;
        }
        if (((x66) obj) != null || (w66Var = (w66) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        n66 c2 = c(v66Var);
        this.d++;
        while (obj2.a.compareTo(c2) < 0 && this.a.e.containsKey(v66Var)) {
            n66 n66Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(n66Var3);
            k66 k66Var = m66.Companion;
            n66 n66Var4 = obj2.a;
            k66Var.getClass();
            n66Var4.getClass();
            int ordinal = n66Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        m66Var = null;
                    } else {
                        m66Var = m66.ON_RESUME;
                    }
                } else {
                    m66Var = m66.ON_START;
                }
            } else {
                m66Var = m66.ON_CREATE;
            }
            if (m66Var != null) {
                obj2.a(w66Var, m66Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(v66Var);
            } else {
                c85.p(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(v66 v66Var) {
        v66Var.getClass();
        d("removeObserver");
        this.a.g(v66Var);
    }

    public final n66 c(v66 v66Var) {
        jw9 jw9Var;
        n66 n66Var;
        HashMap hashMap = this.a.e;
        n66 n66Var2 = null;
        if (hashMap.containsKey(v66Var)) {
            jw9Var = ((jw9) hashMap.get(v66Var)).d;
        } else {
            jw9Var = null;
        }
        if (jw9Var != null) {
            n66Var = ((x66) jw9Var.b).a;
        } else {
            n66Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            n66Var2 = (n66) c50.g(1, arrayList);
        }
        n66 n66Var3 = this.b;
        if (n66Var == null || n66Var.compareTo(n66Var3) >= 0) {
            n66Var = n66Var3;
        }
        if (n66Var2 != null && n66Var2.compareTo(n66Var) < 0) {
            return n66Var2;
        }
        return n66Var;
    }

    public final void d(String str) {
        lt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(zo6.o("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(m66 m66Var) {
        m66Var.getClass();
        d("handleLifecycleEvent");
        f(m66Var.a());
    }

    public final void f(n66 n66Var) {
        n66 n66Var2 = this.b;
        if (n66Var2 != n66Var) {
            n66 n66Var3 = n66.b;
            n66 n66Var4 = n66.a;
            if (n66Var2 == n66Var3 && n66Var == n66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(n66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = n66Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == n66Var4) {
                    this.a = new qa4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y66.g():void");
    }
}
