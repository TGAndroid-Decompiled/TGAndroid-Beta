package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class zj7 extends ew5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public zj7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return ew5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final zj7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zj7 zj7Var = (zj7) arrayList.get(i2);
            if (zj7Var.b == i) {
                return zj7Var;
            }
        }
        return null;
    }

    public final ak7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ak7 ak7Var = (ak7) arrayList.get(i2);
            if (ak7Var.b == i) {
                return ak7Var;
            }
        }
        return null;
    }
}
