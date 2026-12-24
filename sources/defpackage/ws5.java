package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.Objects;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
public final class ws5 {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = "\\Q/\\E";
    public final aw2 a;
    public final Context b;
    public final String c;
    public final lm4 d;
    public final f93 e;
    public gb0 f;

    public ws5(Context context, String str, lm4 lm4Var, f93 f93Var) {
        if (context != null) {
            if (str != null) {
                this.b = context;
                this.c = str;
                this.d = lm4Var;
                this.e = f93Var;
                this.a = new Object();
                return;
            }
            vi6.i("appIdentifier must not be null");
            throw null;
        }
        vi6.i("appContext must not be null");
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

    public final defpackage.hm4 b(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ws5.b(boolean):hm4");
    }

    public final synchronized gb0 c() {
        String str;
        gb0 gb0Var = this.f;
        if (gb0Var != null && (gb0Var.b != null || !this.e.a())) {
            return this.f;
        }
        gpe gpeVar = gpe.b;
        gpeVar.l("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        gpeVar.l("Cached Firebase Installation ID: " + string);
        if (this.e.a()) {
            hm4 b = b(false);
            gpeVar.l("Fetched Firebase Installation ID: " + b.a);
            if (b.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                b = new hm4(str, null);
            }
            if (Objects.equals(b.a, string)) {
                this.f = new gb0(sharedPreferences.getString("crashlytics.installation.id", null), b.a, b.b);
            } else {
                this.f = new gb0(a(b.a, sharedPreferences), b.a, b.b);
            }
        } else if (string != null && string.startsWith("SYN_")) {
            this.f = new gb0(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        } else {
            this.f = new gb0(a("SYN_" + UUID.randomUUID().toString(), sharedPreferences), null, null);
        }
        gpeVar.l("Install IDs: " + this.f);
        return this.f;
    }

    public final String d() {
        String str;
        aw2 aw2Var = this.a;
        Context context = this.b;
        synchronized (aw2Var) {
            String str2 = aw2Var.a;
            if (str2 == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                str2 = installerPackageName;
                aw2Var.a = str2;
            }
            if ("".equals(str2)) {
                str = null;
            } else {
                str = aw2Var.a;
            }
        }
        return str;
    }
}
