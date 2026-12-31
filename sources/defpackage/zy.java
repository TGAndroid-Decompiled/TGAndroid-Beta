package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class zy implements oq6 {
    public final MediaCodec a;
    public final cz b;
    public final qq6 c;
    public final hm6 d;
    public boolean e;
    public byte f = 0;

    public zy(MediaCodec mediaCodec, HandlerThread handlerThread, qq6 qq6Var, hm6 hm6Var) {
        this.a = mediaCodec;
        this.b = new cz(handlerThread);
        this.c = qq6Var;
        this.d = hm6Var;
    }

    public static String o(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override
    public final void a(int i, p43 p43Var, long j, int i2) {
        this.c.a(i, p43Var, j, i2);
    }

    @Override
    public final void b(int i, int i2, int i3, long j) {
        this.c.b(i, i2, i3, j);
    }

    @Override
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override
    public final boolean d(b93 b93Var) {
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.o = b93Var;
        }
        return true;
    }

    @Override
    public final void e() {
        this.a.detachOutputSurface();
    }

    @Override
    public final void f(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final void flush() {
        this.c.flush();
        this.a.flush();
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.l++;
            Handler handler = czVar.c;
            String str = pjf.a;
            handler.post(new b1(czVar, (byte) 29));
        }
        this.a.start();
    }

    @Override
    public final int g() {
        boolean z;
        this.c.G();
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.b();
            boolean z2 = false;
            if (czVar.l <= 0 && !czVar.m) {
                z = false;
            } else {
                z = true;
            }
            int i = -1;
            if (z) {
                return -1;
            }
            ep epVar = czVar.d;
            int i2 = epVar.c;
            int i3 = epVar.d;
            if (i2 == i3) {
                z2 = true;
            }
            if (!z2) {
                if (i2 != i3) {
                    i = epVar.b[i2];
                    epVar.c = (i2 + 1) & epVar.e;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            return i;
        }
    }

    @Override
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        cz czVar = this.b;
        synchronized (czVar.a) {
            mediaFormat = czVar.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        boolean z;
        this.c.G();
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.b();
            boolean z2 = false;
            if (czVar.l <= 0 && !czVar.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return -1;
            }
            ep epVar = czVar.e;
            int i = epVar.c;
            int i2 = epVar.d;
            if (i == i2) {
                z2 = true;
            }
            if (z2) {
                return -1;
            }
            if (i != i2) {
                int i3 = epVar.b[i];
                epVar.c = (i + 1) & epVar.e;
                if (i3 >= 0) {
                    czVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) czVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    czVar.h = (MediaFormat) czVar.g.remove();
                }
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    @Override
    public final void i(eye eyeVar) {
        cz czVar = this.b;
        synchronized (czVar.a) {
            czVar.b();
            this.c.G();
            eyeVar.run();
        }
    }

    @Override
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override
    public final void m(fr6 fr6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new wy(this, fr6Var, (byte) 0), handler);
    }

    @Override
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    public final void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        boolean z;
        hm6 hm6Var;
        cz czVar = this.b;
        HandlerThread handlerThread = czVar.b;
        if (czVar.c == null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.a;
        mediaCodec.setCallback(czVar, handler);
        czVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (hm6Var = this.d) != null) {
            hm6Var.a(mediaCodec);
        }
        this.f = (byte) 1;
    }

    @Override
    public final void release() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy.release():void");
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.c.setParameters(bundle);
    }
}
