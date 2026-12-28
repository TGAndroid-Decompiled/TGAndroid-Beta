package defpackage;

import java.util.ArrayList;
public final class wt1 extends hl8 {
    public final ArrayList a;
    public final boolean[] b;
    public final yv1 c;

    public wt1(yv1 yv1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = yv1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Nb(i2, arrayList, z, z2);
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final au5 k(int i) {
        return null;
    }

    @Override
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override
    public final int D(int i, daf dafVar) {
        return i;
    }
}
