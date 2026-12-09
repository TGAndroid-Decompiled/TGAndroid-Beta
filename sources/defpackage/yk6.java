package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class yk6 extends zl2 {
    public final byte h;
    public final Object n;

    public yk6(byte b, Context context, Object obj) {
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
                ((al6) obj).h(null);
                return;
            case 1:
                ((tl6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new o28(this, (byte) 3), 260L);
                    return;
                } else {
                    passcodeActivity.u0();
                    return;
                }
            default:
                ((fgc) obj).H0();
                return;
        }
    }
}
