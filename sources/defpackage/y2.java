package defpackage;

import java.util.List;
import java.util.RandomAccess;
public final class y2 extends z2 implements RandomAccess {
    public final z2 a;
    public final int b;
    public final int c;

    public y2(z2 z2Var, int i, int i2) {
        this.a = z2Var;
        this.b = i;
        l4e.a(i, i2, z2Var.c());
        this.c = i2 - i;
    }

    @Override
    public final int c() {
        return this.c;
    }

    @Override
    public final Object get(int i) {
        int i2 = this.c;
        if (i >= 0 && i < i2) {
            return this.a.get(this.b + i);
        }
        xu3.e(o40.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override
    public final List subList(int i, int i2) {
        l4e.a(i, i2, this.c);
        int i3 = this.b;
        return new y2(this.a, i + i3, i3 + i2);
    }
}
