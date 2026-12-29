package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class w12 extends ay3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final w22 k0;

    public w12(w22 w22Var, Context context, g22 g22Var, ule uleVar) {
        super(context, g22Var, null, 1, true, uleVar);
        this.k0 = w22Var;
    }

    @Override
    public final void c() {
        this.k0.P1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            ox3 editText = this.k0.Q1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new rl(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(i63.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super/*xz*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        u54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.k0.W.e);
        }
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.k0.n1;
        if (eVar instanceof yv1) {
            yv1.M6(menu, ((yv1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.k0;
        w12 w12Var = w22Var.Q1;
        if (!w22Var.D2) {
            if (motionEvent.getX() > w12Var.getEditText().getLeft() && motionEvent.getX() < w12Var.getEditText().getRight() && motionEvent.getY() > w12Var.getEditText().getTop() && motionEvent.getY() < w12Var.getEditText().getBottom()) {
                w22Var.A0(w12Var.getEditText(), true);
            } else {
                w22Var.A0(w12Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k0.l1();
    }

    @Override
    public final void r() {
        this.k0.i1();
    }

    @Override
    public final void t(int i, int i2) {
        w22 w22Var = this.k0;
        t12 t12Var = w22Var.P1;
        boolean z = false;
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
        if (!w22Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            w22Var.Z0(z);
        }
        w22Var.d3 = t12Var.getTop() + w22Var.r3.a + w22Var.c3;
        t12Var.invalidate();
        w22Var.l1();
    }

    @Override
    public final void x() {
        this.k0.t3 = true;
    }
}
