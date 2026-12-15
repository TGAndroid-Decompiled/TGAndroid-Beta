package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class zh8 extends FrameLayout {
    public xh8[] a;
    public gu6[] b;
    public int c;
    public yh8 d;
    public Paint e;

    public final void a(int i, gu6 gu6Var) {
        this.b[i] = gu6Var;
        xh8[] xh8VarArr = this.a;
        if (gu6Var != null) {
            qu6 qu6Var = gu6Var.d;
            xh8 xh8Var = xh8VarArr[i];
            mf0 mf0Var = (mf0) xh8Var.b;
            mf0Var.r();
            if (qu6Var != null && qu6Var.I != null) {
                mf0Var.s(qu6Var.J, qu6Var.K, true);
                boolean z = qu6Var.b;
                int i2 = qu6Var.C;
                if (z) {
                    StringBuilder l = ms9.l(i2, "vthumb://", ":");
                    l.append(qu6Var.I);
                    mf0Var.p(l.toString(), null, vxb.L4);
                } else {
                    StringBuilder l2 = ms9.l(i2, "thumb://", ":");
                    l2.append(qu6Var.I);
                    mf0Var.p(l2.toString(), null, vxb.L4);
                }
            } else {
                mf0Var.setImageDrawable(vxb.L4);
            }
            ((TextView) xh8Var.c).setText(gu6Var.c);
            ((TextView) xh8Var.d).setText(String.format("%d", Integer.valueOf(gu6Var.e.size())));
            return;
        }
        xh8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (bm.R1()) {
            M = ((bm.M(490.0f) - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((bm.q.x - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = bm.M(4.0f);
            layoutParams.leftMargin = (bm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(4.0f) + M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            xh8[] xh8VarArr = this.a;
            if (i3 < xh8VarArr.length) {
                xh8 xh8Var = xh8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                xh8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(yh8 yh8Var) {
        this.d = yh8Var;
    }
}
