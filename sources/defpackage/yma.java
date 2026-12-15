package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class yma extends mx3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final una h0;

    public yma(una unaVar, Context context, fna fnaVar, ayb aybVar) {
        super(context, fnaVar, null, 1, true, aybVar);
        this.h0 = unaVar;
    }

    @Override
    public final void c() {
        this.h0.O0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            yw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new eaa(editText, (byte) 7));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(f73.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        p54 emojiView = getEmojiView();
        una unaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(unaVar.x2.d);
        }
        FrameLayout frameLayout = unaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        xma xmaVar = unaVar.i1;
        if (xmaVar != null) {
            xmaVar.bringToFront();
        }
        xma xmaVar2 = unaVar.l1;
        if (xmaVar2 != null) {
            xmaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        una unaVar = this.h0;
        xma xmaVar = unaVar.i1;
        if (!TextUtils.isEmpty(getEditText().getText())) {
            this.d0 = true;
            this.e0 = getEditText().getMeasuredHeight();
            this.f0 = getEditText().getScrollY();
            invalidate();
        } else {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.d0 = false;
        }
        unaVar.m2 = xmaVar.getTop() + unaVar.l2;
        xmaVar.invalidate();
    }
}
