package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class ya7 {
    public long a;
    public boolean b;
    public boolean c;
    public db7 h;
    public boolean i;
    public boolean j;
    public final xa7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final wo6 g = new wo6();
    public int k = -1;
    public int l = 800;

    public ya7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya7.a():void");
    }

    public final db7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            db7 db7Var = (db7) arrayList.get(i2);
            va7 va7Var = (va7) hashMap.get(db7Var);
            if (va7Var != null && (va7Var.l & i) == i) {
                return db7Var;
            }
        }
        return null;
    }

    public final db7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final va7 d(db7 db7Var) {
        if (db7Var == null) {
            return null;
        }
        va7 va7Var = (va7) this.f.get(db7Var);
        if (va7Var == null) {
            return (va7) this.g.f(db7Var.f1());
        }
        return va7Var;
    }

    public final float e(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return this.l / f;
    }
}
