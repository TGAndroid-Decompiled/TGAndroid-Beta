package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class w21 extends FrameLayout {
    public final x21 a;

    public w21(x21 x21Var, Context context) {
        super(context);
        this.a = x21Var;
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
        x21 x21Var = this.a;
        super.removeView(view);
        try {
            x21Var.dismiss();
        } catch (Exception unused) {
        }
        e41.h(x21Var.a);
    }

    public void setTouchable(boolean z) {
        x21 x21Var = this.a;
        WindowManager.LayoutParams layoutParams = x21Var.b;
        if (layoutParams == null) {
            return;
        }
        int i = layoutParams.flags;
        if (!z) {
            layoutParams.flags = i | 16;
        } else {
            layoutParams.flags = i & (-17);
        }
        x21Var.getWindow().setAttributes(layoutParams);
    }
}
