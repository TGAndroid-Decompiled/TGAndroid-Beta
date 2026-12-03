package defpackage;

import android.graphics.drawable.Drawable;
public final class ylc extends po2 {
    public final zlc E;

    public ylc(zlc zlcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = zlcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        zlc zlcVar = this.E;
        boolean z = zlcVar.d;
        float f = zlcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
