package defpackage;

import android.content.Context;
import android.view.View;
public final class zp6 extends j5b implements sy7 {
    public final gh9 a0;
    public boolean b0;
    public final bq6 c0;

    public zp6(bq6 bq6Var, Context context) {
        super(context, null);
        this.c0 = bq6Var;
        this.b0 = true;
        this.a0 = new gh9((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        up6 up6Var;
        bq6 bq6Var = this.c0;
        try {
            if (view == bq6Var.U && (up6Var = bq6Var.U0) != null && up6Var.isAttachedToWindow()) {
                un9 currentListView = bq6Var.U0.getCurrentListView();
                int top = bq6Var.U0.getTop();
                if (currentListView != null && top == 0) {
                    iArr[1] = i4;
                    currentListView.scrollBy(0, i4);
                }
            }
        } catch (Throwable th) {
            rk4.g(th, true);
            cn.g3(new q46(this, (byte) 17));
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.c0.U0 != null && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bq6 bq6Var = this.c0;
        if (z) {
            bq6Var.v0(this.b0);
            this.b0 = false;
            return;
        }
        bq6Var.V0(true);
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp6.r(android.view.View, int, int, int[], int):void");
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
