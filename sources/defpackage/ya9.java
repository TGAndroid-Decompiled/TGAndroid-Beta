package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class ya9 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public ya9(wya wyaVar) {
        this.a = (byte) 1;
        int M = an.M(16.0f);
        int M2 = an.M(16.0f);
        int i = ord.X5;
        krd krdVar = wyaVar.c;
        this.b = ord.a0(M, M2, ord.s(ord.u0(i, krdVar), ord.q1(0.04f, ord.u0(ord.A6, krdVar))));
        this.c = new Rect();
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        ShapeDrawable shapeDrawable = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                rect.set(getBounds());
                rect.inset(an.M(2.0f), an.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(an.M(2.0f), an.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
        }
    }

    @Override
    public final int getOpacity() {
        byte b = this.a;
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                this.b.setAlpha(i);
                return;
            default:
                this.b.setAlpha(i);
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(ColorFilter colorFilter) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    public ya9(uya uyaVar) {
        this.a = (byte) 0;
        this.b = ord.a0(an.M(16.0f), an.M(16.0f), 0);
        this.c = new Rect();
    }
}
