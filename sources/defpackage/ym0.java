package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
public final class ym0 implements vhc {
    public final byte a;
    public final AtomicBoolean b;
    public final x01 c;

    public ym0(AtomicBoolean atomicBoolean, x01 x01Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = x01Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x01 x01Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    x01Var.b();
                    return;
                }
                return;
            default:
                if (!atomicBoolean.get() && x01Var != null) {
                    x01Var.b();
                    return;
                }
                return;
        }
    }
}
