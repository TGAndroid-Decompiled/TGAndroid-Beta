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
public final class yac extends View {
    public z4c a;
    public z4c b;
    public boolean c;
    public final io d;
    public final l4a e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final ora r;
    public final hbc s;

    public yac(hbc hbcVar, Context context) {
        super(context);
        this.s = hbcVar;
        this.d = new io(this, 0L, 350L, m93.h);
        l4a W = l8c.W(285212671, 8, 8);
        this.e = W;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new ora(hbcVar.a);
        W.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        cn.i(colorMatrix, 0.35f);
        cn.p2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        z4c z4cVar = this.a;
        if (z4cVar != null) {
            return z4cVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new z4c(spannableStringBuilder, 12.0f, null);
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        if (!z) {
            this.d.g(z2, true);
        }
        invalidate();
    }

    public final void c(CharSequence charSequence) {
        this.a = new z4c(charSequence, 14.0f, cn.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        hbc hbcVar = this.s;
        xac xacVar = hbcVar.C0;
        ora oraVar = this.r;
        l8c.H1(this, xacVar, oraVar);
        Paint paint = this.f;
        oraVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (hbcVar.R1) {
            float f = hbcVar.s1;
            if (f > 0.0f) {
                int p = or2.p(-16777216, (int) (f * 255.0f * hbcVar.t1));
                Paint paint2 = this.n;
                paint2.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float e = this.d.e(this.c);
        z4c z4cVar = this.a;
        if (z4cVar != null) {
            z4cVar.p = getWidth() - cn.M(14.0f);
            z4cVar.c((getWidth() - this.a.j()) / 2.0f, ((cn.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (cn.M(7.0f) * e), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(e, e, getWidth() / 2.0f, (getHeight() / 2.0f) + cn.M(11.0f));
            z4c z4cVar2 = this.b;
            z4cVar2.p = getWidth() - cn.M(14.0f);
            float M = 0.0f * cn.M(24.0f);
            z4cVar2.c((getWidth() - this.b.j()) / 2.0f, cn.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, l8c.q1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        l4a l4aVar = this.e;
        l4aVar.setBounds(0, 0, width, height2);
        l4aVar.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        l4a l4aVar = this.e;
        if (action == 0) {
            l4aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            l4aVar.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                l4aVar.setState(StateSet.NOTHING);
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
