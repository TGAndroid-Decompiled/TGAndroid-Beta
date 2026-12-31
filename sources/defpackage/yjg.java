package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
public abstract class yjg {
    public static final Object f = new Object();
    public static Context g;
    public static volatile Boolean h;
    public final qqf a;
    public final String b;
    public final String c;
    public final Object d;
    public volatile kjg e = null;

    public yjg(qqf qqfVar, String str, Object obj) {
        String str2;
        String str3;
        if (((Uri) qqfVar.b) != null) {
            this.a = qqfVar;
            String valueOf = String.valueOf((String) qqfVar.c);
            if (str.length() != 0) {
                str2 = valueOf.concat(str);
            } else {
                str2 = new String(valueOf);
            }
            this.c = str2;
            String valueOf2 = String.valueOf((String) qqfVar.d);
            if (str.length() != 0) {
                str3 = valueOf2.concat(str);
            } else {
                str3 = new String(valueOf2);
            }
            this.b = str3;
            this.d = obj;
            return;
        }
        qf6.j("Must pass a valid SharedPreferences file name or ContentProvider URI");
        throw null;
    }

    public static void b(Context context) {
        Context applicationContext;
        if (g == null) {
            synchronized (f) {
                if ((Build.VERSION.SDK_INT < 24 || !context.isDeviceProtectedStorage()) && (applicationContext = context.getApplicationContext()) != null) {
                    context = applicationContext;
                }
                if (g != context) {
                    h = null;
                }
                g = context;
            }
        }
    }

    public static Object c(ylg ylgVar) {
        try {
            return ylgVar.zzp();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return ylgVar.zzp();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    public static boolean e() {
        String str;
        if (h == null) {
            Context context = g;
            boolean z = false;
            if (context == null) {
                return false;
            }
            if (Binder.getCallingPid() == Process.myPid()) {
                str = context.getPackageName();
            } else {
                str = null;
            }
            if (k6i.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES", Binder.getCallingPid(), Binder.getCallingUid(), str) == 0) {
                z = true;
            }
            h = Boolean.valueOf(z);
        }
        return h.booleanValue();
    }

    public final java.lang.Object a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yjg.a():java.lang.Object");
    }

    public abstract Object d(String str);
}
