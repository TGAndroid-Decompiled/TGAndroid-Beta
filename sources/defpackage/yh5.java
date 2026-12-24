package defpackage;

import org.webrtc.RendererCommon;
public final class yh5 implements RendererCommon.RendererEvents {
    public final zh5 a;

    public yh5(zh5 zh5Var) {
        this.a = zh5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        bm.g3(new ya5(this.a, (byte) 9));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        bm.g3(new ya5(this.a, (byte) 9));
    }
}
