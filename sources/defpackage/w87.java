package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;
public abstract class w87 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public w87(Context context, jo4 jo4Var) {
        this.e = new c1(this, (byte) 10);
        if (context != null) {
            this.a = context;
            if (jo4Var == null) {
                this.d = new jo4(new ComponentName(context, getClass()), (byte) 19);
                return;
            } else {
                this.d = jo4Var;
                return;
            }
        }
        to6.k("context must not be null");
        throw null;
    }

    public u87 c(String str) {
        if (str != null) {
            return null;
        }
        to6.k("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract v87 d(String str);

    public v87 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return d(str);
            }
            to6.k("routeGroupId cannot be null");
            return null;
        }
        to6.k("routeId cannot be null");
        return null;
    }

    public abstract void f(b87 b87Var);

    public final void g(bx4 bx4Var) {
        g97.b();
        if (((bx4) this.n) != bx4Var) {
            this.n = bx4Var;
            if (!this.c) {
                this.c = true;
                ((c1) this.e).sendEmptyMessage(1);
            }
        }
    }

    public final void h(b87 b87Var) {
        g97.b();
        if (!Objects.equals((b87) this.h, b87Var)) {
            this.h = b87Var;
            if (!this.b) {
                this.b = true;
                ((c1) this.e).sendEmptyMessage(2);
            }
        }
    }

    public abstract Object i(pz3 pz3Var, Context context);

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
        pz3 pz3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                pz3Var = pz3.c(this.a, pz3.c, (String) this.f);
            } catch (mz3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    pz3Var = pz3.c(this.a, pz3.b, concat);
                } catch (mz3 e) {
                    xef.a(e, "Error loading optional module %s", concat);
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
                    pz3Var = null;
                }
            }
            if (pz3Var != null) {
                try {
                    this.n = i(pz3Var, this.a);
                } catch (RemoteException | mz3 e2) {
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

    public w87(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
