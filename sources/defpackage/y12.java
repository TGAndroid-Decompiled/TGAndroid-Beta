package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class y12 extends jx3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final b32 h0;

    public y12(b32 b32Var, Context context, k22 k22Var, rxb rxbVar) {
        super(context, k22Var, null, 1, true, rxbVar);
        this.h0 = b32Var;
    }

    @Override
    public final void c() {
        this.h0.M1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            vw3 editText = this.h0.N1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new fl(this, editText, (byte) 8));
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
    public final void f() {
        super/*hz*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        m54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.h0.T.e);
        }
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.h0.k1;
        if (eVar instanceof gw1) {
            gw1.D6(menu, ((gw1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.h0;
        y12 y12Var = b32Var.N1;
        if (!b32Var.A2) {
            if (motionEvent.getX() > y12Var.getEditText().getLeft() && motionEvent.getX() < y12Var.getEditText().getRight() && motionEvent.getY() > y12Var.getEditText().getTop() && motionEvent.getY() < y12Var.getEditText().getBottom()) {
                b32Var.A0(y12Var.getEditText(), true);
            } else {
                b32Var.A0(y12Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h0.l1();
    }

    @Override
    public final void r() {
        this.h0.i1();
    }

    @Override
    public final void t(int i, int i2) {
        b32 b32Var = this.h0;
        v12 v12Var = b32Var.M1;
        boolean z = false;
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
        if (!b32Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            b32Var.Z0(z);
        }
        b32Var.a3 = v12Var.getTop() + b32Var.o3.a + b32Var.Z2;
        v12Var.invalidate();
        b32Var.l1();
    }

    @Override
    public final void x() {
        this.h0.q3 = true;
    }
}
