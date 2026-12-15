package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class vy9 extends VoIPService.ProxyVideoSink {
    public final yy9 a;

    public vy9(yy9 yy9Var) {
        this.a = yy9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            bm.f3(new fv9(this, (byte) 4));
        }
    }
}
