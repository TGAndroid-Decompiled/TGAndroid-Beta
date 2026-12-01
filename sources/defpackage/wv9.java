package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class wv9 implements VideoSink {
    public volatile vi8 a;
    public volatile jrc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final r89 f = new r89(this, (byte) 27);
    public final zv9 h;

    public wv9(zv9 zv9Var) {
        this.h = zv9Var;
    }

    public final boolean a(long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.e < j) {
            if (elapsedRealtime - j >= 700) {
                return false;
            }
            return true;
        } else if (elapsedRealtime - this.e >= 5000) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.e > 5000) {
            z = true;
        } else {
            z = false;
        }
        this.e = elapsedRealtime;
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        if (rotatedWidth != this.c || rotatedHeight != this.d || z) {
            this.c = rotatedWidth;
            this.d = rotatedHeight;
            gl.d3(this.f);
        }
        vi8 vi8Var = this.a;
        jrc jrcVar = this.b;
        if (vi8Var != null) {
            vi8Var.onFrame(videoFrame);
        }
        if (jrcVar != null) {
            jrcVar.onFrame(videoFrame);
        }
    }
}
