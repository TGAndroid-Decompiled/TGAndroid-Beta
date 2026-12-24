package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class xx8 extends my8 implements hg4 {
    public final fp0 d;
    public final int[] e;
    public final Drawable f;
    public final TextPaint h;
    public StaticLayout n;
    public int r;
    public int s;

    public xx8(Context context, h8c h8cVar) {
        super(h8cVar);
        this.d = new fp0(0, this, m93.h, 320L, false);
        this.e = new int[]{16842910, 16842919};
        this.f = y50.e(context, 2131232519);
        this.h = new TextPaint(l8c.J2);
        int u0 = l8c.u0(l8c.c6, h8cVar);
        if (this.b != u0) {
            l8c.G1(this.a, u0, false);
            this.b = u0;
        }
        b();
        c();
    }

    @Override
    public final void a(int i) {
        this.a.setAlpha(i);
        b();
        c();
    }

    public final void b() {
        Drawable drawable = this.f;
        drawable.setAlpha((int) ((1.0f - this.d.e) * this.c));
    }

    public final void c() {
        TextPaint textPaint = this.h;
        textPaint.setAlpha((int) ((1.0f - this.d.e) * this.c));
    }

    public final void d(boolean z, boolean z2) {
        this.d.a(z, z2);
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.a.draw(canvas);
        yx3.b(canvas, this.f, 1.0f - this.d.e);
        if (this.n != null) {
            canvas.save();
            canvas.translate(cn.M(44.0f) + bounds.left, cn.M(13.66f) + bounds.top);
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(int i) {
        if (this.s != i) {
            this.s = i;
            this.h.setColor(i);
            this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            c();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float exactCenterY = rect.exactCenterY();
        float M = cn.M(22.33f) + rect.left;
        cn.M(27.0f);
        yx3.d(this.f, M, exactCenterY, 17);
        int width = rect.width() - cn.M(56.0f);
        if (this.n != null && this.r == width) {
            return;
        }
        this.r = width;
        this.n = new StaticLayout(xo6.M0(2131746745, null), this.h, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        b();
        c();
        invalidateSelf();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
