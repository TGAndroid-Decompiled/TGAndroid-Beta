package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
public final class w67 extends rb6 implements h67 {
    public static final Method U;
    public ls9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override
    public final void g(e67 e67Var, i67 i67Var) {
        ls9 ls9Var = this.T;
        if (ls9Var != null) {
            ls9Var.g(e67Var, i67Var);
        }
    }

    @Override
    public final void o(e67 e67Var, i67 i67Var) {
        ls9 ls9Var = this.T;
        if (ls9Var != null) {
            ls9Var.o(e67Var, i67Var);
        }
    }

    @Override
    public final xt3 q(Context context, boolean z) {
        v67 v67Var = new v67(context, z);
        v67Var.setHoverListener(this);
        return v67Var;
    }
}
