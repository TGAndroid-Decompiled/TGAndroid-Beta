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
public final class z07 {
    public static z35 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public z07(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        fpb.c("The media router service must only be accessed on the application's main thread.");
    }

    public static z35 c() {
        z35 z35Var = c;
        if (z35Var != null) {
            return z35Var;
        }
        fpb.c("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static z07 d(Context context) {
        if (context != null) {
            b();
            z35 z35Var = c;
            if (z35Var == null) {
                z35Var = new z35(context.getApplicationContext());
                c = z35Var;
            }
            ArrayList arrayList = z35Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    z07 z07Var = (z07) ((WeakReference) arrayList.get(size)).get();
                    if (z07Var == null) {
                        arrayList.remove(size);
                    } else if (z07Var.a == context) {
                        return z07Var;
                    }
                } else {
                    z07 z07Var2 = new z07(context);
                    arrayList.add(new WeakReference(z07Var2));
                    return z07Var2;
                }
            }
        } else {
            eg6.i("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        z35 z35Var = c;
        if (z35Var != null) {
            uo3 uo3Var = z35Var.C;
            if (uo3Var != null) {
                f27 f27Var = (f27) uo3Var.b;
                if (f27Var != null) {
                    return ((s17) f27Var.b).c;
                }
                return null;
            }
            f27 f27Var2 = z35Var.D;
            if (f27Var2 != null) {
                return ((s17) f27Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static x07 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        b17 b17Var = c().u;
        if (b17Var != null && (bundle = b17Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(b17 b17Var) {
        boolean z;
        b();
        z35 c2 = c();
        b17 b17Var2 = c2.u;
        w35 w35Var = c2.a;
        c2.u = b17Var;
        boolean f = c2.f();
        yy6 yy6Var = c2.r;
        if (f) {
            if (yy6Var == null) {
                yy6 yy6Var2 = new yy6(c2.h, new ad3(c2, (byte) 11));
                c2.r = yy6Var2;
                c2.a(yy6Var2, true);
                c2.k();
                ch3 ch3Var = c2.c;
                ((Handler) ch3Var.d).post((q97) ch3Var.h);
            }
            if (b17Var2 != null && b17Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != b17Var.d) {
                yy6 yy6Var3 = c2.r;
                yy6Var3.h = c2.A;
                if (!yy6Var3.b) {
                    yy6Var3.b = true;
                    ((d1) yy6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (yy6Var != null) {
            w07 d = c2.d(yy6Var);
            if (d != null) {
                b();
                yy6Var.f = null;
                yy6Var.h(null);
                c2.m(d, null);
                w35Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            ch3 ch3Var2 = c2.c;
            ((Handler) ch3Var2.d).post((q97) ch3Var2.h);
        }
        w35Var.b(769, b17Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            z35 c2 = c();
            x07 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        eg6.i("Unsupported reason to unselect route");
    }

    public final void a(r07 r07Var, s07 s07Var, int i) {
        t07 t07Var;
        if (r07Var != null) {
            if (s07Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((t07) arrayList.get(i2)).b == s07Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    t07Var = new t07(this, s07Var);
                    arrayList.add(t07Var);
                } else {
                    t07Var = (t07) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != t07Var.d) {
                    t07Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                t07Var.e = elapsedRealtime;
                r07 r07Var2 = t07Var.c;
                r07Var2.a();
                r07Var.a();
                if (!r07Var2.b.containsAll(r07Var.b)) {
                    r07 r07Var3 = t07Var.c;
                    ?? obj = new Object();
                    if (r07Var3 != null) {
                        r07Var3.a();
                        if (!r07Var3.b.isEmpty()) {
                            obj.a = new ArrayList(r07Var3.b);
                        }
                        obj.a(r07Var.c());
                        t07Var.c = obj.b();
                    } else {
                        eg6.i("selector must not be null");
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
            eg6.i("callback must not be null");
            return;
        }
        eg6.i("selector must not be null");
    }

    public final void h(s07 s07Var) {
        if (s07Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((t07) arrayList.get(i)).b == s07Var) {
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
        eg6.i("callback must not be null");
    }
}
