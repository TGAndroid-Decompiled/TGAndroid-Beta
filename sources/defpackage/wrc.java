package defpackage;

import org.webrtc.RendererCommon;
public final class wrc implements RendererCommon.RendererEvents {
    public final esc a;

    public wrc(esc escVar) {
        this.a = escVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        pl.e3(new nnc(this, (byte) 5));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        pl.e3(new wua((byte) 14));
    }
}
