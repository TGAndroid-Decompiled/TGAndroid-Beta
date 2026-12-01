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
public final class wza extends View {
    public final vza a;
    public final vsb b;
    public float c;
    public float d;
    public Drawable e;

    public wza(int i, vsb vsbVar, Context context) {
        super(context);
        this.b = vsbVar;
        vza vzaVar = new vza(i, vsbVar, this);
        this.a = vzaVar;
        vzaVar.y.setCallback(this);
        kr7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        float M;
        float f;
        vza vzaVar = this.a;
        tl tlVar = vzaVar.e;
        j05 j05Var = vzaVar.j;
        ImageReceiver imageReceiver = vzaVar.d;
        vzaVar.N = false;
        vzaVar.Q = null;
        vzaVar.R = null;
        vzaVar.p = false;
        vzaVar.k = (TL_stars.starGiftAttributeBackdrop) f2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        vzaVar.l = (TL_stars.starGiftAttributePattern) f2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = vzaVar.m;
        vzaVar.m = (TL_stars.starGiftAttributeModel) f2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = vzaVar.f;
        vzaVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = vzaVar.l;
        if (stargiftattributepattern != null) {
            tlVar.i(stargiftattributepattern.document, false);
        } else {
            tlVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = vzaVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            i4b.d1(imageReceiver, vzaVar.m.document, 110);
        }
        boolean z2 = tL_starGiftUnique.burned;
        vzaVar.L = z2;
        if (z2) {
            j05Var.f(zsb.v0(zsb.q7, vzaVar.c));
            vzaVar.M = xtb.b;
            j05Var.h(11, ue6.M0(2131749831, null), true);
        } else {
            j05Var.e(vzaVar.k, true, false);
            j05Var.h(11, ue6.M0(2131749832, null), true);
        }
        if (vzaVar.S) {
            imageReceiver.I();
            tlVar.a();
            vzaVar.y.d.I();
        }
        if (gl.P1()) {
            M = gl.Q0() * 0.6f;
        } else {
            M = (gl.q.x * 0.62f) - gl.M(34.0f);
        }
        vzaVar.O = m00.y(64.0f, (gl.q.y - a.getCurrentActionBarHeight()) - gl.m, (int) M);
        if (!gl.P1()) {
            vzaVar.O = (int) (vzaVar.O * 1.2f);
        }
        vzaVar.O -= gl.M(8.0f);
        vzaVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        z94 z94Var = vzaVar.T;
        if (z) {
            if (z94Var.h) {
                f = z94Var.g;
            } else {
                f = z94Var.f;
            }
            int round = Math.round(f);
            int i = vzaVar.O;
            if (round != i) {
                z94Var.a(i);
            }
        } else {
            z94Var.c(vzaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public vza getLayout() {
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
        vza vzaVar = this.a;
        vzaVar.S = false;
        vzaVar.d.K();
        vzaVar.e.b();
        wy4 wy4Var = vzaVar.y;
        wy4Var.d.K();
        gm.release((View) null, wy4Var.q);
        wy4Var.q = null;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (getParent() instanceof View) {
            i = ((View) getParent()).getHeight();
        } else {
            i = 0;
        }
        vsb vsbVar = this.b;
        if (vsbVar != null) {
            vsbVar.c(0.0f, getY(), getMeasuredWidth(), i);
        } else {
            zsb.q(0.0f, getY(), getMeasuredWidth(), i);
        }
        vza vzaVar = this.a;
        this.c = (getWidth() - ((int) vzaVar.T.f)) / 2.0f;
        float M = vzaVar.T.f + gl.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - gl.M(4.0f);
        RectF rectF = gl.P;
        rectF.set(width, M2, M + width, vzaVar.P + M2 + gl.M(8.0f));
        Rect rect = gl.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        vzaVar.b(canvas);
        vzaVar.c(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        vza vzaVar = this.a;
        this.c = (size - ((int) vzaVar.T.f)) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + vzaVar.P);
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
