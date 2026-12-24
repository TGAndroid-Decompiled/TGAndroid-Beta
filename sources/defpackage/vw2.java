package defpackage;

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class vw2 implements vd, NativeLifecycleLock.NativeDisposer, xfc, gf6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        fb3.b.getClass();
        return s23.a.t((q23) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        switch (this.a) {
            case 17:
                pkVar.getClass();
                return;
            case 18:
                pkVar.getClass();
                return;
            case 19:
                pkVar.getClass();
                return;
            case 20:
                pkVar.getClass();
                return;
            case 21:
                pkVar.getClass();
                return;
            case 22:
                pkVar.getClass();
                return;
            case 23:
                pkVar.getClass();
                return;
            case 24:
                pkVar.getClass();
                return;
            case 25:
                pkVar.getClass();
                return;
            case 26:
                pkVar.getClass();
                return;
            case 27:
                pkVar.getClass();
                return;
            case 28:
                pkVar.getClass();
                return;
            default:
                pkVar.getClass();
                return;
        }
    }

    @Override
    public final void u(de deVar, int i) {
        deVar.dismiss();
    }

    public vw2(byte b) {
        this.a = b;
    }
}
