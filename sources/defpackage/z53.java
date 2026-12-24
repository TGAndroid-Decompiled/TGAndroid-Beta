package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
public final class z53 {
    public final byte a;
    public String b;
    public String c;

    public z53(ab7 ab7Var) {
        this.a = (byte) 1;
        Context context = (Context) ab7Var.b;
        int e = bs2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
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

    public final fi9 a() {
        if (!"first_party".equals(this.c)) {
            if (this.b != null) {
                if (this.c != null) {
                    return new fi9(this);
                }
                wo6.j("Product type must be provided.");
                return null;
            }
            wo6.j("Product id must be provided.");
            return null;
        }
        wo6.j("Serialized doc id must be provided for first party products.");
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

    public z53(String str, String str2, byte b) {
        this.a = b;
        this.b = str;
        this.c = str2;
    }

    public z53(String str, String str2) {
        this.a = (byte) 0;
        this.b = str;
        this.c = str2;
        if (str.length() > 0) {
            return;
        }
        wo6.j("userId should not be empty");
        throw null;
    }

    public z53() {
        this.a = (byte) 3;
    }
}
