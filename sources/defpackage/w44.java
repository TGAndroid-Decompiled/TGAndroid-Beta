package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class w44 extends ImageView {
    public int a;
    public boolean b;
    public bn c;
    public qm d;
    public b44 e;
    public float f;
    public ValueAnimator h;

    public w44(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = p0c.c6;
        tx9 W = p0c.W(p0c.v0(null, i, false), bm.M(2.0f), bm.M(2.0f));
        n1c M = r1c.M(i);
        setBackground(W);
        r1c.j(this, W, null, M, null);
    }

    public final void a(oy3 oy3Var, boolean z) {
        setImageDrawable(oy3Var);
        this.b = z;
    }

    public final void b(bn bnVar, int i) {
        this.c = bnVar;
        qm qmVar = null;
        if (bnVar != null) {
            if (bnVar.standard) {
                i = 8;
            } else {
                int i2 = bnVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = bnVar.document;
            int i3 = znc.t0;
            if (document != null) {
                qmVar = qm.l(i3, i, document);
            } else {
                qmVar = qm.m(i3, bnVar.documentId, null, i);
            }
        }
        qm qmVar2 = this.d;
        if (qmVar2 == qmVar) {
            return;
        }
        if (qmVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = qmVar;
        if (qmVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public bn getSpan() {
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qm qmVar = this.d;
        if (qmVar != null) {
            qmVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qm qmVar = this.d;
        if (qmVar != null) {
            qmVar.o(this);
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w44.onDraw(android.graphics.Canvas):void");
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
                    ofFloat.addUpdateListener(new a02(this, (byte) 26));
                    this.h.addListener(new zi2(this, (byte) 20));
                    o40.p(5.0f, this.h);
                    this.h.setDuration(350L);
                    this.h.start();
                }
            }
        }
    }
}
