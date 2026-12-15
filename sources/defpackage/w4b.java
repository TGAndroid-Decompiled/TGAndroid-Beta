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
public final class w4b extends View {
    public final v4b a;
    public float b;
    public float c;
    public Drawable d;

    public w4b(int i, ayb aybVar, Context context) {
        super(context);
        v4b v4bVar = new v4b(i, aybVar, this);
        this.a = v4bVar;
        v4bVar.y.setCallback(this);
        sv7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        v4b v4bVar = this.a;
        om omVar = v4bVar.e;
        n35 n35Var = v4bVar.j;
        ImageReceiver imageReceiver = v4bVar.d;
        v4bVar.N = false;
        v4bVar.Q = null;
        v4bVar.R = null;
        v4bVar.p = false;
        v4bVar.k = (TL_stars.starGiftAttributeBackdrop) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        v4bVar.l = (TL_stars.starGiftAttributePattern) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = v4bVar.m;
        v4bVar.m = (TL_stars.starGiftAttributeModel) e7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = v4bVar.f;
        v4bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = v4bVar.l;
        if (stargiftattributepattern != null) {
            omVar.i(stargiftattributepattern.document, false);
        } else {
            omVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = v4bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            k9b.f1(imageReceiver, v4bVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        v4bVar.L = z2;
        if (z2) {
            n35Var.f(eyb.u0(eyb.k7, v4bVar.c));
            v4bVar.M = gzb.b;
            n35Var.h(11, ii6.M0(2131749830, null), true);
        } else {
            n35Var.e(v4bVar.k, true, false);
            n35Var.h(11, ii6.M0(2131749831, null), true);
        }
        if (v4bVar.S) {
            imageReceiver.I();
            omVar.a();
            v4bVar.y.d.I();
        }
        if (bm.R1()) {
            M = bm.R0() * 0.6f;
        } else {
            M = (bm.q.x * 0.62f) - bm.M(34.0f);
        }
        v4bVar.O = o40.z(64.0f, (bm.q.y - a.getCurrentActionBarHeight()) - bm.m, (int) M);
        if (!bm.R1()) {
            v4bVar.O = (int) (v4bVar.O * 1.2f);
        }
        v4bVar.O -= bm.M(8.0f);
        v4bVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        rb4 rb4Var = v4bVar.T;
        if (z) {
            if (rb4Var.h) {
                f = rb4Var.g;
            } else {
                f = rb4Var.f;
            }
            int round = Math.round(f);
            int i = v4bVar.O;
            if (round != i) {
                rb4Var.a(i);
            }
        } else {
            rb4Var.c(v4bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public v4b getLayout() {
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
        v4b v4bVar = this.a;
        this.b = (getWidth() - ((int) v4bVar.T.f)) / 2.0f;
        float M = v4bVar.T.f + bm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - bm.M(4.0f);
        RectF rectF = bm.P;
        rectF.set(width, M2, M + width, v4bVar.P + M2 + bm.M(8.0f));
        Rect rect = bm.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        v4bVar.b(canvas);
        v4bVar.e(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        v4b v4bVar = this.a;
        this.b = (size - ((int) v4bVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + v4bVar.P);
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
