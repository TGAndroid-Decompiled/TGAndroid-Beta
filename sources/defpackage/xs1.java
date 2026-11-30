package defpackage;

import java.util.ArrayList;
public final class xs1 extends gg8 {
    public final ArrayList a;
    public final boolean[] b;
    public final cv1 c;

    public xs1(cv1 cv1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = cv1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Bb(i2, arrayList, z, z2);
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final pp5 k(int i) {
        return null;
    }

    @Override
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override
    public final int D(int i, nic nicVar) {
        return i;
    }
}
