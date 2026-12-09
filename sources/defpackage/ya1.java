package defpackage;

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class ya1 implements VideoSink {
    public final byte a;
    public final ViewGroup b;

    public ya1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        switch (this.a) {
            case 0:
                if (SystemClock.elapsedRealtime() - ((za1) this.b).r > 1000) {
                    z = true;
                } else {
                    z = false;
                }
                ((za1) this.b).r = SystemClock.elapsedRealtime();
                ((za1) this.b).s = videoFrame.getRotatedWidth();
                ((za1) this.b).w = videoFrame.getRotatedHeight();
                ((za1) this.b).b.d.onFrame(videoFrame);
                if (z && !((za1) this.b).x) {
                    ((za1) this.b).x = true;
                    bm.f3(((za1) this.b).y);
                    return;
                }
                return;
            default:
                ((og5) this.b).s = SystemClock.elapsedRealtime();
                ((og5) this.b).w = videoFrame.getRotatedWidth();
                ((og5) this.b).x = videoFrame.getRotatedHeight();
                yuc yucVar = ((og5) this.b).c;
                if (yucVar != null) {
                    yucVar.d.onFrame(videoFrame);
                    return;
                }
                return;
        }
    }
}
