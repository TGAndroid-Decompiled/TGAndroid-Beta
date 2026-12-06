package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class y6f {
    public static m0a a;
    public static m0a b;
    public static m0a c;

    public static m0a a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && j21.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? l0aVar = new l0a();
            a = l0aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            l0aVar.b = z;
            l0aVar.a = z;
            l0aVar.c = 104857600L;
            l0aVar.e("user", sharedPreferences);
            ?? l0aVar2 = new l0a();
            b = l0aVar2;
            m0a m0aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            m0aVar.b = z2;
            l0aVar2.a = z2;
            l0aVar2.c = 104857600L;
            l0aVar2.e("groups", sharedPreferences);
            ?? l0aVar3 = new l0a();
            c = l0aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            l0aVar3.b = z3;
            l0aVar3.a = z3;
            l0aVar3.c = 104857600L;
            l0aVar3.e("channels", sharedPreferences);
        } else {
            a = m0a.d("user", sharedPreferences);
            b = m0a.d("groups", sharedPreferences);
            c = m0a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? l0aVar = new l0a();
            l0aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            l0aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            l0aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            l0aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = l0aVar.d;
            if (j != 0) {
                longSparseArray.put(j, l0aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.of4 r8, defpackage.k97 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y6f.d(int, of4, k97, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            k0a k0aVar = (k0a) longSparseArray.valueAt(i);
            edit.putLong(iq1.p(i, "_dialog_id"), k0aVar.d);
            edit.putBoolean(i + "_photo", k0aVar.a);
            edit.putBoolean(i + "_video", k0aVar.b);
            edit.putLong(i + "_limitVideo", k0aVar.c);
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
