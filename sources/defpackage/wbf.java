package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class wbf {
    public final ae4 a;
    public final AtomicLong b;

    public wbf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new k55(context, ae4.o, new xsb("mlkit:vision"), j55.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new k55(context, ae4.o, new xsb("mlkit:natural_language"), j55.c);
                return;
        }
    }
}
