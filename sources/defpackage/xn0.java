package defpackage;

import android.text.SpannableStringBuilder;
public final class xn0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public xn0(SpannableStringBuilder spannableStringBuilder, byte b) {
        this.a = b;
        this.b = spannableStringBuilder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        switch (b) {
            case 0:
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                e41 I = g18.h().I(2131623990, ki6.M0(2131749494, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}
