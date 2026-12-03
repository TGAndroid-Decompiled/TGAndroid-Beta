package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;
public abstract class xz6 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public xz6(Context context, fj4 fj4Var) {
        this.e = new d1(this, (byte) 10);
        if (context != null) {
            this.a = context;
            if (fj4Var == null) {
                this.d = new fj4(new ComponentName(context, getClass()), (byte) 17);
                return;
            } else {
                this.d = fj4Var;
                return;
            }
        }
        nf6.i("context must not be null");
        throw null;
    }

    public vz6 c(String str) {
        if (str != null) {
            return null;
        }
        nf6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract wz6 d(String str);

    public wz6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return d(str);
            }
            nf6.i("routeGroupId cannot be null");
            return null;
        }
        nf6.i("routeId cannot be null");
        return null;
    }

    public abstract void f(cz6 cz6Var);

    public final void g(xq4 xq4Var) {
        h07.b();
        if (((xq4) this.n) != xq4Var) {
            this.n = xq4Var;
            if (!this.c) {
                this.c = true;
                ((d1) this.e).sendEmptyMessage(1);
            }
        }
    }

    public final void h(cz6 cz6Var) {
        h07.b();
        if (!Objects.equals((cz6) this.h, cz6Var)) {
            this.h = cz6Var;
            if (!this.b) {
                this.b = true;
                ((d1) this.e).sendEmptyMessage(2);
            }
        }
    }

    public abstract Object i(xu3 xu3Var, Context context);

    public abstract void j();

    public final boolean k() {
        if (m() != null) {
            return true;
        }
        return false;
    }

    public final void l() {
        synchronized (this.d) {
            if (this.n == null) {
                return;
            }
            try {
                j();
            } catch (RemoteException e) {
                Log.e((String) this.e, "Could not finalize native handle", e);
            }
        }
    }

    public final Object m() {
        xu3 xu3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                xu3Var = xu3.c(this.a, xu3.c, (String) this.f);
            } catch (uu3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    xu3Var = xu3.c(this.a, xu3.b, concat);
                } catch (uu3 e) {
                    uxe.a(e, "Error loading optional module %s", concat);
                    if (!this.b) {
                        String str = (String) this.h;
                        if (Log.isLoggable("Vision", 3)) {
                            Log.d("Vision", "Broadcasting download intent for dependency ".concat(str));
                        }
                        Intent intent = new Intent();
                        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
                        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", (String) this.h);
                        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
                        this.a.sendBroadcast(intent);
                        this.b = true;
                    }
                    xu3Var = null;
                }
            }
            if (xu3Var != null) {
                try {
                    this.n = i(xu3Var, this.a);
                } catch (RemoteException | uu3 e2) {
                    Log.e((String) this.e, "Error creating remote native handle", e2);
                }
            }
            boolean z = this.c;
            Object obj2 = this.n;
            if (!z) {
                if (obj2 == null) {
                    Log.w((String) this.e, "Native handle not yet available. Reverting to no-op handle.");
                    this.c = true;
                }
            } else if (obj2 != null) {
                Log.w((String) this.e, "Native handle is now available.");
            }
            return this.n;
        }
    }

    public xz6(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
