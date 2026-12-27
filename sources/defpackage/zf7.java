package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class zf7 extends sk6 implements kf7 {
    public static final Method X;
    public g4a W;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                X = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override
    public final void j(hf7 hf7Var, lf7 lf7Var) {
        g4a g4aVar = this.W;
        if (g4aVar != null) {
            g4aVar.j(hf7Var, lf7Var);
        }
    }

    @Override
    public final ly3 p(Context context, boolean z) {
        yf7 yf7Var = new yf7(context, z);
        yf7Var.setHoverListener(this);
        return yf7Var;
    }

    @Override
    public final void t(hf7 hf7Var, lf7 lf7Var) {
        g4a g4aVar = this.W;
        if (g4aVar != null) {
            g4aVar.t(hf7Var, lf7Var);
        }
    }
}
