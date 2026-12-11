package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class x97 {
    public long a;
    public boolean b;
    public boolean c;
    public ca7 h;
    public boolean i;
    public boolean j;
    public final w97 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final vn6 g = new vn6();
    public int k = -1;
    public int l = 800;

    public x97() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x97.a():void");
    }

    public final ca7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ca7 ca7Var = (ca7) arrayList.get(i2);
            u97 u97Var = (u97) hashMap.get(ca7Var);
            if (u97Var != null && (u97Var.l & i) == i) {
                return ca7Var;
            }
        }
        return null;
    }

    public final ca7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final u97 d(ca7 ca7Var) {
        if (ca7Var == null) {
            return null;
        }
        u97 u97Var = (u97) this.f.get(ca7Var);
        if (u97Var == null) {
            return (u97) this.g.f(ca7Var.f1());
        }
        return u97Var;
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
