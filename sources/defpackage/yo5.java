package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class yo5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final nt5 a;
    public final Context b;
    public final String c;
    public final rk4 d;
    public final v73 e;
    public ha0 f;

    public yo5(Context context, String str, rk4 rk4Var, v73 v73Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = rk4Var;
                this.e = v73Var;
                this.a = new Object();
                return;
            }
            te6.j("appIdentifier must not be null");
            throw null;
        }
        te6.j("appContext must not be null");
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

    public final defpackage.nk4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo5.b(boolean):nk4");
    }

    public final synchronized ha0 c() {
        String str;
        ha0 ha0Var = this.f;
        if (ha0Var != null && (ha0Var.b != null || !this.e.a())) {
            return this.f;
        }
        jge jgeVar = jge.b;
        jgeVar.k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        jgeVar.k("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            nk4 b = b(false);
            jgeVar.k("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new nk4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new ha0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new ha0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new ha0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new ha0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        jgeVar.k("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        nt5 nt5Var = this.a;
        Context context = this.b;
        synchronized (nt5Var) {
            String str2 = nt5Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                nt5Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = nt5Var.a;
            }
        }
        return str;
    }
}
