package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import android.text.TextPaint;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
public abstract class xyb {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static r4d a(u4d u4dVar, an2 an2Var, f73 f73Var) {
        f73Var.getClass();
        Class a = an2Var.a();
        a.getClass();
        return u4dVar.h(a, f73Var);
    }

    public static byte[] b(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        TL_keyboard.ButtonTypeProto type = keyboardButtonProto.getType();
        if (type instanceof TL_keyboard.TL_inlineButtonTypeCallback) {
            return ((TL_keyboard.TL_inlineButtonTypeCallback) type).data;
        }
        return null;
    }

    public static String c(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        TL_keyboard.ButtonTypeProto type = keyboardButtonProto.getType();
        if (type instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            return ((TL_keyboard.TL_inlineButtonTypeUrl) type).url;
        }
        if (type instanceof TL_keyboard.TL_inlineButtonTypeUrlAuth) {
            return ((TL_keyboard.TL_inlineButtonTypeUrlAuth) type).url;
        }
        if (type instanceof TL_keyboard.TL_inlineButtonTypeWebView) {
            return ((TL_keyboard.TL_inlineButtonTypeWebView) type).url;
        }
        if (type instanceof TL_keyboard.TL_buttonTypeSimpleWebView) {
            return ((TL_keyboard.TL_buttonTypeSimpleWebView) type).url;
        }
        return null;
    }

    public static s93 d(azb azbVar, byte[] bArr, int i) {
        z06 p = b16.p();
        azbVar.s(bArr, 0, i, zyb.c, new wka(p, (byte) 29));
        return new s93(p.g());
    }

    public static void e(vmc vmcVar, ye8 ye8Var, int i) {
        vmcVar.b(ye8Var, i, 0);
    }

    public static float f(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
    }

    public static f81 g(int i, h8c h8cVar, Context context, boolean z) {
        f81 f81Var = new f81(h8cVar, context, z);
        f81Var.setRoundRadius(i);
        return f81Var;
    }

    public static TextPaint h(TextPaint textPaint, int i) {
        textPaint.setTypeface(cn.o());
        return new TextPaint(i);
    }

    public static String i(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String j(StringBuilder sb, String str, ao8 ao8Var) {
        sb.append(str);
        return ao8Var.f(sb.toString());
    }

    public static StringBuilder k(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder l(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static UnsupportedOperationException m(Parcel parcel) {
        s9e.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap n(Class cls, azd azdVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, azdVar);
        return hashMap;
    }

    public static HashMap o(Class cls, wzd wzdVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, wzdVar);
        return hashMap;
    }

    public static HashMap p(Class cls, s8e s8eVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, s8eVar);
        return hashMap;
    }

    public static azd q(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new azd(i);
    }

    public static wzd r(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new wzd(i);
    }

    public static void s(int i, e eVar) {
        eVar.presentFragment(new ThemeActivity(i));
    }

    public static void t(hx4 hx4Var, vmc vmcVar) {
        vmcVar.g(new ix4(hx4Var));
    }

    public static void u(AutoCloseable autoCloseable) {
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
        } else if (autoCloseable instanceof ExecutorService) {
            a3.k((ExecutorService) autoCloseable);
        } else if (autoCloseable instanceof TypedArray) {
            ((TypedArray) autoCloseable).recycle();
        } else if (autoCloseable instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) autoCloseable).release();
        } else if (autoCloseable instanceof MediaDrm) {
            ((MediaDrm) autoCloseable).release();
        } else if (autoCloseable instanceof DrmManagerClient) {
            ((DrmManagerClient) autoCloseable).release();
        } else if (autoCloseable instanceof ContentProviderClient) {
            ((ContentProviderClient) autoCloseable).release();
        } else {
            qf8.d();
        }
    }

    public static void v(String str, int i, d61 d61Var, h8c h8cVar) {
        d61Var.t(xo6.M0(i, str), h8cVar).j();
    }

    public static void w(HashMap hashMap) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
    }

    public static float x(float f, float f2, float f3, float f4) {
        return f4 - ((f / f2) * f3);
    }

    public static float y(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f + f2));
    }

    public static float z(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f - f2));
    }
}
