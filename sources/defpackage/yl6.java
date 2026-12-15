package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class yl6 extends lm2 {
    public final byte h;
    public final Object n;

    public yl6(byte b, Context context, Object obj) {
        super(context);
        this.h = b;
        this.n = obj;
    }

    @Override
    public final void a() {
        byte b = this.h;
        Object obj = this.n;
        switch (b) {
            case 0:
                ((am6) obj).h(null);
                return;
            case 1:
                ((tm6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new j28(this, (byte) 4), 260L);
                    return;
                } else {
                    passcodeActivity.v0();
                    return;
                }
            default:
                ((xhc) obj).D0();
                return;
        }
    }
}
