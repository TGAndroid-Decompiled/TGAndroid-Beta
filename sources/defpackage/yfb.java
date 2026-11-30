package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class yfb extends vk5 {
    public final jgb d;

    public yfb(jgb jgbVar, Context context) {
        super(context);
        this.d = jgbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        jgb jgbVar = this.d;
        t98 currentPeerView = jgbVar.o0.getCurrentPeerView();
        y7a y7aVar = jgbVar.x;
        if (y7aVar != null && currentPeerView != null) {
            z88 z88Var = currentPeerView.S0;
            y7aVar.setOffset(jgbVar.f0);
            int i = (jgbVar.x.f > 1.0f ? 1 : (jgbVar.x.f == 1.0f ? 0 : -1));
            zfb zfbVar = jgbVar.o0;
            if (i == 0) {
                zfbVar.setVisibility(4);
            } else {
                zfbVar.setVisibility(0);
            }
            jgbVar.o0.B();
            float top = z88Var.getTop() + currentPeerView.getTop();
            float f2 = jgbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (z88Var.getMeasuredHeight() > 0) {
                jgbVar.q1 = z88Var.getMeasuredHeight();
            }
            float S1 = hl.S1(1.0f, jgbVar.x.n / jgbVar.q1, f2);
            jgbVar.o0.setPivotY(top);
            jgbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            jgbVar.o0.setScaleX(S1);
            jgbVar.o0.setScaleY(S1);
            currentPeerView.L2 = true;
            if (jgbVar.f0 == 0.0f) {
                currentPeerView.S0(0.0f, 0.0f, null);
            } else {
                currentPeerView.S0(f2, S1, jgbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.o1.b = (int) hl.S1(10.0f, 6.0f / f, jgbVar.x.f);
            z88Var.invalidateOutline();
            jgbVar.o0.setTranslationY((jgbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            jgbVar.d1.setTranslationY(((currentPeerView.S0.getY() + currentPeerView.getY()) - jgbVar.d1.getTop()) - hl.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        jgb jgbVar = this.d;
        if (!jgbVar.b || jgbVar.c) {
            View rootView = getRootView();
            Rect rect = hl.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = hl.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - hl.p1(rootView)) - (rect.bottom - rect.top));
            }
            jgbVar.g(i4);
            size += jgbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        zfb zfbVar = jgbVar.o0;
        if (size > i5) {
            zfbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            zfbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        jgbVar.z0.getLayoutParams().height = size + 1;
        jgbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) jgbVar.z0.getLayoutParams()).topMargin = hl.m;
        super.onMeasure(i, i2);
    }
}
