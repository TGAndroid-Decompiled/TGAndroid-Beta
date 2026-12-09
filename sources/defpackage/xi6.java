package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class xi6 implements vv2 {
    public final byte a;
    public final ej6 b;

    public xi6(ej6 ej6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ej6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                ej6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new vi6(ej6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new yi6(ej6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new mjc((byte) 25, ej6Var, true));
                return;
        }
    }
}
