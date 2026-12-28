package defpackage;

import org.webrtc.RendererCommon;
public final class yh5 implements RendererCommon.RendererEvents {
    public final zh5 a;

    public yh5(zh5 zh5Var) {
        this.a = zh5Var;
    }

    @Override
    public final void onFirstFrameRendered() {
        nm.h3(new r45(this.a, (byte) 17));
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
        nm.h3(new r45(this.a, (byte) 17));
    }
}
