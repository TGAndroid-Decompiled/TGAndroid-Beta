package defpackage;

import android.graphics.drawable.Drawable;
public final class wnc extends uo2 {
    public final xnc E;

    public wnc(xnc xncVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = xncVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        xnc xncVar = this.E;
        boolean z = xncVar.d;
        float f = xncVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
