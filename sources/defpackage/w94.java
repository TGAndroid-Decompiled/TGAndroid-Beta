package defpackage;

import android.os.Bundle;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class w94 implements af6, g05, ov2, NativeLifecycleLock.NativePointerCallable, ux4 {
    public final byte a;
    public final boolean b;

    public w94(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final o41 a(v41 v41Var) {
        return v41Var.k(this.b);
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        sq8 sq8Var = (sq8) obj;
        switch (b) {
            case 3:
                sq8Var.V(z);
                return;
            case 4:
                sq8Var.o0(z);
                return;
            default:
                sq8Var.v(z);
                return;
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setEnabled$3;
        lambda$setEnabled$3 = MediaStreamTrack.lambda$setEnabled$3(this.b, j);
        return lambda$setEnabled$3;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        fq8 fq8Var = (fq8) obj;
        switch (b) {
            case 0:
                fq8Var.v(z);
                return;
            default:
                fq8Var.h(z);
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        Bundle m = eu2.m("afterSignup", this.b);
        yq6 yq6Var = new yq6();
        yq6Var.B0(m);
        return yq6Var;
    }
}
