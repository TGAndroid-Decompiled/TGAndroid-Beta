package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
public final class yq4 {
    public static final Object k = new Object();
    public static final pu l = new x4b(0);
    public final Context a;
    public final String b;
    public final nr4 c;
    public final iv2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final ff6 g;
    public final ke9 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public yq4(Context context, String str, nr4 nr4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        g4h.f(str);
        this.b = str;
        this.c = nr4Var;
        fd0 fd0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList h = new sa7(context, new mgf(ComponentDiscoveryService.class, (byte) 23), (byte) 16).h();
        Trace.endSection();
        Trace.beginSection("Runtime");
        vce vceVar = vce.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(h);
        arrayList.add(new dv2(new FirebaseCommonRegistrar(), (byte) 1));
        arrayList.add(new dv2(new ExecutorsRegistrar(), (byte) 1));
        arrayList2.add(qu2.c(context, Context.class, new Class[0]));
        arrayList2.add(qu2.c(this, yq4.class, new Class[0]));
        arrayList2.add(qu2.c(nr4Var, nr4.class, new Class[0]));
        ?? obj = new Object();
        if ((Build.VERSION.SDK_INT >= 24 ? dk0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(qu2.c(fd0Var, fd0.class, new Class[0]));
        }
        iv2 iv2Var = new iv2(vceVar, arrayList, arrayList2, obj);
        this.d = iv2Var;
        Trace.endSection();
        this.g = new ff6(new hv2(this, context, (byte) 2));
        this.h = iv2Var.c(ug3.class);
        vq4 vq4Var = new vq4(this);
        a();
        if (atomicBoolean.get()) {
            hg0.e.a.get();
        }
        copyOnWriteArrayList.add(vq4Var);
        Trace.endSection();
    }

    public static yq4 c() {
        yq4 yq4Var;
        synchronized (k) {
            yq4Var = (yq4) l.get("[DEFAULT]");
            if (yq4Var != null) {
                ((ug3) yq4Var.h.get()).c();
            } else {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + fq.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return yq4Var;
    }

    public static yq4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            nr4 a = nr4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static yq4 g(Context context, nr4 nr4Var) {
        yq4 yq4Var;
        AtomicReference atomicReference = wq4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = wq4.a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        hg0.b(application);
                        hg0.e.a(obj);
                        break;
                    } else if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            pu puVar = l;
            g4h.j("FirebaseApp name [DEFAULT] already exists!", !puVar.containsKey("[DEFAULT]"));
            g4h.i(context, "Application context cannot be null.");
            yq4Var = new yq4(context, "[DEFAULT]", nr4Var);
            puVar.put("[DEFAULT]", yq4Var);
        }
        yq4Var.e();
        return yq4Var;
    }

    public final void a() {
        g4h.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(o0g.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(o0g.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 24) {
            z = dk0.k(context);
        } else {
            z = true;
        }
        String str = this.b;
        if (!z) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            AtomicReference atomicReference = xq4.b;
            if (atomicReference.get() == null) {
                xq4 xq4Var = new xq4(context);
                while (!atomicReference.compareAndSet(null, xq4Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(xq4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        a();
        this.d.l("[DEFAULT]".equals(str));
        ((ug3) this.h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yq4)) {
            return false;
        }
        yq4 yq4Var = (yq4) obj;
        yq4Var.a();
        return this.b.equals(yq4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        nb3 nb3Var = (nb3) this.g.get();
        synchronized (nb3Var) {
            z = nb3Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        us4 us4Var = new us4(this);
        us4Var.d(this.b, "name");
        us4Var.d(this.c, "options");
        return us4Var.toString();
    }
}
