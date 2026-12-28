package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public abstract class xp8 extends Drawable {
    public final wu9 a;
    public int b;
    public int c = 255;

    public xp8(wie wieVar) {
        int u0 = aje.u0(aje.c6, wieVar);
        this.b = u0;
        this.a = aje.W(u0, 0, 0);
    }

    public abstract void a(int i);

    @Override
    public final int getAlpha() {
        return this.c;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a.setBounds(rect);
    }

    @Override
    public final void setAlpha(int i) {
        if (this.c != i) {
            this.c = i;
            a(i);
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
