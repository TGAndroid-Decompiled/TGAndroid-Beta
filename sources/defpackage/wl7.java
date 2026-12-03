package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class wl7 extends ey5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public wl7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override
    public final String toString() {
        return ey5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final wl7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            wl7 wl7Var = (wl7) arrayList.get(i2);
            if (wl7Var.b == i) {
                return wl7Var;
            }
        }
        return null;
    }

    public final xl7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            xl7 xl7Var = (xl7) arrayList.get(i2);
            if (xl7Var.b == i) {
                return xl7Var;
            }
        }
        return null;
    }
}
