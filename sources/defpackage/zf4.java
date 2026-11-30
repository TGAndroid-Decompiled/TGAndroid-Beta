package defpackage;

import android.view.ViewPropertyAnimator;
import android.widget.TextView;
public final class zf4 extends kg5 {
    public final kg4 E;
    public final TextView r;
    public final yf4 s;
    public int w;
    public final kl x;
    public boolean y;

    public zf4(defpackage.kg4 r12, android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zf4.<init>(kg4, android.content.Context):void");
    }

    public final void d(int i, boolean z) {
        int i2;
        boolean z2;
        float f;
        kg4 kg4Var = this.E;
        if (kg4Var.getUserConfig().p()) {
            i2 = 2131750572;
        } else {
            i2 = 2131750571;
        }
        String M0 = sc6.M0(i2, null);
        TextView textView = this.r;
        textView.setText(M0);
        int i3 = 0;
        if (i < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            int[] iArr = pqb.r8;
            i3 = kg4Var.getThemedColor(iArr[i % iArr.length]);
        }
        this.w = i3;
        yf4 yf4Var = this.s;
        if (!z2) {
            yf4Var.setEmojiColor(i3);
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
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            ViewPropertyAnimator animate2 = yf4Var.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).setDuration(320L).setInterpolator(t43Var).start();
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
        yf4 yf4Var = this.s;
        CharSequence m = yv3.m(charSequence, yf4Var.getPaint().getFontMetricsInt(), false, null, 0);
        if (z && !sc6.a0) {
            z2 = true;
        }
        yf4Var.c(m, z2, true);
    }
}
