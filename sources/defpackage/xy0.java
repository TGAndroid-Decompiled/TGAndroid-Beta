package defpackage;

import android.app.Dialog;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xy0 extends Dialog {
    public final jz0 a;
    public final wy0 b;
    public final vy0 c;
    public final Paint d;
    public boolean e;

    public xy0(jz0 jz0Var) {
        super(jz0Var.mo24d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = jz0Var;
        kz0 mo24d = jz0Var.mo24d();
        vy0 vy0Var = new vy0(this, getContext());
        this.c = vy0Var;
        paint.setColor(ave.v0(null, ave.U6, false));
        wy0 wy0Var = new wy0(mo24d);
        this.b = wy0Var;
        setContentView(wy0Var, new ViewGroup.LayoutParams(-1, -1));
        wy0Var.addView(vy0Var, g2i.e(-1, -2, 80));
        wy0Var.setClipToPadding(false);
    }

    public static void a(jz0 jz0Var) {
        e T = LaunchActivity.T();
        if (T != null) {
            if (pm.S1() || jz0Var.i() || pm.w1(T)) {
                xy0 xy0Var = new xy0(jz0Var);
                if (jz0Var.k(xy0Var)) {
                    wy0 wy0Var = xy0Var.b;
                    View view = (View) wy0Var.a;
                    pm.F2(view);
                    wy0Var.addView(view, g2i.e(-1, -1, 119));
                }
            }
        }
    }

    public static WindowInsets c(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        view.setPadding(0, 0, 0, windowInsets.getSystemWindowInsetBottom());
        if (Build.VERSION.SDK_INT >= 30) {
            windowInsets2 = WindowInsets.CONSUMED;
            return windowInsets2;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void b() {
        this.a.k(null);
        if (!this.e) {
            return;
        }
        this.e = false;
        try {
            super.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void dismiss() {
        this.a.a(false);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        window.setWindowAnimations(2131755178);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        attributes.softInputMode = 16;
        attributes.height = -1;
        pm.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        wy0 wy0Var = this.b;
        wy0Var.setFitsSystemWindows(true);
        wy0Var.setSystemUiVisibility(1792);
        wy0Var.setPadding(0, 0, 0, 0);
        wy0Var.setOnApplyWindowInsetsListener(new gu((byte) 1));
    }
}
