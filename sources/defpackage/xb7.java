package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
public final class xb7 {
    public long a;
    public boolean b;
    public boolean c;
    public dc7 h;
    public boolean i;
    public boolean j;
    public final wb7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final sp6 g = new sp6();
    public int k = -1;
    public int l = 800;

    public xb7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public static int d() {
        int i = nm.q.x;
        if (!nm.E && nm.S1()) {
            if (!nm.R1() || a.b.getResources().getConfiguration().orientation == 2) {
                return i - nm.o1(i, 0, 0);
            }
            return i;
        }
        return i;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb7.a():void");
    }

    public final dc7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            dc7 dc7Var = (dc7) arrayList.get(i2);
            ub7 ub7Var = (ub7) hashMap.get(dc7Var);
            if (ub7Var != null && (ub7Var.l & i) == i) {
                return dc7Var;
            }
        }
        return null;
    }

    public final dc7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final ub7 e(dc7 dc7Var) {
        if (dc7Var == null) {
            return null;
        }
        ub7 ub7Var = (ub7) this.f.get(dc7Var);
        if (ub7Var == null) {
            return (ub7) this.g.f(dc7Var.j1());
        }
        return ub7Var;
    }

    public final float f(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return this.l / f;
    }
}
