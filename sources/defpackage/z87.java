package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class z87 {
    public long a;
    public boolean b;
    public boolean c;
    public e97 h;
    public boolean i;
    public boolean j;
    public final y87 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final lm6 g = new lm6();
    public int k = -1;
    public int l = 800;

    public z87() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z87.a():void");
    }

    public final e97 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            e97 e97Var = (e97) arrayList.get(i2);
            w87 w87Var = (w87) hashMap.get(e97Var);
            if (w87Var != null && (w87Var.l & i) == i) {
                return e97Var;
            }
        }
        return null;
    }

    public final e97 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final w87 d(e97 e97Var) {
        if (e97Var == null) {
            return null;
        }
        w87 w87Var = (w87) this.f.get(e97Var);
        if (w87Var == null) {
            return (w87) this.g.f(e97Var.f1());
        }
        return w87Var;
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
