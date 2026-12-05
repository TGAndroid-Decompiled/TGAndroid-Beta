package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class zl6 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final cm6 e2;

    public zl6(cm6 cm6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = cm6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        cm6 cm6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                q08 q08Var = cm6Var.f;
                if (!z && !cm6Var.b.isFocused()) {
                    f = 0.0f;
                }
                q08Var.b(f, f, true);
                if (z) {
                    cm6Var.h0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                dm6 dm6Var = cm6Var.h0;
                q08 q08Var2 = cm6Var.f;
                if (!z && !cm6Var.a.isFocused()) {
                    f = 0.0f;
                }
                q08Var2.b(f, f, true);
                if (z) {
                    dm6Var.c.setEditText(this);
                    dm6Var.c.setDispatchBackWhenEmpty(true);
                    if (cm6Var.F == 2) {
                        cm6.n(cm6Var, ag6.M0(2131742358, null));
                        return;
                    }
                    return;
                } else if (cm6Var.F == 2) {
                    cm6.n(cm6Var, null);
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
                cm6 cm6Var = this.e2;
                zl6 zl6Var = cm6Var.a;
                if (i == 67 && cm6Var.b.length() == 0) {
                    zl6Var.requestFocus();
                    zl6Var.setSelection(zl6Var.length());
                    zl6Var.dispatchKeyEvent(keyEvent);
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
                    dm6 dm6Var = this.e2.h0;
                    short s = dm6.A0;
                    if (!dm6Var.M1(this)) {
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
