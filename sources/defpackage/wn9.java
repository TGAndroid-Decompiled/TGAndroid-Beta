package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class wn9 extends Drawable {
    public final Context a;
    public final Drawable b;
    public Drawable c;
    public int d;
    public int e;
    public Drawable f;
    public boolean g;

    public wn9(Context context, int i) {
        Drawable e = f10.e(context, i);
        this.d = svb.d6;
        this.g = true;
        this.a = context;
        this.b = e;
    }

    public final void a(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int centerX = bounds.centerX();
        int centerY = bounds.centerY();
        Drawable drawable = this.b;
        drawable.setBounds(iq1.A(2, centerX, drawable), iq1.z(2, centerY, drawable), iq1.x(2, centerX, drawable), iq1.k(2, centerY, drawable));
        drawable.draw(canvas);
        if (this.g) {
            int M = ul.M(9.0f) + centerX;
            int M2 = ul.M(9.0f) + centerY;
            int x0 = svb.x0(null, this.d, false);
            Drawable drawable2 = this.c;
            Context context = this.a;
            if (drawable2 == null) {
                Drawable e = f10.e(context, 2131232781);
                this.c = e;
                this.e = x0;
                e.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            }
            if (x0 != this.e) {
                Drawable drawable3 = this.c;
                this.e = x0;
                drawable3.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            }
            if (this.f == null) {
                this.f = f10.e(context, 2131232780);
            }
            this.c.setBounds(M - ul.M(9.0f), M2 - ul.M(9.0f), ul.M(9.0f) + M, ul.M(9.0f) + M2);
            this.c.draw(canvas);
            this.f.setBounds(M - ul.M(9.0f), M2 - ul.M(9.0f), ul.M(9.0f) + M, ul.M(9.0f) + M2);
            this.f.draw(canvas);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return Math.max(ul.M(38.0f), this.b.getIntrinsicHeight());
    }

    @Override
    public final int getIntrinsicWidth() {
        return Math.max(ul.M(38.0f), this.b.getIntrinsicWidth());
    }

    @Override
    public final int getOpacity() {
        return this.b.getOpacity();
    }

    @Override
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }
}
