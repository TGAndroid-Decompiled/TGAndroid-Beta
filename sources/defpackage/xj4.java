package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class xj4 extends zl5 {
    public final hk4 H;
    public final TextView r;
    public final wj4 s;
    public int w;
    public final rm x;
    public boolean y;

    public xj4(defpackage.hk4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj4.<init>(hk4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        hk4 hk4Var = this.H;
        if (hk4Var.getUserConfig().p()) {
            i2 = 2131750538;
        } else {
            i2 = 2131750537;
        }
        String M0 = ki6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = aje.l8;
            i3 = hk4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        wj4 wj4Var = this.s;
        if (!z2) {
            wj4Var.setEmojiColor(i3);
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
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).start();
            ViewPropertyAnimator animate2 = wj4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(h63Var).start();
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
        wj4 wj4Var = this.s;
        CharSequence m = nz3.m(charSequence, wj4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ki6.a0) {
            z2 = true;
        }
        wj4Var.c(m, z2, true);
    }
}
