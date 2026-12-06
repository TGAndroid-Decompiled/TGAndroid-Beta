package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
public final class yi2 extends Drawable {
    public final nvb a;
    public final Paint b = new Paint(1);
    public final Paint c;
    public final Drawable d;
    public final RectF e;
    public final zn f;
    public final zn g;
    public final Paint h;
    private final Path i;
    public final Drawable j;
    public int k;
    public boolean l;
    public final zm m;

    public yi2(ContextThemeWrapper contextThemeWrapper, int i, nvb nvbVar) {
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new RectF();
        zn znVar = new zn(false, false, false);
        this.f = znVar;
        zn znVar2 = new zn(false, false, false);
        this.g = znVar2;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        Path path = new Path();
        this.i = path;
        this.m = new zm(new ge2(this, (byte) 6), 320L, n63.h, 0);
        bo boVar = new bo(this, (byte) 2);
        this.a = nvbVar;
        this.d = contextThemeWrapper.getResources().getDrawable(i).mutate();
        this.j = contextThemeWrapper.getResources().getDrawable(2131231943).mutate();
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        znVar.x(ul.p1("fonts/num.otf"));
        znVar.u(-16777216);
        znVar.w(ul.M(7.0f));
        znVar.setCallback(boVar);
        znVar.b = 17;
        Point point = ul.q;
        znVar.N = point.x;
        znVar2.x(ul.p1("fonts/num.otf"));
        znVar2.u(-16777216);
        znVar2.w(ul.M(7.0f));
        znVar2.setCallback(boVar);
        znVar2.b = 17;
        znVar2.N = point.x;
        RectF rectF = ul.P;
        rectF.set(ul.M(0.66f), ul.M(4.0f), ul.M(13.0f), ul.M(13.33f));
        path.addRoundRect(rectF, ul.M(2.66f), ul.M(2.66f), Path.Direction.CW);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z) {
        if (this.l == z) {
            return;
        }
        this.l = z;
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float d = this.m.d(this.l);
        zn znVar = this.f;
        float c = znVar.c() + (znVar.i() * ul.M(5.0f));
        zn znVar2 = this.g;
        float c2 = znVar2.c() + (znVar2.i() * ul.M(5.0f));
        int saveCount = canvas.getSaveCount();
        Rect bounds = getBounds();
        int i2 = (c > 0.0f ? 1 : (c == 0.0f ? 0 : -1));
        if (i2 <= 0 && c2 <= 0.0f && d <= 0.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
        }
        Rect rect = ul.Q;
        rect.set(ul.M(6.0f), ul.M(6.0f), (bounds.width() + ul.M(6.0f)) - ul.M(12.0f), (bounds.height() + ul.M(6.0f)) - ul.M(12.0f));
        rect.offset(bounds.left, bounds.top);
        Drawable drawable = this.d;
        drawable.setBounds(rect);
        canvas2.save();
        canvas2.rotate(-0.0f, bounds.centerX(), bounds.centerY());
        drawable.draw(canvas2);
        canvas2.restore();
        Paint paint = this.b;
        paint.setColor(-1);
        float width = (bounds.width() * 0.98f) + bounds.left;
        float height = (bounds.height() * 0.18f) + bounds.top;
        float height2 = (bounds.height() * 0.78f) + bounds.top;
        float M = ul.M(10.0f);
        Paint paint2 = this.c;
        RectF rectF = this.e;
        if (i2 > 0) {
            f = M;
            float f5 = f / 2.0f;
            f2 = height;
            f3 = height2;
            rectF.set(width - c, f2 - f5, width, f2 + f5);
            canvas2.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), paint2);
        } else {
            f = M;
            f2 = height;
            f3 = height2;
        }
        int i3 = (c2 > 0.0f ? 1 : (c2 == 0.0f ? 0 : -1));
        if (i3 > 0) {
            float f6 = f / 2.0f;
            i = i3;
            rectF.set(width - c2, f3 - f6, width, f3 + f6);
            canvas2.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), paint2);
        } else {
            i = i3;
        }
        float f7 = 1.0f - d;
        if (c * f7 > 0.0f) {
            paint.setAlpha((int) (znVar.i() * 255.0f * f7));
            znVar.C = (int) (znVar.i() * 255.0f * f7);
            float f8 = f / 2.0f;
            rectF.set(width - c, f2 - f8, width, f2 + f8);
            rectF.inset(ul.M(1.0f), ul.M(1.0f));
            canvas2.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), paint);
            rectF.inset(-ul.M(1.0f), -ul.M(1.0f));
            znVar.p(rectF);
            znVar.draw(canvas2);
        }
        if (d > 0.0f) {
            canvas2.save();
            int w0 = svb.w0(svb.Di, this.a);
            int i4 = this.k;
            Drawable drawable2 = this.j;
            if (i4 != w0) {
                this.k = w0;
                drawable2.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            f4 = 255.0f;
            drawable2.setBounds((bounds.right - drawable2.getIntrinsicWidth()) - ul.M(3.0f), ul.M(0.66f) + bounds.top, bounds.right - ul.M(3.0f), drawable2.getIntrinsicHeight() + ul.M(0.66f) + bounds.top);
            drawable2.setAlpha((int) (d * 255.0f));
            float T1 = ul.T1(0.8f, 1.0f, d);
            canvas2.scale(T1, T1, drawable2.getBounds().centerX(), drawable2.getBounds().centerY());
            if (d > 0.5f) {
                canvas2.save();
                canvas2.translate(drawable2.getBounds().left, drawable2.getBounds().top);
                canvas2.drawPath(this.i, this.h);
                canvas2.restore();
            }
            drawable2.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 255.0f;
        }
        if (i > 0) {
            paint.setAlpha((int) (znVar2.i() * f4));
            znVar2.C = (int) (znVar2.i() * f4);
            float f9 = f / 2.0f;
            rectF.set(width - c2, f3 - f9, width, f3 + f9);
            rectF.inset(ul.M(1.0f), ul.M(1.0f));
            canvas2.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), paint);
            rectF.inset(-ul.M(1.0f), -ul.M(1.0f));
            znVar2.p(rectF);
            znVar2.draw(canvas2);
        }
        canvas2.restoreToCount(saveCount);
    }

    @Override
    public final int getIntrinsicHeight() {
        return ul.M(12.0f) + this.d.getIntrinsicHeight();
    }

    @Override
    public final int getIntrinsicWidth() {
        return ul.M(12.0f) + this.d.getIntrinsicWidth();
    }

    @Override
    public final int getOpacity() {
        return this.d.getOpacity();
    }

    @Override
    public final void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }
}
