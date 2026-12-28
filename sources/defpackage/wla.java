package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class wla extends zx3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final rma k0;

    public wla(rma rmaVar, Context context, dma dmaVar, wie wieVar) {
        super(context, dmaVar, null, 1, true, wieVar);
        this.k0 = rmaVar;
    }

    @Override
    public final void c() {
        this.k0.P0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            nx3 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new k6a(editText, (byte) 10));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(h63.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        t54 emojiView = getEmojiView();
        rma rmaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(rmaVar.A2.d);
        }
        FrameLayout frameLayout = rmaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        vla vlaVar = rmaVar.l1;
        if (vlaVar != null) {
            vlaVar.bringToFront();
        }
        vla vlaVar2 = rmaVar.o1;
        if (vlaVar2 != null) {
            vlaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        rma rmaVar = this.k0;
        vla vlaVar = rmaVar.l1;
        if (!TextUtils.isEmpty(getEditText().getText())) {
            this.g0 = true;
            this.h0 = getEditText().getMeasuredHeight();
            this.i0 = getEditText().getScrollY();
            invalidate();
        } else {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.g0 = false;
        }
        rmaVar.p2 = vlaVar.getTop() + rmaVar.o2;
        vlaVar.invalidate();
    }
}
