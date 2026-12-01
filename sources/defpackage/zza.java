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
public final class zza extends View {
    public final yza a;
    public final ysb b;
    public float c;
    public float d;
    public Drawable e;

    public zza(int i, ysb ysbVar, Context context) {
        super(context);
        this.b = ysbVar;
        yza yzaVar = new yza(i, ysbVar, this);
        this.a = yzaVar;
        yzaVar.y.setCallback(this);
        nr7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        yza yzaVar = this.a;
        tl tlVar = yzaVar.e;
        k05 k05Var = yzaVar.j;
        ImageReceiver imageReceiver = yzaVar.d;
        yzaVar.N = false;
        yzaVar.Q = null;
        yzaVar.R = null;
        yzaVar.p = false;
        yzaVar.k = (TL_stars.starGiftAttributeBackdrop) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        yzaVar.l = (TL_stars.starGiftAttributePattern) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = yzaVar.m;
        yzaVar.m = (TL_stars.starGiftAttributeModel) i2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = yzaVar.f;
        yzaVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = yzaVar.l;
        if (stargiftattributepattern != null) {
            tlVar.i(stargiftattributepattern.document, false);
        } else {
            tlVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = yzaVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            l4b.d1(imageReceiver, yzaVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        yzaVar.L = z2;
        if (z2) {
            k05Var.f(ctb.v0(ctb.q7, yzaVar.c));
            yzaVar.M = aub.b;
            k05Var.h(11, ve6.M0(2131749831, null), true);
        } else {
            k05Var.e(yzaVar.k, true, false);
            k05Var.h(11, ve6.M0(2131749832, null), true);
        }
        if (yzaVar.S) {
            imageReceiver.I();
            tlVar.a();
            yzaVar.y.d.I();
        }
        if (gl.P1()) {
            M = gl.Q0() * 0.6f;
        } else {
            M = (gl.q.x * 0.62f) - gl.M(34.0f);
        }
        yzaVar.O = m00.y(64.0f, (gl.q.y - a.getCurrentActionBarHeight()) - gl.m, (int) M);
        if (!gl.P1()) {
            yzaVar.O = (int) (yzaVar.O * 1.2f);
        }
        yzaVar.O -= gl.M(8.0f);
        yzaVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        aa4 aa4Var = yzaVar.T;
        if (z) {
            if (aa4Var.h) {
                f = aa4Var.g;
            } else {
                f = aa4Var.f;
            }
            int round = Math.round(f);
            int i = yzaVar.O;
            if (round != i) {
                aa4Var.a(i);
            }
        } else {
            aa4Var.c(yzaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public yza getLayout() {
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
        yza yzaVar = this.a;
        yzaVar.S = false;
        yzaVar.d.K();
        yzaVar.e.b();
        xy4 xy4Var = yzaVar.y;
        xy4Var.d.K();
        gm.release((View) null, xy4Var.q);
        xy4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (getParent() instanceof View) {
            i = ((View) getParent()).getHeight();
        } else {
            i = 0;
        }
        ysb ysbVar = this.b;
        if (ysbVar != null) {
            ysbVar.c(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            ctb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        yza yzaVar = this.a;
        this.c = (getWidth() - ((int) yzaVar.T.f)) / 2.0f;
        float M = yzaVar.T.f + gl.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - gl.M(4.0f);
        RectF rectF = gl.P;
        rectF.set(width, M2, M + width, yzaVar.P + M2 + gl.M(8.0f));
        Rect rect = gl.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        yzaVar.b(canvas);
        yzaVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        yza yzaVar = this.a;
        this.c = (size - ((int) yzaVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + yzaVar.P);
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
