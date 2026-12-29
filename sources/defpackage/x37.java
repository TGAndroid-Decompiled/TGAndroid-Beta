package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class x37 {
    public static n75 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public x37(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        rfe.b("The media router service must only be accessed on the application's main thread.");
    }

    public static n75 c() {
        n75 n75Var = c;
        if (n75Var != null) {
            return n75Var;
        }
        rfe.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static x37 d(Context context) {
        if (context != null) {
            b();
            n75 n75Var = c;
            if (n75Var == null) {
                n75Var = new n75(context.getApplicationContext());
                c = n75Var;
            }
            ArrayList arrayList = n75Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    x37 x37Var = (x37) ((WeakReference) arrayList.get(size)).get();
                    if (x37Var == null) {
                        arrayList.remove(size);
                    } else if (x37Var.a == context) {
                        return x37Var;
                    }
                } else {
                    x37 x37Var2 = new x37(context);
                    arrayList.add(new WeakReference(x37Var2));
                    return x37Var2;
                }
            }
        } else {
            ej6.j("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        n75 n75Var = c;
        if (n75Var != null) {
            cl2 cl2Var = n75Var.C;
            if (cl2Var != null) {
                d57 d57Var = (d57) cl2Var.b;
                if (d57Var != null) {
                    return ((q47) d57Var.b).c;
                }
                return null;
            }
            d57 d57Var2 = n75Var.D;
            if (d57Var2 != null) {
                return ((q47) d57Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static v37 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        z37 z37Var = c().u;
        if (z37Var != null && (bundle = z37Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(z37 z37Var) {
        boolean z;
        b();
        n75 c2 = c();
        z37 z37Var2 = c2.u;
        k75 k75Var = c2.a;
        c2.u = z37Var;
        boolean f = c2.f();
        y17 y17Var = c2.r;
        if (f) {
            if (y17Var == null) {
                y17 y17Var2 = new y17(c2.h, new be3(c2, (byte) 10));
                c2.r = y17Var2;
                c2.a(y17Var2, true);
                c2.k();
                ji3 ji3Var = c2.c;
                ((Handler) ji3Var.d).post((hw6) ji3Var.h);
            }
            if (z37Var2 != null && z37Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != z37Var.d) {
                y17 y17Var3 = c2.r;
                y17Var3.h = c2.A;
                if (!y17Var3.b) {
                    y17Var3.b = true;
                    ((c1) y17Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (y17Var != null) {
            u37 d = c2.d(y17Var);
            if (d != null) {
                b();
                y17Var.f = null;
                y17Var.h(null);
                c2.m(d, null);
                k75Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            ji3 ji3Var2 = c2.c;
            ((Handler) ji3Var2.d).post((hw6) ji3Var2.h);
        }
        k75Var.b(769, z37Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            n75 c2 = c();
            v37 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        ej6.j("Unsupported reason to unselect route");
    }

    public final void a(p37 p37Var, q37 q37Var, int i) {
        r37 r37Var;
        if (p37Var != null) {
            if (q37Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((r37) arrayList.get(i2)).b == q37Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    r37Var = new r37(this, q37Var);
                    arrayList.add(r37Var);
                } else {
                    r37Var = (r37) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != r37Var.d) {
                    r37Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                r37Var.e = elapsedRealtime;
                p37 p37Var2 = r37Var.c;
                p37Var2.a();
                p37Var.a();
                if (!p37Var2.b.containsAll(p37Var.b)) {
                    p37 p37Var3 = r37Var.c;
                    ?? obj = new Object();
                    if (p37Var3 != null) {
                        p37Var3.a();
                        if (!p37Var3.b.isEmpty()) {
                            obj.a = new ArrayList(p37Var3.b);
                        }
                        obj.a(p37Var.c());
                        r37Var.c = obj.b();
                    } else {
                        ej6.j("selector must not be null");
                        return;
                    }
                } else {
                    z2 = z;
                }
                if (z2) {
                    c().k();
                    return;
                }
                return;
            }
            ej6.j("callback must not be null");
            return;
        }
        ej6.j("selector must not be null");
    }

    public final void h(q37 q37Var) {
        if (q37Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((r37) arrayList.get(i)).b == q37Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                c().k();
                return;
            }
            return;
        }
        ej6.j("callback must not be null");
    }
}
