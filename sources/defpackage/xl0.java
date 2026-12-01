package defpackage;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class xl0 implements yl0, fb6, a17, ru2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final int b;
    public final int c;

    public xl0(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        switch (this.a) {
            case 4:
                ((el8) obj).J(this.b, this.c);
                return;
            default:
                ((el8) obj).s0(this.b, this.c);
                return;
        }
    }

    @Override
    public final void b(zz6 zz6Var, int i) {
        zz6Var.c(i, this.b, this.c);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$startAecDump$10;
        lambda$startAecDump$10 = PeerConnectionFactory.lambda$startAecDump$10(this.b, this.c, j);
        return lambda$startAecDump$10;
    }

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((rk8) obj).M(this.b, this.c);
                return;
            default:
                ((rk8) obj).M(this.b, this.c);
                return;
        }
    }

    @Override
    public final int m(atb atbVar, boolean z) {
        if (z) {
            return this.b;
        }
        return this.c;
    }
}
