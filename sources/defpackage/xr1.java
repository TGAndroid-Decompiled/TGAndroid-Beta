package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public abstract class xr1 {
    public static int A(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static boolean a(fc7 fc7Var) {
        if (fc7Var != null && fc7.E0(fc7Var.k) == 1271266957) {
            return true;
        }
        return false;
    }

    public static hu2 b() {
        return new ju2();
    }

    public static ku2 c() {
        ?? ju2Var = new ju2();
        ju2Var.e = -1.7976931348623157E308d;
        ju2Var.f = Double.MAX_VALUE;
        return ju2Var;
    }

    public static nu2 d() {
        return new ju2();
    }

    public static pu2 e() {
        ?? ju2Var = new ju2();
        ju2Var.f = Integer.MIN_VALUE;
        ju2Var.g = Integer.MAX_VALUE;
        return ju2Var;
    }

    public static su2 f() {
        ?? ju2Var = new ju2();
        ju2Var.e = Long.MIN_VALUE;
        ju2Var.f = Long.MAX_VALUE;
        return ju2Var;
    }

    public static uu2 g() {
        ?? ju2Var = new ju2();
        ju2Var.d = Collections.EMPTY_SET;
        return ju2Var;
    }

    public static float h(float f, float f2, float f3) {
        return (bm.O(f) * f2) + f3;
    }

    public static float i(float f, float f2, float f3, float f4) {
        return f4 - ((f * f2) * f3);
    }

    public static float j(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int k(float f, int i, int i2) {
        return (i - bm.M(f)) + i2;
    }

    public static int l(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int m(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static m1b n(float f, float f2, float f3) {
        m1b m1bVar = new m1b(f);
        m1bVar.b(f2);
        m1bVar.a(f3);
        return m1bVar;
    }

    public static SharedPreferences o(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Object p(int i, List list) {
        return list.get(list.size() - i);
    }

    public static String q(int i, String str) {
        return i + str;
    }

    public static void r(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void s(yja yjaVar) {
        ym9.a().getClass();
        ym9.b(yjaVar);
    }

    public static void t(String str, String str2, String str3) {
        rtd.f(str3, str + str2);
    }

    public static boolean u(String str) {
        return new File(str).exists();
    }

    public static boolean v(TLRPC.TL_game tL_game) {
        if (tL_game != null) {
            return true;
        }
        return false;
    }

    public static float w(float f, float f2, float f3, float f4) {
        return Math.max(f4, f3 - (f / f2));
    }

    public static int x(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicWidth() / i) + i2;
    }

    public static float y(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static int z(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicHeight() / i);
    }
}
