package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class ywh {
    public static o1a a;
    public static o1a b;
    public static o1a c;

    public static o1a a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && y21.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? n1aVar = new n1a();
            a = n1aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            n1aVar.b = z;
            n1aVar.a = z;
            n1aVar.c = 104857600L;
            n1aVar.e("user", sharedPreferences);
            ?? n1aVar2 = new n1a();
            b = n1aVar2;
            o1a o1aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            o1aVar.b = z2;
            n1aVar2.a = z2;
            n1aVar2.c = 104857600L;
            n1aVar2.e("groups", sharedPreferences);
            ?? n1aVar3 = new n1a();
            c = n1aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            n1aVar3.b = z3;
            n1aVar3.a = z3;
            n1aVar3.c = 104857600L;
            n1aVar3.e("channels", sharedPreferences);
        } else {
            a = o1a.d("user", sharedPreferences);
            b = o1a.d("groups", sharedPreferences);
            c = o1a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? n1aVar = new n1a();
            n1aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            n1aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            n1aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            n1aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = n1aVar.d;
            if (j != 0) {
                longSparseArray.put(j, n1aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.ah4 r8, defpackage.xa7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ywh.d(int, ah4, xa7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            m1a m1aVar = (m1a) longSparseArray.valueAt(i);
            edit.putLong(mq1.o(i, "_dialog_id"), m1aVar.d);
            edit.putBoolean(i + "_photo", m1aVar.a);
            edit.putBoolean(i + "_video", m1aVar.b);
            edit.putLong(i + "_limitVideo", m1aVar.c);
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
