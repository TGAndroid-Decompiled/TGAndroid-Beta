package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class z4f {
    public static ty9 a;
    public static ty9 b;
    public static ty9 c;

    public static ty9 a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && d21.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? sy9Var = new sy9();
            a = sy9Var;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            sy9Var.b = z;
            sy9Var.a = z;
            sy9Var.c = 104857600L;
            sy9Var.e("user", sharedPreferences);
            ?? sy9Var2 = new sy9();
            b = sy9Var2;
            ty9 ty9Var = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ty9Var.b = z2;
            sy9Var2.a = z2;
            sy9Var2.c = 104857600L;
            sy9Var2.e("groups", sharedPreferences);
            ?? sy9Var3 = new sy9();
            c = sy9Var3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            sy9Var3.b = z3;
            sy9Var3.a = z3;
            sy9Var3.c = 104857600L;
            sy9Var3.e("channels", sharedPreferences);
        } else {
            a = ty9.d("user", sharedPreferences);
            b = ty9.d("groups", sharedPreferences);
            c = ty9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? sy9Var = new sy9();
            sy9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            sy9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            sy9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            sy9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = sy9Var.d;
            if (j != 0) {
                longSparseArray.put(j, sy9Var);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.ze4 r8, defpackage.s87 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z4f.d(int, ze4, s87, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            ry9 ry9Var = (ry9) longSparseArray.valueAt(i);
            edit.putLong(cq1.n(i, "_dialog_id"), ry9Var.d);
            edit.putBoolean(i + "_photo", ry9Var.a);
            edit.putBoolean(i + "_video", ry9Var.b);
            edit.putLong(i + "_limitVideo", ry9Var.c);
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
