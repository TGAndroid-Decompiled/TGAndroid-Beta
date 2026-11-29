package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class z5f {
    public final tb4 a;
    public final AtomicLong b;

    public z5f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new z15(context, tb4.o, new knb("mlkit:vision"), y15.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new z15(context, tb4.o, new knb("mlkit:natural_language"), y15.c);
                return;
        }
    }
}
