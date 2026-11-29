package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
public final class wn7 extends AnimatedPhoneNumberEditText {
    public final byte d2;
    public final xn7 e2;

    public wn7(xn7 xn7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = xn7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(brb.w0(null, brb.H6, false));
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        xn7 xn7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                qw7 qw7Var = xn7Var.s1;
                if (!z && !xn7Var.J1.isFocused()) {
                    f = 0.0f;
                }
                qw7Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                qw7 qw7Var2 = xn7Var.s1;
                if (!z && !xn7Var.H1.isFocused()) {
                    f = 0.0f;
                }
                qw7Var2.b(f, f, true);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    xn7 xn7Var = this.e2;
                    if (xn7Var.J1.length() == 0) {
                        xn7Var.H1.requestFocus();
                        wn7 wn7Var = xn7Var.H1;
                        wn7Var.setSelection(wn7Var.length());
                        xn7Var.H1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
