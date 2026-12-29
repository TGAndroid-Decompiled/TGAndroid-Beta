package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
public final class y4b extends View {
    public final x4b a;
    public float b;
    public float c;
    public Drawable d;

    public y4b(int i, ule uleVar, Context context) {
        super(context);
        x4b x4bVar = new x4b(i, uleVar, this);
        this.a = x4bVar;
        x4bVar.y.setCallback(this);
        ex7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        x4b x4bVar = this.a;
        an anVar = x4bVar.e;
        u45 u45Var = x4bVar.j;
        ImageReceiver imageReceiver = x4bVar.d;
        x4bVar.N = false;
        x4bVar.Q = null;
        x4bVar.R = null;
        x4bVar.p = false;
        x4bVar.k = (jsc) h7b.i(tL_starGiftUnique.attributes, jsc.class);
        x4bVar.l = (psc) h7b.i(tL_starGiftUnique.attributes, psc.class);
        lsc lscVar = x4bVar.m;
        x4bVar.m = (lsc) h7b.i(tL_starGiftUnique.attributes, lsc.class);
        Paint paint = x4bVar.f;
        x4bVar.h = null;
        paint.setShader(null);
        psc pscVar = x4bVar.l;
        if (pscVar != null) {
            anVar.i(pscVar.document, false);
        } else {
            anVar.g(null, false);
        }
        lsc lscVar2 = x4bVar.m;
        if (lscVar2 != null && (lscVar == null || lscVar.document.id != lscVar2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            l9b.m1(imageReceiver, x4bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        x4bVar.L = z2;
        if (z2) {
            u45Var.f(yle.u0(yle.k7, x4bVar.c));
            x4bVar.M = ane.b;
            u45Var.h(11, fj6.M0(2131749759, null), true);
        } else {
            u45Var.e(x4bVar.k, true, false);
            u45Var.h(11, fj6.M0(2131749760, null), true);
        }
        if (x4bVar.S) {
            imageReceiver.H();
            anVar.a();
            x4bVar.y.d.H();
        }
        if (nm.S1()) {
            M = nm.S0() * 0.6f;
        } else {
            M = (nm.q.x * 0.62f) - nm.M(34.0f);
        }
        x4bVar.O = h50.z(64.0f, (nm.q.y - a.getCurrentActionBarHeight()) - nm.m, (int) M);
        if (!nm.S1()) {
            x4bVar.O = (int) (x4bVar.O * 1.2f);
        }
        x4bVar.O -= nm.M(8.0f);
        x4bVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        mc4 mc4Var = x4bVar.T;
        if (z) {
            if (mc4Var.h) {
                f = mc4Var.g;
            } else {
                f = mc4Var.f;
            }
            int round = Math.round(f);
            int i = x4bVar.O;
            if (round != i) {
                mc4Var.a(i);
            }
        } else {
            mc4Var.c(x4bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public x4b getLayout() {
        return this.a;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.c();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        x4b x4bVar = this.a;
        this.b = (getWidth() - ((int) x4bVar.T.f)) / 2.0f;
        float M = x4bVar.T.f + nm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - nm.M(4.0f);
        RectF rectF = nm.P;
        rectF.set(width, M2, M + width, x4bVar.P + M2 + nm.M(8.0f));
        Rect rect = nm.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        x4bVar.b(canvas);
        x4bVar.e(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        x4b x4bVar = this.a;
        this.b = (size - ((int) x4bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + x4bVar.P);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.g(this.b, this.c, motionEvent);
    }

    public void setLayoutBackground(Drawable drawable) {
        this.d = drawable;
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.a.y) {
            return false;
        }
        return true;
    }
}
