package defpackage;

import org.webrtc.RendererCommon;
public final class yb5 implements RendererCommon.RendererEvents {
    public final zb5 a;

    public yb5(zb5 zb5Var) {
        this.a = zb5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new ib5(this.a, (byte) 1));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new ib5(this.a, (byte) 1));
    }
}
