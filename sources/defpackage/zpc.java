package defpackage;

import android.graphics.drawable.Drawable;
public final class zpc extends lp2 {
    public final aqc E;

    public zpc(aqc aqcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = aqcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        aqc aqcVar = this.E;
        boolean z = aqcVar.d;
        float f = aqcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
