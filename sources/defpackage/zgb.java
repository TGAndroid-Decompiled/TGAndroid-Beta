package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class zgb extends sl5 {
    public final khb d;

    public zgb(khb khbVar, Context context) {
        super(context);
        this.d = khbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        khb khbVar = this.d;
        ua8 currentPeerView = khbVar.o0.getCurrentPeerView();
        y8a y8aVar = khbVar.x;
        if (y8aVar != null && currentPeerView != null) {
            z98 z98Var = currentPeerView.S0;
            y8aVar.setOffset(khbVar.f0);
            int i = (khbVar.x.f > 1.0f ? 1 : (khbVar.x.f == 1.0f ? 0 : -1));
            ahb ahbVar = khbVar.o0;
            if (i == 0) {
                ahbVar.setVisibility(4);
            } else {
                ahbVar.setVisibility(0);
            }
            khbVar.o0.B();
            float top = z98Var.getTop() + currentPeerView.getTop();
            float f2 = khbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (z98Var.getMeasuredHeight() > 0) {
                khbVar.q1 = z98Var.getMeasuredHeight();
            }
            float S1 = gl.S1(1.0f, khbVar.x.n / khbVar.q1, f2);
            khbVar.o0.setPivotY(top);
            khbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            khbVar.o0.setScaleX(S1);
            khbVar.o0.setScaleY(S1);
            currentPeerView.L2 = true;
            if (khbVar.f0 == 0.0f) {
                currentPeerView.S0(0.0f, 0.0f, null);
            } else {
                currentPeerView.S0(f2, S1, khbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.o1.b = (int) gl.S1(10.0f, 6.0f / f, khbVar.x.f);
            z98Var.invalidateOutline();
            khbVar.o0.setTranslationY((khbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            khbVar.d1.setTranslationY(((currentPeerView.S0.getY() + currentPeerView.getY()) - khbVar.d1.getTop()) - gl.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        khb khbVar = this.d;
        if (!khbVar.b || khbVar.c) {
            View rootView = getRootView();
            Rect rect = gl.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = gl.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - gl.p1(rootView)) - (rect.bottom - rect.top));
            }
            khbVar.g(i4);
            size += khbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        ahb ahbVar = khbVar.o0;
        if (size > i5) {
            ahbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            ahbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        khbVar.z0.getLayoutParams().height = size + 1;
        khbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) khbVar.z0.getLayoutParams()).topMargin = gl.m;
        super.onMeasure(i, i2);
    }
}
