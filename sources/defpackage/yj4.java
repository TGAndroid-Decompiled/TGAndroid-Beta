package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class yj4 extends bm5 {
    public final ik4 H;
    public final TextView r;
    public final xj4 s;
    public int w;
    public final rm x;
    public boolean y;

    public yj4(defpackage.ik4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj4.<init>(ik4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        ik4 ik4Var = this.H;
        if (ik4Var.getUserConfig().p()) {
            i2 = 2131750538;
        } else {
            i2 = 2131750537;
        }
        String M0 = fj6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = yle.l8;
            i3 = ik4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        xj4 xj4Var = this.s;
        if (!z2) {
            xj4Var.setEmojiColor(i3);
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
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).start();
            ViewPropertyAnimator animate2 = xj4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(i63Var).start();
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
        xj4 xj4Var = this.s;
        CharSequence m = oz3.m(charSequence, xj4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !fj6.a0) {
            z2 = true;
        }
        xj4Var.c(m, z2, true);
    }
}
