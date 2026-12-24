package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class xmf {
    public static mba a;
    public static mba b;
    public static mba c;

    public static mba a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && g41.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? lbaVar = new lba();
            a = lbaVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            lbaVar.b = z;
            lbaVar.a = z;
            lbaVar.c = 104857600L;
            lbaVar.e("user", sharedPreferences);
            ?? lbaVar2 = new lba();
            b = lbaVar2;
            mba mbaVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            mbaVar.b = z2;
            lbaVar2.a = z2;
            lbaVar2.c = 104857600L;
            lbaVar2.e("groups", sharedPreferences);
            ?? lbaVar3 = new lba();
            c = lbaVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            lbaVar3.b = z3;
            lbaVar3.a = z3;
            lbaVar3.c = 104857600L;
            lbaVar3.e("channels", sharedPreferences);
        } else {
            a = mba.d("user", sharedPreferences);
            b = mba.d("groups", sharedPreferences);
            c = mba.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? lbaVar = new lba();
            lbaVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            lbaVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            lbaVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            lbaVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = lbaVar.d;
            if (j != 0) {
                longSparseArray.put(j, lbaVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.al4 r8, defpackage.fi7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xmf.d(int, al4, fi7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            kba kbaVar = (kba) longSparseArray.valueAt(i);
            edit.putLong(ds1.o(i, "_dialog_id"), kbaVar.d);
            edit.putBoolean(i + "_photo", kbaVar.a);
            edit.putBoolean(i + "_video", kbaVar.b);
            edit.putLong(i + "_limitVideo", kbaVar.c);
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
