package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class x32 extends g14 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final a52 k0;

    public x32(a52 a52Var, Context context, j42 j42Var, h8c h8cVar) {
        super(context, j42Var, null, 1, true, h8cVar);
        this.k0 = a52Var;
    }

    @Override
    public final void c() {
        this.k0.P1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            t04 editText = this.k0.Q1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new gm(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(m93.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super/*o00*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        p94 emojiView = getEmojiView();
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
        if (eVar instanceof yx1) {
            yx1.L6(menu, ((yx1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a52 a52Var = this.k0;
        x32 x32Var = a52Var.Q1;
        if (!a52Var.D2) {
            if (motionEvent.getX() > x32Var.getEditText().getLeft() && motionEvent.getX() < x32Var.getEditText().getRight() && motionEvent.getY() > x32Var.getEditText().getTop() && motionEvent.getY() < x32Var.getEditText().getBottom()) {
                a52Var.A0(x32Var.getEditText(), true);
            } else {
                a52Var.A0(x32Var.getEditText(), false);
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
        a52 a52Var = this.k0;
        u32 u32Var = a52Var.P1;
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
        if (!a52Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            a52Var.Z0(z);
        }
        a52Var.d3 = u32Var.getTop() + a52Var.r3.a + a52Var.c3;
        u32Var.invalidate();
        a52Var.l1();
    }

    @Override
    public final void x() {
        this.k0.t3 = true;
    }
}
