package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
public final class x22 extends bu4 {
    public final f32 L;

    public x22(f32 f32Var, iwb iwbVar, Context context) {
        super(context, iwbVar);
        this.L = f32Var;
    }

    public final boolean h() {
        boolean z;
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        f32 f32Var = this.L;
        if (isFocused && f32Var.G) {
            z = true;
        } else {
            z = false;
        }
        if (n7Var.length() == 0 && !z) {
            f32Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                f32Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        f32Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            f32Var.c.requestFocus();
            return true;
        }
        n7Var.clearFocus();
        return true;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.L.A0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
