package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.LongSparseArray;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
public final class zq0 extends ug0 {
    public static volatile zq0[] f = new zq0[4];
    public final mhd a;
    public final mhd b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public zq0(int i) {
        super(i);
        this.a = new mhd((byte) 12);
        this.b = new mhd((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static zq0 b(int i) {
        zq0 zq0Var;
        zq0 zq0Var2 = f[i];
        if (zq0Var2 == null) {
            synchronized (zq0.class) {
                zq0Var = f[i];
                if (zq0Var == null) {
                    zq0[] zq0VarArr = f;
                    zq0 zq0Var3 = new zq0(i);
                    zq0VarArr[i] = zq0Var3;
                    zq0Var = zq0Var3;
                }
            }
            return zq0Var;
        }
        return zq0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return ijc.w(qh7.s1(i).X1(Long.valueOf(j)));
        }
        qh7.s1(i).M0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLObject r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq0.a(org.telegram.tgnet.TLObject, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray x = this.a.x(j, i);
        if (x != null && x.size() > 0) {
            int size = x.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((uq0) x.valueAt(i2)).e) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e(long j, long j2) {
        return this.e.getBoolean(j + "_" + j2, false);
    }

    public final void f(long j, int i, long j2) {
        long j3 = i;
        uq0 uq0Var = (uq0) this.a.J(j, j3, j2);
        if (uq0Var == null) {
            return;
        }
        getNotificationCenter().k(yt7.Q5, new vq0(j, uq0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<zj7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (zj7 zj7Var : list) {
                zj7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        mhd mhdVar;
        long j3 = i;
        mhd mhdVar2 = this.a;
        long j4 = j;
        LongSparseArray x = mhdVar2.x(j4, j3);
        if (x != null) {
            int size = x.size();
            int i2 = 0;
            while (i2 < size) {
                uq0 uq0Var = (uq0) x.valueAt(i2);
                if (uq0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(yt7.Q5, new vq0(j4, uq0Var.b, j5));
                    mhdVar = mhdVar2;
                    mhdVar.J(j, j5, uq0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    mhdVar = mhdVar2;
                }
                i2++;
                j4 = j;
                mhdVar2 = mhdVar;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
