package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class xj6 implements fw2 {
    public final byte a;
    public final ek6 b;

    public xj6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ek6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                ek6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new vj6(ek6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new yj6(ek6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new glc((byte) 25, ek6Var, true));
                return;
        }
    }
}
