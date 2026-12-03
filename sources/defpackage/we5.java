package defpackage;

import org.webrtc.RendererCommon;
public final class we5 implements RendererCommon.RendererEvents {
    public final xe5 a;

    public we5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        pl.e3(new sc5(this.a, (byte) 5));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pl.e3(new sc5(this.a, (byte) 5));
    }
}
