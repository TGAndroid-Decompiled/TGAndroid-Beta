package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
public final class yy8 extends Drawable {
    public final byte a;
    public final ShapeDrawable b;
    public final Rect c;

    public yy8(ula ulaVar) {
        this.a = (byte) 1;
        int M = pl.M(16.0f);
        int M2 = pl.M(16.0f);
        int i = wtb.d6;
        stb stbVar = ulaVar.c;
        this.b = wtb.c0(M, M2, wtb.v(wtb.v0(i, stbVar), wtb.p1(0.04f, wtb.v0(wtb.G6, stbVar))));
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
                rect.inset(pl.M(2.0f), pl.M(8.0f));
                shapeDrawable.setBounds(rect);
                shapeDrawable.draw(canvas);
                return;
            default:
                rect.set(getBounds());
                rect.inset(pl.M(2.0f), pl.M(8.0f));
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

    public yy8(sla slaVar) {
        this.a = (byte) 0;
        this.b = wtb.c0(pl.M(16.0f), pl.M(16.0f), 0);
        this.c = new Rect();
    }
}
