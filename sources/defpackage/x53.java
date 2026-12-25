package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
public final class x53 {
    public final byte a;
    public String b;
    public String c;

    public x53(la7 la7Var) {
        this.a = (byte) 1;
        Context context = (Context) la7Var.b;
        int e = zr2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (e != 0) {
            this.b = "Unity";
            String string = context.getResources().getString(e);
            this.c = string;
            String i = y50.i("Unity Editor version is: ", string);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i, null);
                return;
            }
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream open = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (open != null) {
                    open.close();
                }
                this.b = "Flutter";
                this.c = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.b = null;
        this.c = null;
    }

    public final fh9 a() {
        if (!"first_party".equals(this.c)) {
            if (this.b != null) {
                if (this.c != null) {
                    return new fh9(this);
                }
                to6.k("Product type must be provided.");
                return null;
            }
            to6.k("Product id must be provided.");
            return null;
        }
        to6.k("Serialized doc id must be provided for first party products.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                return this.b + ", " + this.c;
            default:
                return super.toString();
        }
    }

    public x53(String str, String str2, byte b) {
        this.a = b;
        this.b = str;
        this.c = str2;
    }

    public x53(String str, String str2) {
        this.a = (byte) 0;
        this.b = str;
        this.c = str2;
        if (str.length() > 0) {
            return;
        }
        to6.k("userId should not be empty");
        throw null;
    }

    public x53() {
        this.a = (byte) 3;
    }
}
