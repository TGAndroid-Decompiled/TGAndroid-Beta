package defpackage;

import android.text.TextUtils;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
public final class xe3 implements gv3 {
    public final byte a;
    public String b;

    public xe3(String str) {
        this.a = (byte) 1;
        str.getClass();
        this.b = str;
    }

    public static void b(uo3 uo3Var, gja gjaVar) {
        String str = gjaVar.a;
        if (str != null) {
            uo3Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        uo3Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        uo3Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        uo3Var.A("Accept", "application/json");
        uo3Var.A("X-CRASHLYTICS-DEVICE-MODEL", gjaVar.b);
        String str2 = gjaVar.c;
        if (str2 != null) {
            uo3Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = gjaVar.d;
        if (str3 != null) {
            uo3Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = gjaVar.e.c().a;
        if (str4 != null) {
            uo3Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap c(gja gjaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", gjaVar.h);
        hashMap.put("display_version", gjaVar.g);
        hashMap.put("source", Integer.toString(gjaVar.i));
        String str = gjaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public static CharSequence g(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(g(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(g(it.next()));
                }
            }
        } catch (IOException e) {
            s37.b(e);
        }
    }

    @Override
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    public final JSONObject d(ym5 ym5Var) {
        String str = this.b;
        int i = ym5Var.b;
        fje fjeVar = fje.b;
        fjeVar.k("Settings response code was: " + i);
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (fjeVar.f(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = ym5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            fjeVar.l("Failed to parse settings JSON from ".concat(str), e);
            fjeVar.l("Settings response " + str3, null);
            return null;
        }
    }

    public final String e(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    @Override
    public final int f(int i) {
        return -1;
    }

    @Override
    public final int length() {
        return this.b.length();
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return this.b;
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean y(int i) {
        return false;
    }

    public xe3(String str, grf grfVar) {
        this.a = (byte) 0;
        this.b = str;
    }

    public xe3(byte b) {
        this.a = b;
    }
}
