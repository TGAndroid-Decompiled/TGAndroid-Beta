package defpackage;

import android.content.Context;
import org.telegram.ui.PasscodeActivity;
public final class xk6 extends zl2 {
    public final byte h;
    public final Object n;

    public xk6(byte b, Context context, Object obj) {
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
                ((zk6) obj).h(null);
                return;
            case 1:
                ((sl6) obj).h(null);
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (!passcodeActivity.F) {
                    postDelayed(new w48(this, (byte) 1), 260L);
                    return;
                } else {
                    passcodeActivity.v0();
                    return;
                }
            default:
                ((tfc) obj).D0();
                return;
        }
    }
}
