package defpackage;

import android.graphics.drawable.Drawable;
public final class zlc extends po2 {
    public final amc E;

    public zlc(amc amcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = amcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        amc amcVar = this.E;
        boolean z = amcVar.d;
        float f = amcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
