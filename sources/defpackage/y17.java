package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
public final class y17 extends t17 {
    public final ImageView A;
    public final ProgressBar B;
    public final TextView C;
    public final RelativeLayout D;
    public final CheckBox E;
    public final float F;
    public final int G;
    public final h6 H;
    public final z17 I;
    public final View z;

    public y17(defpackage.z17 r4, android.view.View r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y17.<init>(z17, android.view.View):void");
    }

    public final boolean v(n27 n27Var) {
        int i;
        if (!n27Var.g()) {
            pd3 b = this.I.x.r.b(n27Var);
            if (b != null) {
                d27 d27Var = (d27) b.b;
                if (d27Var != null) {
                    i = d27Var.b;
                } else {
                    i = 1;
                }
                if (i != 3) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final void w(boolean z, boolean z2) {
        CheckBox checkBox = this.E;
        int i = 0;
        checkBox.setEnabled(false);
        this.z.setEnabled(false);
        checkBox.setChecked(z);
        if (z) {
            this.A.setVisibility(4);
            this.B.setVisibility(0);
        }
        if (z2) {
            if (z) {
                i = this.G;
            }
            this.I.D(i, this.D);
        }
    }
}
