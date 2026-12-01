package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class xd8 extends FrameLayout {
    public vd8[] a;
    public hr6[] b;
    public int c;
    public wd8 d;
    public Paint e;

    public final void a(int i, hr6 hr6Var) {
        this.b[i] = hr6Var;
        vd8[] vd8VarArr = this.a;
        if (hr6Var != null) {
            rr6 rr6Var = hr6Var.d;
            vd8 vd8Var = vd8VarArr[i];
            ne0 ne0Var = vd8Var.a;
            ne0Var.r();
            if (rr6Var != null && rr6Var.I != null) {
                ne0Var.s(rr6Var.J, rr6Var.K, true);
                boolean z = rr6Var.b;
                int i2 = rr6Var.C;
                if (z) {
                    StringBuilder l = nm9.l(i2, "vthumb://", ":");
                    l.append(rr6Var.I);
                    ne0Var.p(l.toString(), null, etb.R4);
                } else {
                    StringBuilder l2 = nm9.l(i2, "thumb://", ":");
                    l2.append(rr6Var.I);
                    ne0Var.p(l2.toString(), null, etb.R4);
                }
            } else {
                ne0Var.setImageDrawable(etb.R4);
            }
            vd8Var.b.setText(hr6Var.c);
            vd8Var.c.setText(String.format("%d", Integer.valueOf(hr6Var.e.size())));
            return;
        }
        vd8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (gl.P1()) {
            M = ((gl.M(490.0f) - gl.M(12.0f)) - (gl.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((gl.q.x - gl.M(12.0f)) - (gl.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = gl.M(4.0f);
            layoutParams.leftMargin = (gl.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, zo8.E(4.0f, M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            vd8[] vd8VarArr = this.a;
            if (i3 < vd8VarArr.length) {
                vd8 vd8Var = vd8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                vd8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(wd8 wd8Var) {
        this.d = wd8Var;
    }
}
