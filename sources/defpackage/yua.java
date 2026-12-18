package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
public final class yua extends yz3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final tva k0;

    public yua(tva tvaVar, Context context, fva fvaVar, f6c f6cVar) {
        super(context, fvaVar, null, 1, true, f6cVar);
        this.k0 = tvaVar;
    }

    @Override
    public final void c() {
        this.k0.O0();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            lz3 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new vha(editText, (byte) 8));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(i83.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g() {
        super.g();
        i84 emojiView = getEmojiView();
        tva tvaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(tvaVar.A2.d);
        }
        FrameLayout frameLayout = tvaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        xua xuaVar = tvaVar.l1;
        if (xuaVar != null) {
            xuaVar.bringToFront();
        }
        xua xuaVar2 = tvaVar.o1;
        if (xuaVar2 != null) {
            xuaVar2.bringToFront();
        }
    }

    @Override
    public final void t(int i, int i2) {
        tva tvaVar = this.k0;
        xua xuaVar = tvaVar.l1;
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
        tvaVar.p2 = xuaVar.getTop() + tvaVar.o2;
        xuaVar.invalidate();
    }
}
