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
        this.a = h6f.e(replaceAll);
        this.m = num;
        this.n = num2;
        this.b = h6f.e(str2);
        this.c = h6f.e(str3);
        this.d = h6f.e(str4);
        this.e = h6f.e(str5);
        this.f = h6f.e(str6);
        this.g = h6f.e(str7);
        this.h = h6f.e(str8);
        this.i = h6f.e(str9);
        this.k = h6f.a(str10) == null ? c() : str10;
        if (h6f.e(str11) == null) {
            str16 = d();
        } else {
            str16 = str11;
        }
        this.j = str16;
        h6f.e(str12);
        h6f.b(str13);
        h6f.e(str14);
        this.l = h6f.e(str15);
    }

    public final void a(gd1 gd1Var) {
        o17.y();
        o17.y();
        ((n17) this.d).A();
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
        Future<?> submit = ((e23) ((o17) this.n).b).a.submit(new v03(this, gd1Var, (byte) 1));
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
        if (h6f.d((String) this.k) && !h6f.d(str2)) {
            if (h6f.c(str2, o)) {
                str = "American Express";
            } else if (h6f.c(str2, p)) {
                str = "Discover";
            } else if (h6f.c(str2, q)) {
                str = "JCB";
            } else if (h6f.c(str2, r)) {
                str = "Diners Club";
            } else if (h6f.c(str2, s)) {
                str = "Visa";
            } else if (h6f.c(str2, t)) {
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
        if (!h6f.d((String) this.j)) {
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
        o17.y();
        try {
            n17 n17Var = (n17) this.d;
            if (!new File((File) ((zf4) n17Var.c).c, (String) n17Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public zd1(cl4 cl4Var, tp5 tp5Var, w03 w03Var, o83 o83Var, zj zjVar, zj zjVar2, zf4 zf4Var, q03 q03Var, yc9 yc9Var, o17 o17Var) {
        this.b = o83Var;
        cl4Var.a();
        this.a = cl4Var.a;
        this.g = tp5Var;
        this.l = w03Var;
        this.i = zjVar;
        this.j = zjVar2;
        this.h = zf4Var;
        this.k = q03Var;
        this.m = yc9Var;
        this.n = o17Var;
        System.currentTimeMillis();
        this.c = new em4((byte) 13);
    }
}
