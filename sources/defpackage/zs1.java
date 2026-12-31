package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
public final class zs1 extends ei8 {
    public final Bitmap a;
    public final ArrayList b;
    public final wu1 c;

    public zs1(wu1 wu1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = wu1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        this.c.L((ds6) this.b.get(0), bmfVar, z, i2, z2, 0L);
    }

    @Override
    public final vq5 k(int i) {
        return new vq5(this.a, null, 0);
    }
}
