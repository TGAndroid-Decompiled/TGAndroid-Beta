package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class wn4 extends xr5 {
    public final go4 H;
    public final TextView r;
    public final vn4 s;
    public int w;
    public final gn x;
    public boolean y;

    public wn4(defpackage.go4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn4.<init>(go4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        go4 go4Var = this.H;
        if (go4Var.getUserConfig().p()) {
            i2 = 2131750538;
        } else {
            i2 = 2131750537;
        }
        String M0 = xo6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = l8c.l8;
            i3 = go4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        vn4 vn4Var = this.s;
        if (!z2) {
            vn4Var.setEmojiColor(i3);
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
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).start();
            ViewPropertyAnimator animate2 = vn4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(m93Var).start();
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
        vn4 vn4Var = this.s;
        CharSequence m = u24.m(charSequence, vn4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !xo6.a0) {
            z2 = true;
        }
        vn4Var.c(m, z2, true);
    }
}
