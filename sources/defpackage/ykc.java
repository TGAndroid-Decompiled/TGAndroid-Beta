package defpackage;

import android.graphics.drawable.Drawable;
public final class ykc extends co2 {
    public final zkc E;

    public ykc(zkc zkcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = zkcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        zkc zkcVar = this.E;
        boolean z = zkcVar.d;
        float f = zkcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
