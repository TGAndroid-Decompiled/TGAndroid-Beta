package defpackage;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;
public final class yk5 extends oo9 {
    public final LongSparseIntArray i3;
    public final pl5 j3;

    public yk5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.j3 = pl5Var;
        this.i3 = new LongSparseIntArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.j3.L4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        fl5 fl5Var = this.j3.P1;
        HashSet hashSet = fl5Var.I;
        pl5 pl5Var = fl5Var.L;
        HashSet hashSet2 = fl5Var.H;
        if (fl5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(fl5Var.q);
            hashSet.clear();
            hashSet.addAll(fl5Var.p);
            fl5Var.J = 0.0f;
            fl5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            yk5 yk5Var = pl5Var.I1;
            int childCount = yk5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = yk5Var.getChildAt(i6);
                pp9 J = yk5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    fl5Var.J = Math.max(fl5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    fl5Var.K = Math.min(fl5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            fl5Var.F = 0.0f;
            yk5Var.invalidate();
        }
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof wl5) {
                    wl5 wl5Var = (wl5) childAt;
                    if (childAt.isAttachedToWindow() && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.j3.A0(wl5Var, z);
                }
            }
        }
        super.setVisibility(i);
    }
}
