package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class y86 extends RelativeLayout {
    public dx5 a;
    public boolean b;
    public final LaunchActivity c;

    public y86(LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity2);
        this.c = launchActivity;
        this.a = dx5.e;
        s15 s15Var = new s15(this, (byte) 28);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(this, s15Var);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ActionBarLayout actionBarLayout = this.c.t0;
        if (actionBarLayout != null) {
            actionBarLayout.P(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        LaunchActivity launchActivity = this.c;
        if (!launchActivity.Q0) {
            dx5 dx5Var = this.a;
            int o1 = nm.o1(measuredWidth, dx5Var.a, dx5Var.c);
            launchActivity.s0.getView().layout(0, 0, launchActivity.s0.getView().getMeasuredWidth(), launchActivity.s0.getView().getMeasuredHeight());
            launchActivity.u0.getView().layout(o1, 0, launchActivity.u0.getView().getMeasuredWidth() + o1, launchActivity.u0.getView().getMeasuredHeight());
        } else {
            launchActivity.s0.getView().layout(0, 0, launchActivity.s0.getView().getMeasuredWidth(), launchActivity.s0.getView().getMeasuredHeight());
        }
        int measuredWidth2 = (measuredWidth - launchActivity.t0.getView().getMeasuredWidth()) / 2;
        int M = nm.M(8.0f) + this.a.b;
        launchActivity.t0.getView().layout(measuredWidth2, M, launchActivity.t0.getView().getMeasuredWidth() + measuredWidth2, launchActivity.t0.getView().getMeasuredHeight() + M);
        pa1 pa1Var = launchActivity.x0;
        pa1Var.layout(0, 0, pa1Var.getMeasuredWidth(), launchActivity.x0.getMeasuredHeight());
        FrameLayout frameLayout = launchActivity.w0;
        frameLayout.layout(0, 0, frameLayout.getMeasuredWidth(), launchActivity.w0.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        this.b = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        String str = LaunchActivity.I1;
        boolean z2 = nm.E;
        LaunchActivity launchActivity = this.c;
        if (!z2 && (!nm.R1() || launchActivity.getResources().getConfiguration().orientation == 2)) {
            z = true;
        } else {
            z = false;
        }
        if (z == launchActivity.Q0 && !launchActivity.R0) {
            launchActivity.R0 = true;
            nm.h3(new xy5(this, (byte) 9));
        }
        if (!launchActivity.Q0) {
            dx5 dx5Var = this.a;
            int o1 = nm.o1(size, dx5Var.a, dx5Var.c);
            launchActivity.s0.getView().measure(View.MeasureSpec.makeMeasureSpec(o1, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            launchActivity.u0.getView().measure(View.MeasureSpec.makeMeasureSpec(size - o1, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        } else {
            launchActivity.s0.getView().measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        launchActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        launchActivity.w0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        ViewGroup view = launchActivity.t0.getView();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(500.0f), size - nm.M(16.0f)), 1073741824);
        dx5 dx5Var2 = this.a;
        view.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(((size2 - dx5Var2.b) - dx5Var2.d) - nm.M(16.0f), 1073741824));
        this.b = false;
    }

    @Override
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
