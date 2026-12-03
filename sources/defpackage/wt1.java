package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class wt1 extends bi8 {
    public final Bitmap a;
    public final ArrayList b;
    public final cw1 c;

    public wt1(cw1 cw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = cw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((ms6) this.b.get(0), pkcVar, z, i2, z2, 0L);
    }

    @Override
    public final hr5 k(int i) {
        return new hr5(this.a, null, 0);
    }
}
