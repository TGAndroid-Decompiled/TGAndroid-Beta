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
public final class vya extends View {
    public final uya a;
    public final trb b;
    public float c;
    public float d;
    public Drawable e;

    public vya(int i, trb trbVar, Context context) {
        super(context);
        this.b = trbVar;
        uya uyaVar = new uya(i, trbVar, this);
        this.a = uyaVar;
        uyaVar.y.setCallback(this);
        lq7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        uya uyaVar = this.a;
        ul ulVar = uyaVar.e;
        nz4 nz4Var = uyaVar.j;
        ImageReceiver imageReceiver = uyaVar.d;
        uyaVar.N = false;
        uyaVar.Q = null;
        uyaVar.R = null;
        uyaVar.p = false;
        uyaVar.k = (TL_stars.starGiftAttributeBackdrop) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        uyaVar.l = (TL_stars.starGiftAttributePattern) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = uyaVar.m;
        uyaVar.m = (TL_stars.starGiftAttributeModel) e1b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = uyaVar.f;
        uyaVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = uyaVar.l;
        if (stargiftattributepattern != null) {
            ulVar.i(stargiftattributepattern.document, false);
        } else {
            ulVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = uyaVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            h3b.d1(imageReceiver, uyaVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        uyaVar.L = z2;
        if (z2) {
            nz4Var.f(xrb.v0(xrb.q7, uyaVar.c));
            uyaVar.M = vsb.b;
            nz4Var.h(11, xd6.M0(2131749831, null), true);
        } else {
            nz4Var.e(uyaVar.k, true, false);
            nz4Var.h(11, xd6.M0(2131749832, null), true);
        }
        if (uyaVar.S) {
            imageReceiver.I();
            ulVar.a();
            uyaVar.y.d.I();
        }
        if (hl.P1()) {
            M = hl.Q0() * 0.6f;
        } else {
            M = (hl.q.x * 0.62f) - hl.M(34.0f);
        }
        uyaVar.O = b00.y(64.0f, (hl.q.y - a.getCurrentActionBarHeight()) - hl.m, (int) M);
        if (!hl.P1()) {
            uyaVar.O = (int) (uyaVar.O * 1.2f);
        }
        uyaVar.O -= hl.M(8.0f);
        uyaVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        e94 e94Var = uyaVar.T;
        if (z) {
            if (e94Var.h) {
                f = e94Var.g;
            } else {
                f = e94Var.f;
            }
            int round = Math.round(f);
            int i = uyaVar.O;
            if (round != i) {
                e94Var.a(i);
            }
        } else {
            e94Var.c(uyaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public uya getLayout() {
        return this.a;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uya uyaVar = this.a;
        uyaVar.S = false;
        uyaVar.d.K();
        uyaVar.e.b();
        ay4 ay4Var = uyaVar.y;
        ay4Var.d.K();
        hm.release((View) null, ay4Var.q);
        ay4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (getParent() instanceof View) {
            i = ((View) getParent()).getHeight();
        } else {
            i = 0;
        }
        trb trbVar = this.b;
        if (trbVar != null) {
            trbVar.b(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            xrb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        uya uyaVar = this.a;
        this.c = (getWidth() - ((int) uyaVar.T.f)) / 2.0f;
        float M = uyaVar.T.f + hl.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - hl.M(4.0f);
        RectF rectF = hl.P;
        rectF.set(width, M2, M + width, uyaVar.P + M2 + hl.M(8.0f));
        Rect rect = hl.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        uyaVar.b(canvas);
        uyaVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        uya uyaVar = this.a;
        this.c = (size - ((int) uyaVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + uyaVar.P);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.e(this.c, this.d, motionEvent);
    }

    public void setLayoutBackground(Drawable drawable) {
        this.e = drawable;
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
