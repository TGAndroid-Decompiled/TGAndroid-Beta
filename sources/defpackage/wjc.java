package defpackage;

import android.graphics.drawable.Drawable;
public final class wjc extends jn2 {
    public final xjc E;

    public wjc(xjc xjcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = xjcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        xjc xjcVar = this.E;
        boolean z = xjcVar.d;
        float f = xjcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
