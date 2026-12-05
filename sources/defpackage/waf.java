package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class waf {
    public final sd4 a;
    public final AtomicLong b;

    public waf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new a45(context, sd4.o, new urb("mlkit:vision"), z35.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new a45(context, sd4.o, new urb("mlkit:natural_language"), z35.c);
                return;
        }
    }
}
