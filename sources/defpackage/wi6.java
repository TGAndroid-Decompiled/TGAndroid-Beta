package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class wi6 implements tv2 {
    public final byte a;
    public final dj6 b;

    public wi6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                dj6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                dj6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new ui6(dj6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new xi6(dj6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new cjc((byte) 25, dj6Var, true));
                return;
        }
    }
}
