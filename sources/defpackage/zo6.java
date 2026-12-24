package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class zo6 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final bp6 e2;

    public zo6(bp6 bp6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = bp6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        bp6 bp6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                n48 n48Var = bp6Var.f;
                if (!z && !bp6Var.b.isFocused()) {
                    f = 0.0f;
                }
                n48Var.b(f, f, true);
                if (z) {
                    bp6Var.j0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                cp6 cp6Var = bp6Var.j0;
                n48 n48Var2 = bp6Var.f;
                if (!z && !bp6Var.a.isFocused()) {
                    f = 0.0f;
                }
                n48Var2.b(f, f, true);
                if (z) {
                    cp6Var.c.setEditText(this);
                    cp6Var.c.setDispatchBackWhenEmpty(true);
                    if (bp6Var.F == 2) {
                        bp6.n(bp6Var, wi6.M0(2131742233, null));
                        return;
                    }
                    return;
                } else if (bp6Var.F == 2) {
                    bp6.n(bp6Var, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                bp6 bp6Var = this.e2;
                zo6 zo6Var = bp6Var.a;
                if (i == 67 && bp6Var.b.length() == 0) {
                    zo6Var.requestFocus();
                    zo6Var.setSelection(zo6Var.length());
                    zo6Var.dispatchKeyEvent(keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.d2) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    cp6 cp6Var = this.e2.j0;
                    short s = cp6.D0;
                    if (!cp6Var.W1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
