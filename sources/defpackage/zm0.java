package defpackage;

import android.text.SpannableStringBuilder;
public final class zm0 implements Runnable {
    public final byte a;
    public final SpannableStringBuilder b;

    public zm0(SpannableStringBuilder spannableStringBuilder, byte b) {
        this.a = b;
        this.b = spannableStringBuilder;
    }

    @Override
    public final void run() {
        byte b = this.a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        switch (b) {
            case 0:
                p31 Y = p31.Y();
                if (Y != null) {
                    Y.Q(2131624029, 30, spannableStringBuilder).j();
                    return;
                }
                return;
            default:
                h31 I = zw7.h().I(2131623990, ue6.M0(2131749519, null), spannableStringBuilder);
                I.u = true;
                I.j();
                return;
        }
    }
}
