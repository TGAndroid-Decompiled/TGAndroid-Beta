package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class xma extends lx3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final tna h0;

    public xma(tna tnaVar, Context context, ena enaVar, yxb yxbVar) {
        super(context, enaVar, null, 1, true, yxbVar);
        this.h0 = tnaVar;
    }

    @Override
    public final void c() {
        this.h0.O0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            xw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new daa(editText, (byte) 7));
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
        o54 emojiView = getEmojiView();
        tna tnaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(tnaVar.x2.d);
        }
        FrameLayout frameLayout = tnaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        wma wmaVar = tnaVar.i1;
        if (wmaVar != null) {
            wmaVar.bringToFront();
        }
        wma wmaVar2 = tnaVar.l1;
        if (wmaVar2 != null) {
            wmaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        tna tnaVar = this.h0;
        wma wmaVar = tnaVar.i1;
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
        tnaVar.m2 = wmaVar.getTop() + tnaVar.l2;
        wmaVar.invalidate();
    }
}
