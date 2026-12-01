package defpackage;

import android.text.TextUtils;
import android.util.Log;
import j$.util.Objects;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
public final class yd3 {
    public final byte a;
    public final String b;

    public yd3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = str;
                return;
            default:
                str.getClass();
                this.b = str;
                return;
        }
    }

    public static void b(un3 un3Var, zga zgaVar) {
        String str = zgaVar.a;
        if (str != null) {
            un3Var.B("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        un3Var.B("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        un3Var.B("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        un3Var.B("Accept", "application/json");
        un3Var.B("X-CRASHLYTICS-DEVICE-MODEL", zgaVar.b);
        String str2 = zgaVar.c;
        if (str2 != null) {
            un3Var.B("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = zgaVar.d;
        if (str3 != null) {
            un3Var.B("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = zgaVar.e.c().a;
        if (str4 != null) {
            un3Var.B("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap c(zga zgaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", zgaVar.h);
        hashMap.put("display_version", zgaVar.g);
        hashMap.put("source", Integer.toString(zgaVar.i));
        String str = zgaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public static CharSequence f(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    public final void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(f(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(f(it.next()));
                }
            }
        } catch (IOException e) {
            h27.c(e);
        }
    }

    public final JSONObject d(pl5 pl5Var) {
        int i = pl5Var.b;
        nge ngeVar = nge.b;
        ngeVar.k("Settings response code was: " + i);
        String str = this.b;
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (ngeVar.f(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = pl5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            ngeVar.l("Failed to parse settings JSON from ".concat(str), e);
            ngeVar.l("Settings response " + str3, null);
            return null;
        }
    }

    public final String e(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    public yd3(String str, mof mofVar) {
        this.a = (byte) 0;
        this.b = str;
    }
}
