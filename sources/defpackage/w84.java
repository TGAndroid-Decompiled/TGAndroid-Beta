package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class w84 extends ImageView {
    public int a;
    public boolean b;
    public co c;
    public rn d;
    public b84 e;
    public float f;
    public ValueAnimator h;

    public w84(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = d7c.c6;
        k3a W = d7c.W(d7c.v0(null, i, false), cn.M(2.0f), cn.M(2.0f));
        b8c M = f8c.M(i);
        setBackground(W);
        f8c.j(this, W, null, M, null);
    }

    public final void a(o24 o24Var, boolean z) {
        setImageDrawable(o24Var);
        this.b = z;
    }

    public final void b(co coVar, int i) {
        this.c = coVar;
        rn rnVar = null;
        if (coVar != null) {
            if (coVar.standard) {
                i = 8;
            } else {
                int i2 = coVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = coVar.document;
            int i3 = yuc.w0;
            if (document != null) {
                rnVar = rn.l(i3, i, document);
            } else {
                rnVar = rn.m(i3, coVar.documentId, null, i);
            }
        }
        rn rnVar2 = this.d;
        if (rnVar2 == rnVar) {
            return;
        }
        if (rnVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = rnVar;
        if (rnVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public co getSpan() {
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w84.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.view.View");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.h) != null) {
                valueAnimator.removeAllListeners();
                this.h.cancel();
            }
            if (!z) {
                float f = this.f;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.h = ofFloat;
                    ofFloat.addUpdateListener(new av1(this, (byte) 28));
                    this.h.addListener(new xi2(this, (byte) 23));
                    y50.p(5.0f, this.h);
                    this.h.setDuration(350L);
                    this.h.start();
                }
            }
        }
    }
}
