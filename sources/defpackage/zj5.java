package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class zj5 extends bn9 {
    public final LongSparseIntArray j3;
    public final rk5 k3;

    public zj5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.k3 = rk5Var;
        this.j3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.k3.L4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        hk5 hk5Var = this.k3.P1;
        HashSet hashSet = hk5Var.I;
        rk5 rk5Var = hk5Var.L;
        HashSet hashSet2 = hk5Var.H;
        if (hk5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(hk5Var.q);
            hashSet.clear();
            hashSet.addAll(hk5Var.p);
            hk5Var.J = 0.0f;
            hk5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            zj5 zj5Var = rk5Var.I1;
            int childCount = zj5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = zj5Var.getChildAt(i6);
                co9 J = zj5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    hk5Var.J = Math.max(hk5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    hk5Var.K = Math.min(hk5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            hk5Var.F = 0.0f;
            zj5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof yk5) {
                    yk5 yk5Var = (yk5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.k3.y0(yk5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
