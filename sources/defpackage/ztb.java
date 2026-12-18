package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class ztb extends wt5 {
    public final kub d;

    public ztb(kub kubVar, Context context) {
        super(context);
        this.d = kubVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        kub kubVar = this.d;
        xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
        bla blaVar = kubVar.x;
        if (blaVar != null && currentPeerView != null) {
            el8 el8Var = currentPeerView.G0;
            blaVar.setOffset(kubVar.i0);
            int i = (kubVar.x.f > 1.0f ? 1 : (kubVar.x.f == 1.0f ? 0 : -1));
            aub aubVar = kubVar.r0;
            if (i == 0) {
                aubVar.setVisibility(4);
            } else {
                aubVar.setVisibility(0);
            }
            kubVar.r0.B();
            float top = el8Var.getTop() + currentPeerView.getTop();
            float f2 = kubVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (el8Var.getMeasuredHeight() > 0) {
                kubVar.t1 = el8Var.getMeasuredHeight();
            }
            float U1 = cm.U1(1.0f, kubVar.x.n / kubVar.t1, f2);
            kubVar.r0.setPivotY(top);
            kubVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            kubVar.r0.setScaleX(U1);
            kubVar.r0.setScaleY(U1);
            currentPeerView.z2 = true;
            if (kubVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, U1, kubVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) cm.U1(10.0f, 6.0f / f, kubVar.x.f);
            el8Var.invalidateOutline();
            kubVar.r0.setTranslationY((kubVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            kubVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - kubVar.g1.getTop()) - cm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        kub kubVar = this.d;
        if (!kubVar.b || kubVar.c) {
            View rootView = getRootView();
            Rect rect = cm.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = cm.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - cm.r1(rootView)) - (rect.bottom - rect.top));
            }
            kubVar.g(i4);
            size += kubVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        aub aubVar = kubVar.r0;
        if (size > i5) {
            aubVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            aubVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        kubVar.C0.getLayoutParams().height = size + 1;
        kubVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) kubVar.C0.getLayoutParams()).topMargin = cm.m;
        super.onMeasure(i, i2);
    }
}
