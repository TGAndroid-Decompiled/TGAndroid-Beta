package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
public final class w8c extends View {
    public y2c a;
    public y2c b;
    public boolean c;
    public final hn d;
    public final w2a e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final xpa r;
    public final f9c s;

    public w8c(f9c f9cVar, Context context) {
        super(context);
        this.s = f9cVar;
        this.d = new hn(this, 0L, 350L, i83.h);
        w2a V = j6c.V(285212671, 8, 8);
        this.e = V;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new xpa(f9cVar.a);
        V.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        cm.i(colorMatrix, 0.35f);
        cm.o2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        y2c y2cVar = this.a;
        if (y2cVar != null) {
            return y2cVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new y2c(spannableStringBuilder, 12.0f, null);
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        if (!z) {
            this.d.f(z2, true);
        }
        invalidate();
    }

    public final void c(CharSequence charSequence) {
        this.a = new y2c(charSequence, 14.0f, cm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        f9c f9cVar = this.s;
        v8c v8cVar = f9cVar.C0;
        xpa xpaVar = this.r;
        j6c.G1(this, v8cVar, xpaVar);
        Paint paint = this.f;
        xpaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (f9cVar.R1) {
            float f = f9cVar.s1;
            if (f > 0.0f) {
                int o = lq2.o(-16777216, (int) (f * 255.0f * f9cVar.t1));
                Paint paint2 = this.n;
                paint2.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float d = this.d.d(this.c);
        y2c y2cVar = this.a;
        if (y2cVar != null) {
            y2cVar.p = getWidth() - cm.M(14.0f);
            y2cVar.c((getWidth() - this.a.j()) / 2.0f, ((cm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (cm.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + cm.M(11.0f));
            y2c y2cVar2 = this.b;
            y2cVar2.p = getWidth() - cm.M(14.0f);
            float M = 0.0f * cm.M(24.0f);
            y2cVar2.c((getWidth() - this.b.j()) / 2.0f, cm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, j6c.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        w2a w2aVar = this.e;
        w2aVar.setBounds(0, 0, width, height2);
        w2aVar.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        w2a w2aVar = this.e;
        if (action == 0) {
            w2aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            w2aVar.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                w2aVar.setState(StateSet.NOTHING);
            }
            z = false;
        }
        if (super.onTouchEvent(motionEvent) || z) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.e && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
