package defpackage;

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;
public final class yr2 implements phe, fv2, ve, NativeLifecycleLock.NativeDisposer, b7e, k95, bl6 {
    public final byte a;

    @Override
    public final Object apply(Object obj) {
        md3.b.getClass();
        return u43.a.m((s43) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override
    public final void c(ake akeVar) {
        rmf.e("DebugViewShaderProgram", "Exception caught by errorListener.", akeVar);
    }

    @Override
    public final List d(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void invoke(Object obj) {
        ol olVar = (ol) obj;
        switch (this.a) {
            case 21:
                olVar.getClass();
                return;
            case 22:
                olVar.getClass();
                return;
            case 23:
                olVar.getClass();
                return;
            case 24:
                olVar.getClass();
                return;
            case 25:
                olVar.getClass();
                return;
            case 26:
                olVar.getClass();
                return;
            case 27:
                olVar.getClass();
                return;
            case 28:
                olVar.getClass();
                return;
            default:
                olVar.getClass();
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        dfVar.dismiss();
    }

    public yr2(byte b) {
        this.a = b;
    }

    public yr2(nl nlVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
