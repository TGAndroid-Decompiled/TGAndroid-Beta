package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class ws1 extends gg8 {
    public final Bitmap a;
    public final ArrayList b;
    public final cv1 c;

    public ws1(cv1 cv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = cv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        this.c.F((uq6) this.b.get(0), nicVar, z, i2, z2, 0L);
    }

    @Override
    public final pp5 k(int i) {
        return new pp5(this.a, null, 0);
    }
}
