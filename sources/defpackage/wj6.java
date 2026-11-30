package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class wj6 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final zj6 e2;

    public wj6(zj6 zj6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = zj6Var;
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        zj6 zj6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                nx7 nx7Var = zj6Var.f;
                if (!z && !zj6Var.b.isFocused()) {
                    f = 0.0f;
                }
                nx7Var.b(f, f, true);
                if (z) {
                    zj6Var.h0.c.setEditText(this);
                    return;
                }
                return;
            default:
                super.onFocusChanged(z, i, rect);
                ak6 ak6Var = zj6Var.h0;
                nx7 nx7Var2 = zj6Var.f;
                if (!z && !zj6Var.a.isFocused()) {
                    f = 0.0f;
                }
                nx7Var2.b(f, f, true);
                if (z) {
                    ak6Var.c.setEditText(this);
                    ak6Var.c.setDispatchBackWhenEmpty(true);
                    if (zj6Var.F == 2) {
                        zj6.n(zj6Var, xd6.M0(2131742409, null));
                        return;
                    }
                    return;
                } else if (zj6Var.F == 2) {
                    zj6.n(zj6Var, null);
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
                zj6 zj6Var = this.e2;
                wj6 wj6Var = zj6Var.a;
                if (i == 67 && zj6Var.b.length() == 0) {
                    wj6Var.requestFocus();
                    wj6Var.setSelection(wj6Var.length());
                    wj6Var.dispatchKeyEvent(keyEvent);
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
                    ak6 ak6Var = this.e2.h0;
                    short s = ak6.A0;
                    if (!ak6Var.L1(this)) {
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
