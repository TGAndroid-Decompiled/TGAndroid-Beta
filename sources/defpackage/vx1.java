package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class vx1 extends FrameLayout {
    public final krd a;
    public ux1 b;
    public u23 c;
    public boolean d;

    public vx1(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            u23 u23Var = new u23(getContext(), this.a);
            this.c = u23Var;
            u23Var.setReverse(this.d);
            addView(this.c, tzg.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        ux1 ux1Var = this.b;
        if (ux1Var.d == null) {
            if (!z) {
                return;
            }
            lm2 lm2Var = new lm2(an.M(18.0f), an.M(1.7f), -9079435);
            ux1Var.e = lm2Var;
            lm2Var.f = 90.0f;
            ImageView imageView = new ImageView(ux1Var.getContext());
            ux1Var.d = imageView;
            imageView.setBackground(ux1Var.e);
            ux1Var.d.setVisibility(8);
            ux1Var.addView(ux1Var.d, tzg.e(46, 46, 17));
        }
        bp0 bp0Var = ux1Var.a;
        if (!bp0Var.f && bp0Var.e == 0.0f) {
            ux1Var.e.c = -1L;
        }
        bp0Var.a(z, z2);
    }

    @Override
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
