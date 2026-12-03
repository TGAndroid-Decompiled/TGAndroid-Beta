package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class zd1 {
    public static final String[] o = {"34", "37"};
    public static final String[] p = {"60", "62", "64", "65"};
    public static final String[] q = {"35"};
    public static final String[] r = {"300", "301", "302", "303", "304", "305", "309", "36", "38", "39"};
    public static final String[] s = {"4"};
    public static final String[] t = {"2221", "2222", "2223", "2224", "2225", "2226", "2227", "2228", "2229", "223", "224", "225", "226", "227", "228", "229", "23", "24", "25", "26", "270", "271", "2720", "50", "51", "52", "53", "54", "55"};
    public final Object a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public Object j;
    public Object k;
    public final Object l;
    public final Object m;
    public final Object n;

    public zd1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        String replaceAll;
        String str16;
        if (str == null) {
            replaceAll = null;
        } else {
            replaceAll = str.trim().replaceAll("\\s+|-", "");
        }
        this.a = g6f.e(replaceAll);
        this.m = num;
        this.n = num2;
        this.b = g6f.e(str2);
        this.c = g6f.e(str3);
        this.d = g6f.e(str4);
        this.e = g6f.e(str5);
        this.f = g6f.e(str6);
        this.g = g6f.e(str7);
        this.h = g6f.e(str8);
        this.i = g6f.e(str9);
        this.k = g6f.a(str10) == null ? c() : str10;
        if (g6f.e(str11) == null) {
            str16 = d();
        } else {
            str16 = str11;
        }
        this.j = str16;
        g6f.e(str12);
        g6f.b(str13);
        g6f.e(str14);
        this.l = g6f.e(str15);
    }

    public final void a(gd1 gd1Var) {
        n17.y();
        n17.y();
        ((m17) this.d).A();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((zj) this.i).a(new dw2((byte) 3));
                ((u03) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (gd1Var.c().b.a) {
                if (!((u03) this.f).d(gd1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((u03) this.f).j(((TaskCompletionSource) ((AtomicReference) gd1Var.h).get()).getTask());
                return;
            }
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
            }
            throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
        } finally {
            e();
        }
    }

    public final void b(gd1 gd1Var) {
        Future<?> submit = ((e23) ((n17) this.n).b).a.submit(new v03(this, gd1Var, (byte) 1));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            submit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e3);
        }
    }

    public final String c() {
        String str;
        String str2 = (String) this.a;
        if (g6f.d((String) this.k) && !g6f.d(str2)) {
            if (g6f.c(str2, o)) {
                str = "American Express";
            } else if (g6f.c(str2, p)) {
                str = "Discover";
            } else if (g6f.c(str2, q)) {
                str = "JCB";
            } else if (g6f.c(str2, r)) {
                str = "Diners Club";
            } else if (g6f.c(str2, s)) {
                str = "Visa";
            } else if (g6f.c(str2, t)) {
                str = "MasterCard";
            } else {
                str = "Unknown";
            }
            this.k = str;
        }
        return (String) this.k;
    }

    public final String d() {
        String str = (String) this.a;
        if (!g6f.d((String) this.j)) {
            return (String) this.j;
        }
        if (str != null && str.length() > 4) {
            String substring = str.substring(str.length() - 4, str.length());
            this.j = substring;
            return substring;
        }
        return null;
    }

    public final void e() {
        n17.y();
        try {
            m17 m17Var = (m17) this.d;
            if (!new File((File) ((yf4) m17Var.c).c, (String) m17Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public zd1(bl4 bl4Var, sp5 sp5Var, w03 w03Var, o83 o83Var, zj zjVar, zj zjVar2, yf4 yf4Var, q03 q03Var, xc9 xc9Var, n17 n17Var) {
        this.b = o83Var;
        bl4Var.a();
        this.a = bl4Var.a;
        this.g = sp5Var;
        this.l = w03Var;
        this.i = zjVar;
        this.j = zjVar2;
        this.h = yf4Var;
        this.k = q03Var;
        this.m = xc9Var;
        this.n = n17Var;
        System.currentTimeMillis();
        this.c = new dm4((byte) 13);
    }
}
