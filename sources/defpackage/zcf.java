package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class zcf {
    public static d4a a;
    public static d4a b;
    public static d4a c;

    public static d4a a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && l21.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? c4aVar = new c4a();
            a = c4aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            c4aVar.b = z;
            c4aVar.a = z;
            c4aVar.c = 104857600L;
            c4aVar.e("user", sharedPreferences);
            ?? c4aVar2 = new c4a();
            b = c4aVar2;
            d4a d4aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            d4aVar.b = z2;
            c4aVar2.a = z2;
            c4aVar2.c = 104857600L;
            c4aVar2.e("groups", sharedPreferences);
            ?? c4aVar3 = new c4a();
            c = c4aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            c4aVar3.b = z3;
            c4aVar3.a = z3;
            c4aVar3.c = 104857600L;
            c4aVar3.e("channels", sharedPreferences);
        } else {
            a = d4a.d("user", sharedPreferences);
            b = d4a.d("groups", sharedPreferences);
            c = d4a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? c4aVar = new c4a();
            c4aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            c4aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            c4aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            c4aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = c4aVar.d;
            if (j != 0) {
                longSparseArray.put(j, c4aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.fg4 r8, defpackage.fc7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zcf.d(int, fg4, fc7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            b4a b4aVar = (b4a) longSparseArray.valueAt(i);
            edit.putLong(xr1.q(i, "_dialog_id"), b4aVar.d);
            edit.putBoolean(i + "_photo", b4aVar.a);
            edit.putBoolean(i + "_video", b4aVar.b);
            edit.putLong(i + "_limitVideo", b4aVar.c);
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
