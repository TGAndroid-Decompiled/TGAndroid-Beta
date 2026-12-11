package defpackage;

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
public final class yg8 extends FrameLayout {
    public wg8[] a;
    public lt6[] b;
    public int c;
    public xg8 d;
    public Paint e;

    public final void a(int i, lt6 lt6Var) {
        this.b[i] = lt6Var;
        wg8[] wg8VarArr = this.a;
        if (lt6Var != null) {
            vt6 vt6Var = lt6Var.d;
            wg8 wg8Var = wg8VarArr[i];
            lf0 lf0Var = wg8Var.a;
            lf0Var.r();
            if (vt6Var != null && vt6Var.I != null) {
                lf0Var.s(vt6Var.J, vt6Var.K, true);
                boolean z = vt6Var.b;
                int i2 = vt6Var.C;
                if (z) {
                    StringBuilder m = gp9.m(i2, "vthumb://", ":");
                    m.append(vt6Var.I);
                    lf0Var.p(m.toString(), null, jwb.R4);
                } else {
                    StringBuilder m2 = gp9.m(i2, "thumb://", ":");
                    m2.append(vt6Var.I);
                    lf0Var.p(m2.toString(), null, jwb.R4);
                }
            } else {
                lf0Var.setImageDrawable(jwb.R4);
            }
            wg8Var.b.setText(lt6Var.c);
            wg8Var.c.setText(String.format("%d", Integer.valueOf(lt6Var.e.size())));
            return;
        }
        wg8VarArr[i].setVisibility(4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        View[] viewArr = this.a;
        if (am.R1()) {
            M = ((am.M(490.0f) - am.M(12.0f)) - (am.M(4.0f) * (this.c - 1))) / this.c;
        } else {
            M = ((am.q.x - am.M(12.0f)) - (am.M(4.0f) * (this.c - 1))) / this.c;
        }
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = am.M(4.0f);
            layoutParams.leftMargin = (am.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, zr8.B(4.0f, M, 1073741824));
    }

    public void setAlbumsCount(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            wg8[] wg8VarArr = this.a;
            if (i3 < wg8VarArr.length) {
                wg8 wg8Var = wg8VarArr[i3];
                if (i3 < i) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                wg8Var.setVisibility(i2);
                i3++;
            } else {
                this.c = i;
                return;
            }
        }
    }

    public void setDelegate(xg8 xg8Var) {
        this.d = xg8Var;
    }
}
