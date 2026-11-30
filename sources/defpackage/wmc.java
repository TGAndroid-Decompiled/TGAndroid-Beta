package defpackage;

import org.webrtc.RendererCommon;
public final class wmc implements RendererCommon.RendererEvents {
    public final enc a;

    public wmc(enc encVar) {
        this.a = encVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        gl.d3(new l1c(this, (byte) 25));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        gl.d3(new bva((byte) 11));
    }
}
