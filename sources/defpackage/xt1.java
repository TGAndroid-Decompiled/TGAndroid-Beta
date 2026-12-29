package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class xt1 extends zm8 {
    public final Bitmap a;
    public final ArrayList b;
    public final yv1 c;

    public xt1(yv1 yv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = yv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        this.c.M((bw6) this.b.get(0), ydfVar, z, i2, z2, 0L);
    }

    @Override
    public final cu5 k(int i) {
        return new cu5(this.a, null, 0);
    }
}
