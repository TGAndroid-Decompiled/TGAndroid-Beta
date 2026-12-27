package defpackage;

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class z8a implements VideoSink {
    public volatile fv8 a;
    public volatile wse b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ay9 f = new ay9(this, (byte) 15);
    public final c9a h;

    public z8a(c9a c9aVar) {
        this.h = c9aVar;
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
            an.h3(this.f);
        }
        fv8 fv8Var = this.a;
        wse wseVar = this.b;
        if (fv8Var != null) {
            fv8Var.onFrame(videoFrame);
        }
        if (wseVar != null) {
            wseVar.onFrame(videoFrame);
        }
    }
}
