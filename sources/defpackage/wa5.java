package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public abstract class wa5 extends va5 {
    public final ArrayList Q;
    public boolean R;

    public wa5(boolean z) {
        super(1000, z);
        this.Q = new ArrayList(4);
        this.R = true;
    }

    public boolean A1(View view) {
        if (view instanceof hc2) {
            return !((hc2) view).getMessageObject().c4();
        }
        return false;
    }

    @Override
    public final void Y0(defpackage.xh2 r22, defpackage.oc9 r23, defpackage.j86 r24, defpackage.i86 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa5.Y0(xh2, oc9, j86, i86):void");
    }

    @Override
    public final void d1(xh2 xh2Var, int i, int i2) {
        if (i >= 0) {
            int r = r();
            if (this.v) {
                int i3 = r - 1;
                for (int i4 = i3; i4 >= 0; i4--) {
                    View q = q(i4);
                    if (q.getBottom() + ((ViewGroup.MarginLayoutParams) ((dc9) q.getLayoutParams())).bottomMargin <= i) {
                        if (q.getHeight() + q.getTop() <= i) {
                        }
                    }
                    c1(xh2Var, i3, i4);
                    return;
                }
                return;
            }
            for (int i5 = 0; i5 < r; i5++) {
                View q2 = q(i5);
                if (q2.getBottom() + ((ViewGroup.MarginLayoutParams) ((dc9) q2.getLayoutParams())).bottomMargin <= i) {
                    if (q2.getHeight() + q2.getTop() <= i) {
                    }
                }
                c1(xh2Var, 0, i5);
                return;
            }
        }
    }

    @Override
    public final boolean e() {
        return this.R;
    }

    @Override
    public final int[] p1(int i, int i2, int[] iArr) {
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        iArr[0] = 0;
        for (int i3 = 1; i3 <= i; i3++) {
            iArr[i3] = (int) Math.ceil((i3 / i) * i2);
        }
        return iArr;
    }

    @Override
    public final void v1(int i, View view, boolean z) {
        ua5 ua5Var = (ua5) view.getLayoutParams();
        Rect rect = ua5Var.b;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) ua5Var).topMargin + ((ViewGroup.MarginLayoutParams) ua5Var).bottomMargin;
        w1(cc9.s(false, this.K[ua5Var.f], i, rect.left + rect.right + ((ViewGroup.MarginLayoutParams) ua5Var).leftMargin + ((ViewGroup.MarginLayoutParams) ua5Var).rightMargin, ((ViewGroup.MarginLayoutParams) ua5Var).width), cc9.s(true, this.q.k(), this.l, i2, ((ViewGroup.MarginLayoutParams) ua5Var).height), view, z);
    }

    public abstract boolean z1(int i);
}
