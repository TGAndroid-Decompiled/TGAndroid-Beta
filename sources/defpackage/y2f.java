package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class y2f {
    public static bx9 a;
    public static bx9 b;
    public static bx9 c;

    public static bx9 a(int i) {
        if (i == 1) {
            return a;
        }
        if (i == 2) {
            return b;
        }
        if (i == 4) {
            return c;
        }
        return null;
    }

    public static void b(SharedPreferences sharedPreferences) {
        int i;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (sharedPreferences.getBoolean("save_gallery", false) && g11.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? ax9Var = new ax9();
            a = ax9Var;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            ax9Var.b = z;
            ax9Var.a = z;
            ax9Var.c = 104857600L;
            ax9Var.e("user", sharedPreferences);
            ?? ax9Var2 = new ax9();
            b = ax9Var2;
            bx9 bx9Var = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            bx9Var.b = z2;
            ax9Var2.a = z2;
            ax9Var2.c = 104857600L;
            ax9Var2.e("groups", sharedPreferences);
            ?? ax9Var3 = new ax9();
            c = ax9Var3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            ax9Var3.b = z3;
            ax9Var3.a = z3;
            ax9Var3.c = 104857600L;
            ax9Var3.e("channels", sharedPreferences);
        } else {
            a = bx9.d("user", sharedPreferences);
            b = bx9.d("groups", sharedPreferences);
            c = bx9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? ax9Var = new ax9();
            ax9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            ax9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            ax9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            ax9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = ax9Var.d;
            if (j != 0) {
                longSparseArray.put(j, ax9Var);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.jd4 r8, defpackage.a77 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2f.d(int, jd4, a77, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            zw9 zw9Var = (zw9) longSparseArray.valueAt(i);
            edit.putLong(dp1.n(i, "_dialog_id"), zw9Var.d);
            edit.putBoolean(i + "_photo", zw9Var.a);
            edit.putBoolean(i + "_video", zw9Var.b);
            edit.putLong(i + "_limitVideo", zw9Var.c);
        }
        edit.apply();
    }

    public static void f(int i) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (i == 1) {
            a.e("user", sharedPreferences);
        } else if (i == 2) {
            b.e("groups", sharedPreferences);
        } else if (i == 4) {
            c.e("channels", sharedPreferences);
        }
    }
}
