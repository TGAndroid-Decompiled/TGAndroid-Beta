package defpackage;

import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.TimestampAligner;
public final class y60 implements bl6, fy2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final long b;

    public y60(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ((kx8) obj).c(this.b);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$0;
        Long lambda$translateTimestamp$0;
        switch (this.a) {
            case 2:
                return MediaStream.m(this.b, j);
            case 3:
                return MediaStream.f(this.b, j);
            case 4:
                return MediaStream.k(this.b, j);
            case 5:
                lambda$setTrack$0 = RtpSender.lambda$setTrack$0(this.b, j);
                return lambda$setTrack$0;
            default:
                lambda$translateTimestamp$0 = TimestampAligner.lambda$translateTimestamp$0(this.b, j);
                return lambda$translateTimestamp$0;
        }
    }

    @Override
    public final void invoke(Object obj) {
        m60 m60Var;
        mf3 mf3Var = (mf3) obj;
        of3 of3Var = mf3Var.a;
        if (mf3Var == of3Var.j && (m60Var = of3Var.n) != null) {
            m60Var.n(this.b);
        }
    }
}
