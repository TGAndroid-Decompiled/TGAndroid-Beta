package defpackage;

import android.text.SpannableStringBuilder;
public final class wn0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public wn0(SpannableStringBuilder spannableStringBuilder, byte b) {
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
                e41 I = o08.h().I(2131623990, kh6.M0(2131749511, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}
