package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
public final class z96 extends p96 {
    public vb4 a;
    public o96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final gab h;

    public z96(x96 x96Var) {
        new AtomicReference(null);
        this.a = new vb4();
        o96 o96Var = o96.b;
        this.b = o96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(x96Var);
        this.h = new gab(o96Var);
    }

    @Override
    public final void a(w96 w96Var) {
        u96 xe3Var;
        Object obj;
        x96 x96Var;
        n96 n96Var;
        d("addObserver");
        o96 o96Var = this.b;
        o96 o96Var2 = o96.a;
        if (o96Var != o96Var2) {
            o96Var2 = o96.b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = aa6.a;
        boolean z = w96Var instanceof u96;
        boolean z2 = w96Var instanceof i04;
        boolean z3 = false;
        if (z && z2) {
            xe3Var = new xe3((i04) w96Var, (u96) w96Var, (byte) 0);
        } else if (z2) {
            xe3Var = new xe3((i04) w96Var, null, (byte) 0);
        } else if (z) {
            xe3Var = (u96) w96Var;
        } else {
            Class<?> cls = w96Var.getClass();
            if (aa6.b(cls) == 2) {
                Object obj3 = aa6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    vy4[] vy4VarArr = new vy4[size];
                    if (size <= 0) {
                        xe3Var = new ze9(vy4VarArr, (byte) 1);
                    } else {
                        aa6.a((Constructor) list.get(0), w96Var);
                        throw null;
                    }
                } else {
                    aa6.a((Constructor) list.get(0), w96Var);
                    throw null;
                }
            } else {
                xe3Var = new xe3(w96Var);
            }
        }
        obj2.b = xe3Var;
        obj2.a = o96Var2;
        vb4 vb4Var = this.a;
        i1a h = vb4Var.h(w96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = vb4Var.e;
            i1a i1aVar = new i1a(w96Var, obj2);
            vb4Var.d++;
            i1a i1aVar2 = vb4Var.b;
            if (i1aVar2 == null) {
                vb4Var.a = i1aVar;
                vb4Var.b = i1aVar;
            } else {
                i1aVar2.c = i1aVar;
                i1aVar.d = i1aVar2;
                vb4Var.b = i1aVar;
            }
            hashMap2.put(w96Var, i1aVar);
            obj = null;
        }
        if (((y96) obj) != null || (x96Var = (x96) this.c.get()) == null) {
            return;
        }
        if (this.d != 0 || this.e) {
            z3 = true;
        }
        o96 c = c(w96Var);
        this.d++;
        while (obj2.a.compareTo(c) < 0 && this.a.e.containsKey(w96Var)) {
            o96 o96Var3 = obj2.a;
            ArrayList arrayList = this.g;
            arrayList.add(o96Var3);
            l96 l96Var = n96.Companion;
            o96 o96Var4 = obj2.a;
            l96Var.getClass();
            o96Var4.getClass();
            int ordinal = o96Var4.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        n96Var = null;
                    } else {
                        n96Var = n96.ON_RESUME;
                    }
                } else {
                    n96Var = n96.ON_START;
                }
            } else {
                n96Var = n96.ON_CREATE;
            }
            if (n96Var != null) {
                obj2.a(x96Var, n96Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(w96Var);
            } else {
                g95.q(obj2.a, "no event up from ");
                return;
            }
        }
        if (!z3) {
            g();
        }
        this.d--;
    }

    @Override
    public final void b(w96 w96Var) {
        w96Var.getClass();
        d("removeObserver");
        this.a.i(w96Var);
    }

    public final o96 c(w96 w96Var) {
        i1a i1aVar;
        o96 o96Var;
        HashMap hashMap = this.a.e;
        o96 o96Var2 = null;
        if (hashMap.containsKey(w96Var)) {
            i1aVar = ((i1a) hashMap.get(w96Var)).d;
        } else {
            i1aVar = null;
        }
        if (i1aVar != null) {
            o96Var = ((y96) i1aVar.b).a;
        } else {
            o96Var = null;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            o96Var2 = (o96) o40.h(1, arrayList);
        }
        o96 o96Var3 = this.b;
        if (o96Var == null || o96Var.compareTo(o96Var3) >= 0) {
            o96Var = o96Var3;
        }
        if (o96Var2 != null && o96Var2.compareTo(o96Var) < 0) {
            return o96Var2;
        }
        return o96Var;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(io4.x("Method ", str, " must be called on the main thread").toString());
    }

    public final void e(n96 n96Var) {
        n96Var.getClass();
        d("handleLifecycleEvent");
        f(n96Var.a());
    }

    public final void f(o96 o96Var) {
        o96 o96Var2 = this.b;
        if (o96Var2 != o96Var) {
            o96 o96Var3 = o96.b;
            o96 o96Var4 = o96.a;
            if (o96Var2 == o96Var3 && o96Var == o96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(o96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = o96Var;
            if (!this.e && this.d == 0) {
                this.e = true;
                g();
                this.e = false;
                if (this.b == o96Var4) {
                    this.a = new vb4();
                    return;
                }
                return;
            }
            this.f = true;
        }
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z96.g():void");
    }
}
