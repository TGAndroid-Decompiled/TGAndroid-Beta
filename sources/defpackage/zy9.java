package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.webrtc.VideoFrame;
public final class zy9 extends VoIPService.ProxyVideoSink {
    public final cz9 a;

    public zy9(cz9 cz9Var) {
        this.a = cz9Var;
    }

    @Override
    public final synchronized void onFrame(VideoFrame videoFrame) {
        super.onFrame(videoFrame);
        if (this.a.r) {
            bm.f3(new jv9(this, (byte) 4));
        }
    }
}
