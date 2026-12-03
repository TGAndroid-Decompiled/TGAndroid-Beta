package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteDatabase;
public abstract class zt2 {
    public static void A(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
        sQLiteDatabase.executeFast(str4).stepThis().dispose();
    }

    public static float B(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) / f3);
    }

    public static void C(lt3 lt3Var, lt3 lt3Var2) {
        if (lt3Var != lt3Var2) {
            if (lt3Var2 != null) {
                lt3Var2.d(null);
            }
            if (lt3Var != null) {
                lt3Var.c(null);
            }
        }
    }

    public static boolean a(int i, int i2, int i3) {
        switch (i) {
            case 1:
                if (((i2 + i3) & 1) == 0) {
                    return true;
                }
                return false;
            case 2:
                if ((i2 & 1) == 0) {
                    return true;
                }
                return false;
            case 3:
                if (i3 % 3 == 0) {
                    return true;
                }
                return false;
            case 4:
                if ((i2 + i3) % 3 == 0) {
                    return true;
                }
                return false;
            case 5:
                if ((((i3 / 3) + (i2 / 2)) & 1) == 0) {
                    return true;
                }
                return false;
            case 6:
                if ((i2 * i3) % 6 == 0) {
                    return true;
                }
                return false;
            case 7:
                if ((i2 * i3) % 6 < 3) {
                    return true;
                }
                return false;
            default:
                if (((((i2 * i3) % 3) + i2 + i3) & 1) == 0) {
                    return true;
                }
                return false;
        }
    }

    public static bu2 b() {
        ?? rt2Var = new rt2();
        rt2Var.e = Long.MIN_VALUE;
        rt2Var.f = Long.MAX_VALUE;
        return rt2Var;
    }

    public static du2 c() {
        ?? rt2Var = new rt2();
        rt2Var.d = Collections.EMPTY_SET;
        return rt2Var;
    }

    public static ju2 d() {
        return new rt2();
    }

    public static du2 e() {
        return new rt2();
    }

    public static du2 f() {
        ?? rt2Var = new rt2();
        rt2Var.d = Collections.EMPTY_SET;
        return rt2Var;
    }

    public static byte g(int i) {
        byte b = 1;
        if (i != 1) {
            b = 2;
            if (i != 2) {
                b = 3;
                if (i != 3) {
                    if (i == 4) {
                        return (byte) 4;
                    }
                    throw null;
                }
            }
        }
        return b;
    }

    public static float h(float f, float f2, float f3, float f4) {
        return (f * f2) + f3 + f4;
    }

    public static int i(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int j(int i, int i2, ArrayList arrayList) {
        return i2 - (arrayList.size() + i);
    }

    public static Bundle k(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        return bundle;
    }

    public static LinearLayout l(Activity activity, int i) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static String m(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static String n(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static StringBuilder o(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static void p() {
    }

    public static void q(float f, int i, int i2, TextView textView, String str) {
        textView.setTextSize(i, f);
        textView.setText(qf6.M0(i2, str));
    }

    public static void r(dm3 dm3Var, int i, ArrayList arrayList) {
        arrayList.add(new bm3(dm3Var, i));
    }

    public static void s(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(pl.o());
    }

    public static void t(TextView textView, int i, stb stbVar, int i2, float f) {
        uub.X(textView, i, stbVar);
        textView.setTextSize(i2, f);
        textView.setTypeface(pl.o());
    }

    public static void u(Object obj) {
        if (obj == null) {
            return;
        }
        rkc.c();
    }

    public static void v(String str, int i, c41 c41Var, int i2, int i3) {
        c41Var.Q(i2, i3, qf6.M0(i, str)).j();
    }

    public static void w(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void x(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
    }

    public static void y(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
    }

    public static void z(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
    }
}
