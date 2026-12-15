package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class zi4 extends tl5 {
    public final kj4 E;
    public final TextView r;
    public final yi4 s;
    public int w;
    public final fm x;
    public boolean y;

    public zi4(defpackage.kj4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi4.<init>(kj4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        kj4 kj4Var = this.E;
        if (kj4Var.getUserConfig().p()) {
            i2 = 2131750574;
        } else {
            i2 = 2131750573;
        }
        String M0 = fi6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = vxb.l8;
            i3 = kj4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        yi4 yi4Var = this.s;
        if (!z2) {
            yi4Var.setEmojiColor(i3);
        }
        if (!z) {
            this.x.a(this.w, true);
        }
        if (z2 != this.y) {
            this.y = z2;
            ViewPropertyAnimator animate = textView.animate();
            float f2 = 0.0f;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f).setDuration(320L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).start();
            ViewPropertyAnimator animate2 = yi4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(f73Var).start();
        }
    }

    public final void e(CharSequence charSequence, boolean z) {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z2 = false;
        if (charSequence.length() > 12) {
            charSequence = charSequence.subSequence(0, 12);
        }
        yi4 yi4Var = this.s;
        CharSequence m = oy3.m(charSequence, yi4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !fi6.a0) {
            z2 = true;
        }
        yi4Var.c(m, z2, true);
    }
}
