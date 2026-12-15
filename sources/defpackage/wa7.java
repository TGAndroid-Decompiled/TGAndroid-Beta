package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class wa7 {
    public long a;
    public boolean b;
    public boolean c;
    public bb7 h;
    public boolean i;
    public boolean j;
    public final va7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final uo6 g = new uo6();
    public int k = -1;
    public int l = 800;

    public wa7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa7.a():void");
    }

    public final bb7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            bb7 bb7Var = (bb7) arrayList.get(i2);
            ta7 ta7Var = (ta7) hashMap.get(bb7Var);
            if (ta7Var != null && (ta7Var.l & i) == i) {
                return bb7Var;
            }
        }
        return null;
    }

    public final bb7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final ta7 d(bb7 bb7Var) {
        if (bb7Var == null) {
            return null;
        }
        ta7 ta7Var = (ta7) this.f.get(bb7Var);
        if (ta7Var == null) {
            return (ta7) this.g.f(bb7Var.f1());
        }
        return ta7Var;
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
