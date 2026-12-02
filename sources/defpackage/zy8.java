package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public final class zy8 extends zv3 {
    public final sl f2;
    public int g2;
    public final tn h2;
    public final oz8 i2;

    public zy8(oz8 oz8Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.i2 = oz8Var;
        this.f2 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.h2 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.setCallback(this);
        tnVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.g2 < 0) {
            i = xtb.p7;
        } else {
            i = xtb.P5;
        }
        int a = this.f2.a(xtb.v0(i, this.i2.f), false);
        tn tnVar = this.h2;
        tnVar.u(a);
        tnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        tnVar.draw(canvas);
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        tn tnVar = this.h2;
        if (tnVar != null) {
            this.g2 = 12 - charSequence.length();
            tnVar.a();
            if (this.g2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.g2);
            }
            tnVar.t(valueOf, true, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.h2 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
