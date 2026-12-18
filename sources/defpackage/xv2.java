package defpackage;

import android.os.Bundle;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import org.telegram.SQLite.SQLiteDatabase;
public abstract class xv2 {
    public static void A(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
        sQLiteDatabase.executeFast(str4).stepThis().dispose();
    }

    public static float B(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) / f3);
    }

    public static float C(float f, float f2, float f3, float f4) {
        return Math.max(f4, (f - f2) / f3);
    }

    public static void D(xw3 xw3Var, xw3 xw3Var2) {
        if (xw3Var != xw3Var2) {
            if (xw3Var2 != null) {
                xw3Var2.d(null);
            }
            if (xw3Var != null) {
                xw3Var.c(null);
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

    public static yv2 b() {
        ?? rv2Var = new rv2();
        rv2Var.f = Integer.MIN_VALUE;
        rv2Var.g = Integer.MAX_VALUE;
        return rv2Var;
    }

    public static bw2 c() {
        ?? rv2Var = new rv2();
        rv2Var.e = Long.MIN_VALUE;
        rv2Var.f = Long.MAX_VALUE;
        return rv2Var;
    }

    public static dw2 d() {
        ?? rv2Var = new rv2();
        rv2Var.d = Collections.EMPTY_SET;
        return rv2Var;
    }

    public static jw2 e() {
        return new rv2();
    }

    public static dw2 f() {
        return new rv2();
    }

    public static dw2 g() {
        ?? rv2Var = new rv2();
        rv2Var.d = Collections.EMPTY_SET;
        return rv2Var;
    }

    public static byte h(int i) {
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

    public static float i(float f, float f2, float f3, float f4) {
        return (f * f2) + f3 + f4;
    }

    public static float j(float f, float f2, float f3, float f4, float f5) {
        return Math.max(f5, Math.min(f4, (f - f2) / f3));
    }

    public static int k(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int l(int i, int i2, ArrayList arrayList) {
        return i2 - (arrayList.size() + i);
    }

    public static Bundle m(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        return bundle;
    }

    public static String n(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static String o(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static StringBuilder p(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static void q(float f, int i, int i2, TextView textView, String str) {
        textView.setTextSize(i, f);
        textView.setText(on6.M0(i2, str));
    }

    public static void r(mp3 mp3Var, int i, ArrayList arrayList) {
        arrayList.add(new kp3(mp3Var, i));
    }

    public static void s(m04 m04Var) {
        if (m04Var instanceof AutoCloseable) {
            m04Var.close();
        } else if (!(m04Var instanceof ExecutorService)) {
            ce8.d();
        } else {
            throw null;
        }
    }

    public static void t(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(cm.o());
    }

    public static void u(Object obj) {
        if (obj == null) {
            return;
        }
        nhc.g();
    }

    public static void v(String str, int i, d51 d51Var, int i2, int i3) {
        d51Var.Q(i2, i3, on6.M0(i, str)).j();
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
