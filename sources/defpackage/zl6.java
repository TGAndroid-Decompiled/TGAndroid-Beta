package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class zl6 extends ul2 {
    public final byte h;
    public final Object n;

    public zl6(byte b, Context context, Object obj) {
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
                ((bm6) obj).h(null);
                return;
            case 1:
                ((tm6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.I) {
                    postDelayed(new su7(this, (byte) 13), 260L);
                    return;
                } else {
                    passcodeActivity.C0();
                    return;
                }
            default:
                ((q2f) obj).K0();
                return;
        }
    }
}
