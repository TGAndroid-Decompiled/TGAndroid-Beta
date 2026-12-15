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

    public y4b(int i, cyb cybVar, Context context) {
        super(context);
        x4b x4bVar = new x4b(i, cybVar, this);
        this.a = x4bVar;
        x4bVar.y.setCallback(this);
        uv7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        x4b x4bVar = this.a;
        om omVar = x4bVar.e;
        p35 p35Var = x4bVar.j;
        ImageReceiver imageReceiver = x4bVar.d;
        x4bVar.N = false;
        x4bVar.Q = null;
        x4bVar.R = null;
        x4bVar.p = false;
        x4bVar.k = (TL_stars.starGiftAttributeBackdrop) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        x4bVar.l = (TL_stars.starGiftAttributePattern) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = x4bVar.m;
        x4bVar.m = (TL_stars.starGiftAttributeModel) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = x4bVar.f;
        x4bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = x4bVar.l;
        if (stargiftattributepattern != null) {
            omVar.i(stargiftattributepattern.document, false);
        } else {
            omVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = x4bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            m9b.f1(imageReceiver, x4bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        x4bVar.L = z2;
        if (z2) {
            p35Var.f(gyb.u0(gyb.k7, x4bVar.c));
            x4bVar.M = izb.b;
            p35Var.h(11, ki6.M0(2131749830, null), true);
        } else {
            p35Var.e(x4bVar.k, true, false);
            p35Var.h(11, ki6.M0(2131749831, null), true);
        }
        if (x4bVar.S) {
            imageReceiver.I();
            omVar.a();
            x4bVar.y.d.I();
        }
        if (bm.R1()) {
            M = bm.R0() * 0.6f;
        } else {
            M = (bm.q.x * 0.62f) - bm.M(34.0f);
        }
        x4bVar.O = o40.z(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) M);
        if (!bm.R1()) {
            x4bVar.O = (int) (x4bVar.O * 1.2f);
        }
        x4bVar.O -= bm.M(8.0f);
        x4bVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        rb4 rb4Var = x4bVar.T;
        if (z) {
            if (rb4Var.h) {
                f = rb4Var.g;
            } else {
                f = rb4Var.f;
            }
            int round = Math.round(f);
            int i = x4bVar.O;
            if (round != i) {
                rb4Var.a(i);
            }
        } else {
            rb4Var.c(x4bVar.O);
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
        float M = x4bVar.T.f + bm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - bm.M(4.0f);
        RectF rectF = bm.P;
        rectF.set(width, M2, M + width, x4bVar.P + M2 + bm.M(8.0f));
        Rect rect = bm.Q;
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
