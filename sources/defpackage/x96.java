package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class x96 extends n96 {
    public tb4 a;
    public m96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final dab h;

    public x96(v96 v96Var) {
        new AtomicReference(null);
        this.a = new tb4();
        m96 m96Var = m96.b;
        this.b = m96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(v96Var);
        this.h = new dab(m96Var);
    }

    @Override
    public final void a(u96 u96Var) {
        s96 xe3Var;
        Object obj;
        v96 v96Var;
        l96 l96Var;
        d("addObserver");
        m96 m96Var = this.b;
        m96 m96Var2 = m96.a;
        if (m96Var != m96Var2) {
            m96Var2 = m96.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = y96.a;
        boolean z = u96Var instanceof s96;
        boolean z2 = u96Var instanceof g04;
        boolean z3 = false;
        if (z && z2) {
            xe3Var = new xe3((g04) u96Var, (s96) u96Var, (byte) 0);
        } else if (z2) {
            xe3Var = new xe3((g04) u96Var, null, (byte) 0);
        } else if (z) {
            xe3Var = (s96) u96Var;
        } else {
            Class<?> cls = u96Var.getClass();
            if (y96.b(cls) == 2) {
                Object obj3 = y96.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    ty4[] ty4VarArr = new ty4[size];
                    if (size <= 0) {
                        xe3Var = new we9(ty4VarArr, (byte) 1);
                    } else {
                        y96.a((Constructor) list.get(0), u96Var);
                        throw null;
                    }
                } else {
                    y96.a((Constructor) list.get(0), u96Var);
                    throw null;
                }
            } else {
                xe3Var = new xe3(u96Var);
            }
        }
        obj2.b = xe3Var;
        obj2.a = m96Var2;
        tb4 tb4Var = this.a;
        f1a h = tb4Var.h(u96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = tb4Var.e;
            f1a f1aVar = new f1a(u96Var, obj2);
            tb4Var.d++;
            f1a f1aVar2 = tb4Var.b;
            if (f1aVar2 == null) {
                tb4Var.a = f1aVar;
                tb4Var.b = f1aVar;
            } else {
                f1aVar2.c = f1aVar;
                f1aVar.d = f1aVar2;
                tb4Var.b = f1aVar;
            }
            hashMap2.put(u96Var, f1aVar);
            obj = null;
        }
        if (((w96) obj) != null || (v96Var = (v96) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        m96 c = c(u96Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(u96Var)) {
            m96 m96Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(m96Var3);
            j96 j96Var = l96.Companion;
            m96 m96Var4 = obj2.a;
            j96Var.getClass();
            m96Var4.getClass();
            int ordinal = m96Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        l96Var = null;
                    } else {
                        l96Var = l96.ON_RESUME;
                    }
                } else {
                    l96Var = l96.ON_START;
                }
            } else {
                l96Var = l96.ON_CREATE;
            }
            if (l96Var != null) {
                obj2.a(v96Var, l96Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(u96Var);
            } else {
                e95.q(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(u96 u96Var) {
        u96Var.getClass();
        d("removeObserver");
        this.a.i(u96Var);
    }

    public final m96 c(u96 u96Var) {
        f1a f1aVar;
        m96 m96Var;
        HashMap hashMap = this.a.e;
        m96 m96Var2 = null;
        if (hashMap.containsKey(u96Var)) {
            f1aVar = ((f1a) hashMap.get(u96Var)).d;
        } else {
            f1aVar = null;
        }
        if (f1aVar != null) {
            m96Var = ((w96) f1aVar.b).a;
        } else {
            m96Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            m96Var2 = (m96) o40.h(1, arrayList);
        }
        m96 m96Var3 = this.b;
        if (m96Var == null || m96Var.compareTo(m96Var3) >= 0) {
            m96Var = m96Var3;
        }
        if (m96Var2 != null && m96Var2.compareTo(m96Var) < 0) {
            return m96Var2;
        }
        return m96Var;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(go4.x("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(l96 l96Var) {
        l96Var.getClass();
        d("handleLifecycleEvent");
        f(l96Var.a());
    }

    public final void f(m96 m96Var) {
        m96 m96Var2 = this.b;
        if (m96Var2 != m96Var) {
            m96 m96Var3 = m96.b;
            m96 m96Var4 = m96.a;
            if (m96Var2 == m96Var3 && m96Var == m96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(m96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = m96Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == m96Var4) {
                    this.a = new tb4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x96.g():void");
    }
}
