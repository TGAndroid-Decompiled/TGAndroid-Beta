package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class zg4 extends li5 {
    public final lh4 E;
    public final TextView r;
    public final yg4 s;
    public int w;
    public final kl x;
    public boolean y;

    public zg4(defpackage.lh4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg4.<init>(lh4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        lh4 lh4Var = this.E;
        if (lh4Var.getUserConfig().p()) {
            i2 = 2131750572;
        } else {
            i2 = 2131750571;
        }
        String M0 = ue6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = etb.r8;
            i3 = lh4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        yg4 yg4Var = this.s;
        if (!z2) {
            yg4Var.setEmojiColor(i3);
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
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).start();
            ViewPropertyAnimator animate2 = yg4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(q53Var).start();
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
        yg4 yg4Var = this.s;
        CharSequence m = yw3.m(charSequence, yg4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !ue6.a0) {
            z2 = true;
        }
        yg4Var.c(m, z2, true);
    }
}
