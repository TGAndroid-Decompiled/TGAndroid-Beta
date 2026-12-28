package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.Log;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class wd1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public wd1(Context context, iib iibVar) {
        this.b = new AtomicReference();
        this.c = new AtomicBoolean(false);
        this.h = new a79(this, (byte) 0);
        this.d = iibVar;
        this.a = gj7.w1(b6f.w0).S2;
        Utilities.e.b(new fw8(this, context, (byte) 23));
    }

    public static void f(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final void a(cjb cjbVar) {
        this.f = cjbVar;
        if (((AtomicReference) this.b).get() != null && !((AtomicBoolean) this.c).get()) {
            Utilities.e.a((a79) this.h);
            Utilities.e.c((a79) this.h, d());
        }
    }

    public final nja b(int i) {
        nja njaVar = null;
        try {
            if (!vs8.c(2, i)) {
                JSONObject V0 = ((yu9) this.e).V0();
                if (V0 != null) {
                    nja j0 = ((p77) this.d).j0(V0);
                    f("Loaded cached settings: ", V0);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (!vs8.c(3, i) && j0.c < currentTimeMillis) {
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                            return null;
                        }
                    } else {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return j0;
                        } catch (Exception e) {
                            njaVar = j0;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return njaVar;
                        }
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final nja c() {
        return (nja) ((AtomicReference) this.g).get();
    }

    public final long d() {
        if (((b79) this.e) == null) {
            return 750L;
        }
        int o = fna.o();
        if (o != 1) {
            if (o != 2) {
                return 800L;
            }
            return 80L;
        }
        return 400L;
    }

    public final void e() {
        this.g = null;
        n41 n41Var = (n41) this.h;
        if (n41Var != null) {
            n41Var.b();
            this.h = null;
        }
    }

    public final void g(boolean z) {
        if (((AtomicBoolean) this.c).getAndSet(z) != z) {
            if (z) {
                Utilities.e.a((a79) this.h);
                if (((b79) this.e) != null) {
                    this.e = null;
                    nm.h3(new a79(this, (byte) 1));
                    return;
                }
                return;
            }
            Utilities.e.a((a79) this.h);
            Utilities.e.c((a79) this.h, d());
        }
    }

    public final void h(long j, long j2, boolean z) {
        boolean z2;
        n41 f;
        wie wieVar = (wie) this.e;
        Context context = (Context) this.b;
        if (!z) {
            e();
            return;
        }
        if (((h41) this.g) == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            h41 h41Var = new h41(context, wieVar);
            this.g = h41Var;
            h41Var.a.setAutoRepeat(true);
            ((h41) this.g).a.f(2131624005, 32, 32, null);
            ((h41) this.g).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ((h41) this.g).b.setText(ki6.a0(null, null, 2131744161, (String) this.a));
            l41 l41Var = new l41(wieVar, context, true);
            l41Var.b = new nt0(this, (byte) 25);
            ((h41) this.g).setButton(l41Var);
            e eVar = (e) this.d;
            if (eVar != null) {
                f = n41.g(eVar, (h41) this.g, -1);
            } else {
                f = n41.f((FrameLayout) this.c, (h41) this.g, -1);
            }
            this.h = f;
        }
        if (j2 > 0) {
            ((h41) this.g).c.c(ki6.a0(null, null, 2131744160, nm.j0(Math.min(j, j2), false, false), nm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((n41) this.h).k(true);
        }
    }

    public wd1(e eVar, String str, u0b u0bVar) {
        this.b = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.a = str;
        this.f = u0bVar;
    }

    public wd1(Context context, FrameLayout frameLayout, wie wieVar, String str, Runnable runnable) {
        this.b = context;
        this.c = frameLayout;
        this.d = null;
        this.e = wieVar;
        this.a = str;
        this.f = runnable;
    }

    public wd1(Context context, hka hkaVar, q7i q7iVar, p77 p77Var, yu9 yu9Var, yd3 yd3Var, p83 p83Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new TaskCompletionSource());
        this.b = context;
        this.c = hkaVar;
        this.d = p77Var;
        this.e = yu9Var;
        this.a = yd3Var;
        this.f = p83Var;
        atomicReference.set(q7i.w1(q7iVar));
    }
}
