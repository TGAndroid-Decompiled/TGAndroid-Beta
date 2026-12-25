package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class zu7 extends g76 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public zu7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return g76.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final zu7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zu7 zu7Var = (zu7) arrayList.get(i2);
            if (zu7Var.b == i) {
                return zu7Var;
            }
        }
        return null;
    }

    public final av7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            av7 av7Var = (av7) arrayList.get(i2);
            if (av7Var.b == i) {
                return av7Var;
            }
        }
        return null;
    }
}
