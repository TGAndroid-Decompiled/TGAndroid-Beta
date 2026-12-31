package defpackage;

import java.util.ArrayList;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xt0 implements rjf {
    public final byte a;
    public final gu0 b;

    public xt0(gu0 gu0Var, byte b) {
        this.a = b;
        this.b = gu0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                this.b.w0(false, 0L, (r0c) obj, (TwoStepVerificationActivity) obj2);
                return;
            default:
                kgf kgfVar = (kgf) obj2;
                this.b.v0((ArrayList) obj);
                return;
        }
    }
}
