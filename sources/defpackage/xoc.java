package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
public final class xoc extends View {
    public ShapeDrawable a;
    public Drawable b;
    public StaticLayout c;
    public TextPaint d;
    public long e;
    public float f;
    public float h;
    public boolean n;
    public int r;

    public final void a(boolean z) {
        this.n = z;
        invalidate();
    }

    public final void b() {
        int i;
        Drawable drawable = this.b;
        this.d.setColor(jwb.x0(null, jwb.gg, false));
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            i = jwb.hg;
            jwb.C1(jwb.x0(null, i, false), shapeDrawable);
        } else {
            int M = am.M(5.0f);
            i = jwb.hg;
            this.a = jwb.b0(M, jwb.x0(null, i, false));
        }
        int x0 = jwb.x0(null, i, false);
        if (x0 == this.r && drawable.getColorFilter() != null) {
            return;
        }
        this.r = x0;
        drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        Drawable drawable = this.b;
        if (this.c != null) {
            boolean z = this.n;
            float f2 = this.h;
            if (z) {
                if (f2 != 1.0f) {
                    float f3 = f2 + 0.12f;
                    this.h = f3;
                    if (f3 > 1.0f) {
                        this.h = 1.0f;
                    }
                    invalidate();
                }
            } else {
                if (f2 != 0.0f) {
                    float f4 = f2 - 0.12f;
                    this.h = f4;
                    if (f4 < 0.0f) {
                        this.h = 0.0f;
                    }
                    invalidate();
                }
                if (this.h == 0.0f) {
                    return;
                }
            }
            float f5 = this.h;
            if (f5 > 0.5f) {
                f = 1.0f;
            } else {
                f = f5 / 0.5f;
            }
            int i = (int) (f * 255.0f);
            canvas.save();
            float f6 = this.h;
            canvas.scale(f6, f6, this.f, getMeasuredHeight());
            canvas.translate(this.f - (this.c.getWidth() / 2.0f), 0.0f);
            this.a.setBounds(-am.M(8.0f), 0, am.M(8.0f) + this.c.getWidth(), (int) (am.O(4.0f) + this.c.getHeight()));
            drawable.setBounds(kq1.A(2, this.c.getWidth() / 2, drawable), (int) (am.O(4.0f) + this.c.getHeight()), kq1.x(2, this.c.getWidth() / 2, drawable), drawable.getIntrinsicHeight() + ((int) (am.O(4.0f) + this.c.getHeight())));
            drawable.setAlpha(i);
            this.a.setAlpha(i);
            this.d.setAlpha(i);
            drawable.draw(canvas);
            this.a.draw(canvas);
            canvas.translate(0.0f, am.O(1.0f));
            this.c.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b.getIntrinsicHeight() + am.M(4.0f) + this.c.getHeight(), 1073741824));
    }

    public void setCx(float f) {
        this.f = f;
        invalidate();
    }

    public void setTime(int i) {
        long j = i;
        if (j != this.e) {
            this.e = j;
            String h0 = am.h0(i, false, false);
            TextPaint textPaint = this.d;
            this.c = new StaticLayout(h0, textPaint, (int) textPaint.measureText(h0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        }
    }
}
