package defpackage;

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class wn2 implements xjf, br2, te, NativeLifecycleLock.NativeDisposer, q9f, p25, mb6 {
    public final byte a;

    @Override
    public final List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override
    public final Object apply(Object obj) {
        c93.b.getClass();
        return l03.a.m((j03) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void d(kmf kmfVar) {
        log.e("DebugViewShaderProgram", "Exception caught by errorListener.", kmfVar);
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void invoke(Object obj) {
        dl dlVar = (dl) obj;
        switch (this.a) {
            case 21:
                dlVar.getClass();
                return;
            case 22:
                dlVar.getClass();
                return;
            case 23:
                dlVar.getClass();
                return;
            case 24:
                dlVar.getClass();
                return;
            case 25:
                dlVar.getClass();
                return;
            case 26:
                dlVar.getClass();
                return;
            case 27:
                dlVar.getClass();
                return;
            case 28:
                dlVar.getClass();
                return;
            default:
                dlVar.getClass();
                return;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        bfVar.dismiss();
    }

    public wn2(byte b) {
        this.a = b;
    }
}
