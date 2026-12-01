package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class zv9 implements VideoSink {
    public volatile yi8 a;
    public volatile mrc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ba9 f = new ba9(this, (byte) 25);
    public final cw9 h;

    public zv9(cw9 cw9Var) {
        this.h = cw9Var;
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
        yi8 yi8Var = this.a;
        mrc mrcVar = this.b;
        if (yi8Var != null) {
            yi8Var.onFrame(videoFrame);
        }
        if (mrcVar != null) {
            mrcVar.onFrame(videoFrame);
        }
    }
}
