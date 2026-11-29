package defpackage;

import android.graphics.drawable.Drawable;
public final class zic extends go2 {
    public final ajc E;

    public zic(ajc ajcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = ajcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        ajc ajcVar = this.E;
        boolean z = ajcVar.d;
        float f = ajcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
