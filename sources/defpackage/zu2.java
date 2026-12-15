package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteDatabase;
public abstract class zu2 {
    public static float A(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) / f3);
    }

    public static float B(float f, float f2, float f3, float f4) {
        return Math.max(f4, (f - f2) / f3);
    }

    public static void C(ju3 ju3Var, ju3 ju3Var2) {
        if (ju3Var != ju3Var2) {
            if (ju3Var2 != null) {
                ju3Var2.d(null);
            }
            if (ju3Var != null) {
                ju3Var.c(null);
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

    public static wu2 b() {
        return new lu2();
    }

    public static dv2 c() {
        return new lu2();
    }

    public static wu2 d() {
        ?? lu2Var = new lu2();
        lu2Var.d = Collections.EMPTY_SET;
        return lu2Var;
    }

    public static byte e(int i) {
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

    public static float f(float f, float f2, float f3, float f4) {
        return (f * f2) + f3 + f4;
    }

    public static float g(float f, float f2, float f3, float f4, float f5) {
        return Math.max(f5, Math.min(f4, (f - f2) / f3));
    }

    public static int h(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int i(int i, int i2, ArrayList arrayList) {
        return i2 - (arrayList.size() + i);
    }

    public static Bundle j(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        return bundle;
    }

    public static LinearLayout k(Activity activity, int i) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static String l(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static String m(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static StringBuilder n(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static void o() {
    }

    public static void p(float f, int i, int i2, TextView textView, String str) {
        textView.setTextSize(i, f);
        textView.setText(ki6.M0(i2, str));
    }

    public static void q(ym3 ym3Var, int i, ArrayList arrayList) {
        arrayList.add(new wm3(ym3Var, i));
    }

    public static void r(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(bm.o());
    }

    public static void s(TextView textView, int i, cyb cybVar, int i2, float f) {
        izb.X(textView, i, cybVar);
        textView.setTextSize(i2, f);
        textView.setTypeface(bm.o());
    }

    public static void t(Object obj) {
        if (obj == null) {
            return;
        }
        rfc.e();
    }

    public static void u(String str, int i, m41 m41Var, int i2, int i3) {
        m41Var.Q(i2, i3, ki6.M0(i, str)).j();
    }

    public static void v(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void w(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
    }

    public static void x(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
    }

    public static void y(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
    }

    public static void z(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
        sQLiteDatabase.executeFast(str4).stepThis().dispose();
    }
}
