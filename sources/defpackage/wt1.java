package defpackage;

import java.util.ArrayList;
public final class wt1 extends ai8 {
    public final ArrayList a;
    public final boolean[] b;
    public final bw1 c;

    public wt1(bw1 bw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = bw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Cb(i2, arrayList, z, z2);
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final fr5 k(int i) {
        return null;
    }

    @Override
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override
    public final int D(int i, okc okcVar) {
        return i;
    }
}
