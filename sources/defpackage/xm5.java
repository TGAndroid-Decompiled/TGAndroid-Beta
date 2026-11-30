package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class xm5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final bd3 a;
    public final Context b;
    public final String c;
    public final oj4 d;
    public final y63 e;
    public x90 f;

    public xm5(Context context, String str, oj4 oj4Var, y63 y63Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = oj4Var;
                this.e = y63Var;
                this.a = new Object();
                return;
            }
            kr5.i("appIdentifier must not be null");
            throw null;
        }
        kr5.i("appContext must not be null");
        throw null;
    }

    public final synchronized String a(String str, SharedPreferences sharedPreferences) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final defpackage.kj4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm5.b(boolean):kj4");
    }

    public final synchronized x90 c() {
        String str;
        x90 x90Var = this.f;
        if (x90Var != null && (x90Var.b != null || !this.e.a())) {
            return this.f;
        }
        pde pdeVar = pde.b;
        pdeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        pdeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            kj4 b = b(false);
            pdeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new kj4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new x90(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new x90(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new x90(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new x90(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        pdeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        bd3 bd3Var = this.a;
        Context context = this.b;
        synchronized (bd3Var) {
            String str2 = bd3Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                bd3Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = bd3Var.a;
            }
        }
        return str;
    }
}
