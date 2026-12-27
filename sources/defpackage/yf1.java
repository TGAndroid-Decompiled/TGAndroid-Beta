package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
public final class yf1 {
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

    public yf1(String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.a = o7h.e(str == null ? null : str.trim().replaceAll("\\s+|-", ""));
        this.m = num;
        this.n = num2;
        this.b = o7h.e(str2);
        this.c = o7h.e(str3);
        this.d = o7h.e(str4);
        this.e = o7h.e(str5);
        this.f = o7h.e(str6);
        this.g = o7h.e(str7);
        this.h = o7h.e(str8);
        this.i = o7h.e(str9);
        this.k = o7h.a(str10) == null ? c() : str10;
        this.j = o7h.e(str11) == null ? d() : str11;
        o7h.e(str12);
        o7h.b(str13);
        o7h.e(str14);
        this.l = o7h.e(str15);
    }

    public final void a(ff1 ff1Var) {
        ta7.t();
        ta7.t();
        ((sa7) this.d).c();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                ((ll) this.i).a(new yr2((byte) 6));
                ((n33) this.f).i();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
            }
            if (ff1Var.c().b.a) {
                if (!((n33) this.f).d(ff1Var)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                ((n33) this.f).j(((TaskCompletionSource) ((AtomicReference) ff1Var.h).get()).getTask());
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

    public final void b(ff1 ff1Var) {
        Future<?> submit = ((y43) ((ta7) this.n).b).a.submit(new o33(this, ff1Var, (byte) 1));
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
        if (o7h.d((String) this.k) && !o7h.d(str2)) {
            if (o7h.c(str2, o)) {
                str = "American Express";
            } else if (o7h.c(str2, p)) {
                str = "Discover";
            } else if (o7h.c(str2, q)) {
                str = "JCB";
            } else if (o7h.c(str2, r)) {
                str = "Diners Club";
            } else if (o7h.c(str2, s)) {
                str = "Visa";
            } else if (o7h.c(str2, t)) {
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
        if (!o7h.d((String) this.j)) {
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
        ta7.t();
        try {
            sa7 sa7Var = (sa7) this.d;
            if (!new File((File) ((tl4) sa7Var.c).c, (String) sa7Var.b).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public yf1(yq4 yq4Var, by5 by5Var, q33 q33Var, mb3 mb3Var, ll llVar, ll llVar2, tl4 tl4Var, j33 j33Var, qs8 qs8Var, ta7 ta7Var) {
        this.b = mb3Var;
        yq4Var.a();
        this.a = yq4Var.a;
        this.g = by5Var;
        this.l = q33Var;
        this.i = llVar;
        this.j = llVar2;
        this.h = tl4Var;
        this.k = j33Var;
        this.m = qs8Var;
        this.n = ta7Var;
        System.currentTimeMillis();
        this.c = new ti4((byte) 16);
    }
}
