package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class z1a implements VideoSink {
    public volatile xo8 a;
    public volatile b0d b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final gx9 f = new gx9(this, (byte) 8);
    public final c2a h;

    public z1a(c2a c2aVar) {
        this.h = c2aVar;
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
            bm.g3(this.f);
        }
        xo8 xo8Var = this.a;
        b0d b0dVar = this.b;
        if (xo8Var != null) {
            xo8Var.onFrame(videoFrame);
        }
        if (b0dVar != null) {
            b0dVar.onFrame(videoFrame);
        }
    }
}
