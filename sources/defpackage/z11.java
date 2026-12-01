package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class z11 extends FrameLayout {
    public final a21 a;

    public z11(a21 a21Var, Context context) {
        super(context);
        this.a = a21Var;
    }

    @Override
    public final void addView(View view) {
        super.addView(view);
        this.a.show();
    }

    public WindowManager.LayoutParams getLayout() {
        return this.a.b;
    }

    @Override
    public final void removeView(View view) {
        a21 a21Var = this.a;
        super.removeView(view);
        try {
            a21Var.dismiss();
        } catch (Exception unused) {
        }
        h31.h(a21Var.a);
    }

    public void setTouchable(boolean z) {
        a21 a21Var = this.a;
        WindowManager.LayoutParams layoutParams = a21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        a21Var.getWindow().setAttributes(layoutParams);
    }
}
