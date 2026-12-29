package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x48 extends Dialog implements hr5 {
    public final ActionBarLayout a;
    public final FrameLayout b;
    public final r98 c;

    public x48(Context context) {
        super(context, 2131755352);
        ActionBarLayout actionBarLayout = new ActionBarLayout(context, false);
        this.a = actionBarLayout;
        actionBarLayout.setFragmentStack(new ArrayList());
        ir5 ir5Var = new ir5(new hw0(this, (byte) 7));
        ir5Var.c = true;
        actionBarLayout.R(ir5Var);
        actionBarLayout.setDelegate(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(actionBarLayout.getView(), new FrameLayout.LayoutParams(-1, -1, 17));
        if (nm.S1() && !nm.E && !nm.R1()) {
            frameLayout.setBackgroundColor(-1728053248);
            frameLayout.setOnClickListener(new cr6(this, (byte) 8));
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            cc7.b(actionBarLayout.getView());
        }
        r98 r98Var = new r98(context);
        this.c = r98Var;
        frameLayout.addView(r98Var, euh.c(-1.0f, -1));
        setContentView(frameLayout);
    }

    public final void c(e eVar) {
        boolean z;
        if (nm.S1() && !nm.E && !nm.R1()) {
            z = true;
        } else {
            z = false;
        }
        this.a.T(eVar, z);
    }

    @Override
    public final void e(int[] iArr) {
        if (nm.S1() && !nm.E && !nm.R1()) {
            iArr[0] = View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(530.0f), View.MeasureSpec.getSize(iArr[0])), 1073741824);
            iArr[1] = View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(528.0f), View.MeasureSpec.getSize(iArr[1])), 1073741824);
        }
    }

    @Override
    public final boolean h(e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() <= 1) {
            dismiss();
        }
        return true;
    }

    @Override
    public final boolean l(ActionBarLayout actionBarLayout, ir5 ir5Var) {
        e eVar = ir5Var.a;
        return true;
    }

    @Override
    public final void onBackPressed() {
        if (this.c.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
                return;
            }
            return;
        }
        ActionBarLayout actionBarLayout = this.a;
        actionBarLayout.F();
        if (actionBarLayout.getFragmentStack().size() <= 1) {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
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
        boolean z = true;
        if (i >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        boolean S1 = nm.S1();
        FrameLayout frameLayout = this.b;
        if (S1 && !nm.E && !nm.R1()) {
            frameLayout.setSystemUiVisibility(1280);
            frameLayout.setOnApplyWindowInsetsListener(new fu((byte) 2));
        } else {
            frameLayout.setSystemUiVisibility(1792);
        }
        if (i >= 26) {
            if (so2.h(yle.v0(null, yle.X5, true)) < 0.9d) {
                z = false;
            }
            nm.n3(this, z);
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).D0.add(this.c);
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).D0.remove(this.c);
        }
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
