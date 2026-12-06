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
public final class wy0 extends Dialog {
    public final hz0 a;
    public final vy0 b;
    public final uy0 c;
    public final Paint d;
    public boolean e;

    public wy0(hz0 hz0Var) {
        super(hz0Var.mo18d().getContext(), 2131755352);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = hz0Var;
        iz0 mo18d = hz0Var.mo18d();
        uy0 uy0Var = new uy0(this, getContext());
        this.c = uy0Var;
        paint.setColor(svb.x0(null, svb.a7, false));
        vy0 vy0Var = new vy0(mo18d);
        this.b = vy0Var;
        setContentView(vy0Var, new ViewGroup.LayoutParams(-1, -1));
        vy0Var.addView(uy0Var, n0f.e(-1, -2, 80));
        vy0Var.setClipToPadding(false);
    }

    public static void a(hz0 hz0Var) {
        e S = LaunchActivity.S();
        if (S != null) {
            if (ul.Q1() || hz0Var.h() || ul.u1(S)) {
                wy0 wy0Var = new wy0(hz0Var);
                if (hz0Var.k(wy0Var)) {
                    vy0 vy0Var = wy0Var.b;
                    View view = (View) vy0Var.a;
                    ul.D2(view);
                    vy0Var.addView(view, n0f.e(-1, -1, 119));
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
            if4.g(e, true);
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
        ul.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        vy0 vy0Var = this.b;
        vy0Var.setFitsSystemWindows(true);
        vy0Var.setSystemUiVisibility(1792);
        vy0Var.setPadding(0, 0, 0, 0);
        vy0Var.setOnApplyWindowInsetsListener(new mt((byte) 1));
    }
}
