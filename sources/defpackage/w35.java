package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class w35 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final z35 c;

    public w35(z35 z35Var) {
        this.c = z35Var;
    }

    public static void a(t07 t07Var, int i, Object obj, int i2) {
        x07 x07Var;
        x07 x07Var2;
        boolean z;
        z07 z07Var = t07Var.a;
        s07 s07Var = t07Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    s07Var.l((b17) obj);
                    return;
                }
                return;
            }
            w07 w07Var = (w07) obj;
            switch (i) {
                case 513:
                    s07Var.a();
                    return;
                case 514:
                    s07Var.c();
                    return;
                case 515:
                    s07Var.b();
                    return;
                default:
                    return;
            }
        }
        if (i != 264 && i != 262) {
            x07Var = (x07) obj;
        } else {
            x07Var = (x07) ((f48) obj).b;
        }
        if (i != 264 && i != 262) {
            x07Var2 = null;
        } else {
            x07Var2 = (x07) ((f48) obj).a;
        }
        if (x07Var != null) {
            boolean z2 = true;
            if ((t07Var.d & 2) == 0 && !x07Var.h(t07Var.c)) {
                b17 b17Var = z07.c().u;
                if (b17Var == null) {
                    z = false;
                } else {
                    z = b17Var.d;
                }
                z2 = (z && x07Var.d() && i == 262 && i2 == 3 && x07Var2 != null) ? true ^ x07Var2.d() : false;
            }
            if (z2) {
                switch (i) {
                    case 257:
                        s07Var.d(x07Var);
                        return;
                    case 258:
                        s07Var.f(x07Var);
                        return;
                    case 259:
                        s07Var.e(x07Var);
                        return;
                    case 260:
                        s07Var.k(x07Var);
                        return;
                    case 261:
                        s07Var.getClass();
                        return;
                    case 262:
                        s07Var.h(z07Var, x07Var, i2);
                        return;
                    case 263:
                        s07Var.j(z07Var, x07Var, i2);
                        return;
                    case 264:
                        s07Var.h(z07Var, x07Var, i2);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    public final void b(int i, Object obj) {
        obtainMessage(i, obj).sendToTarget();
    }

    @Override
    public final void handleMessage(Message message) {
        int q;
        ArrayList arrayList = this.a;
        z35 z35Var = this.c;
        ArrayList arrayList2 = z35Var.i;
        em8 em8Var = z35Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && z35Var.e().c.equals(((x07) obj).c)) {
            z35Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i != 262) {
            if (i != 264) {
                switch (i) {
                    case 257:
                        em8Var.v((x07) obj);
                        break;
                    case 258:
                        em8Var.w((x07) obj);
                        break;
                    case 259:
                        x07 x07Var = (x07) obj;
                        em8Var.getClass();
                        if (x07Var.c() != em8Var && (q = em8Var.q(x07Var)) >= 0) {
                            em8Var.C((dm8) em8Var.I.get(q));
                            break;
                        }
                        break;
                }
            } else {
                x07 x07Var2 = (x07) ((f48) obj).b;
                arrayList3.add(x07Var2);
                em8Var.v(x07Var2);
                em8Var.x(x07Var2);
            }
        } else {
            x07 x07Var3 = (x07) ((f48) obj).b;
            em8Var.x(x07Var3);
            if (z35Var.v != null && x07Var3.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    em8Var.w((x07) obj2);
                }
                arrayList3.clear();
            }
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 >= 0) {
                    z07 z07Var = (z07) ((WeakReference) arrayList2.get(size2)).get();
                    if (z07Var == null) {
                        arrayList2.remove(size2);
                    } else {
                        arrayList.addAll(z07Var.b);
                    }
                } else {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((t07) obj3, i, obj, i2);
                    }
                    return;
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
