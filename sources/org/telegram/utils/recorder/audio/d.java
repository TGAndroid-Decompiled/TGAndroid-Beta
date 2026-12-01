package org.telegram.utils.recorder.audio;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
public final class d {
    public long A;
    public long B;
    public final File a;
    public final File b;
    public final long c;
    public final long d;
    public final o30 e;
    public final a30 f;
    public final w20 g;
    public final HandlerThread h;
    public final Handler i;
    public final HandlerThread j;
    public final Handler k;
    public volatile boolean n;
    public volatile boolean o;
    public AudioRecord p;
    public long q;
    public long r;
    public AudioRecorderNative t;
    public AudioNoiseSuppressor u;
    public Exception v;
    public boolean w;
    public long x;
    public int y;
    public long z;
    public final ConcurrentLinkedQueue l = new ConcurrentLinkedQueue();
    public final AtomicInteger m = new AtomicInteger();
    public final ByteBuffer s = ByteBuffer.allocateDirect(1920).order(ByteOrder.nativeOrder());

    public d(File file, File file2, long j, long j2, o30 o30Var, a30 a30Var, w20 w20Var) {
        this.a = file;
        this.b = file2;
        this.c = j;
        this.d = j2;
        this.e = o30Var;
        this.f = a30Var;
        this.g = w20Var;
        HandlerThread handlerThread = new HandlerThread("AudioRecorderCapture", -16);
        this.h = handlerThread;
        handlerThread.start();
        this.i = new Handler(handlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("AudioRecorderEncoder", 0);
        this.j = handlerThread2;
        handlerThread2.start();
        this.k = new Handler(handlerThread2.getLooper());
    }

    public static Exception a(Throwable th) {
        if (th instanceof Exception) {
            return (Exception) th;
        }
        return new RuntimeException(th);
    }

    public final void b(int i) {
        ByteBuffer byteBuffer = this.s;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        if (this.u != null) {
            long nanoTime = System.nanoTime();
            boolean b = this.u.b(i / 2, byteBuffer);
            long nanoTime2 = System.nanoTime() - nanoTime;
            this.z++;
            this.A += nanoTime2;
            this.B = Math.max(this.B, nanoTime2);
            a30 a30Var = this.f;
            if (!b) {
                a30Var.b("RNNoise processing failed; recording unprocessed PCM");
                this.u.c();
                this.u = null;
            } else if (this.z % 100 == 0) {
                a30Var.b("RNNoise processing: averageMs=" + ((this.A / this.z) / 1000000.0d) + ", maxMs=" + (this.B / 1000000.0d));
            }
            byteBuffer.position(0);
            byteBuffer.limit(i);
        }
        AudioRecorderNative audioRecorderNative = this.t;
        if (audioRecorderNative != null && audioRecorderNative.g(byteBuffer, i) != 0) {
            return;
        }
        nmb.g("Native Opus encoding failed");
    }

    public final void c() {
        double sqrt;
        if (this.o) {
            return;
        }
        Exception exc = null;
        if (this.n) {
            f(null);
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.l.poll();
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocateDirect(1920).order(ByteOrder.nativeOrder());
        }
        byteBuffer.clear();
        boolean z = false;
        try {
            int read = this.p.read(byteBuffer, byteBuffer.capacity());
            if (read > 0) {
                byteBuffer.limit(read);
                wsc wscVar = j8f.a;
                if (wscVar != null && read > 0) {
                    wscVar.o(byteBuffer, read, 48000, 2);
                }
                int i = read / 2;
                long j = 0;
                for (int i2 = 0; i2 + 1 < read; i2 += 2) {
                    long j2 = byteBuffer.getShort(i2);
                    j += j2 * j2;
                }
                this.q += i;
                this.m.incrementAndGet();
                this.k.post(new c(this, byteBuffer, (byte) 0));
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - this.r >= 32) {
                        if (i == 0) {
                            sqrt = 0.0d;
                        } else {
                            sqrt = Math.sqrt(j / i);
                        }
                        final double d = sqrt;
                        final w20 w20Var = this.g;
                        final long j3 = this.q;
                        Handler handler = ((r30) w20Var.c).i;
                        final long j4 = w20Var.a;
                        handler.post(new Runnable() {
                            @Override
                            public final void run() {
                                r30 r30Var = (r30) w20.this.c;
                                if (j4 == r30Var.o && r30Var.G == 3) {
                                    r30Var.q = j3;
                                    long j5 = r30Var.j();
                                    double d2 = d;
                                    if (d2 >= 0.0d) {
                                        MediaController mediaController = ((xq6) r30Var.f.b).a;
                                        mediaController.l1 = j5;
                                        kr7.f(mediaController.i1).k(kr7.k2, Integer.valueOf(mediaController.h1), Double.valueOf(d2 / 2.0d));
                                    }
                                }
                            }
                        });
                        this.r = elapsedRealtime;
                    }
                    this.i.post(new h00(this, (byte) 3));
                    return;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    if (!z) {
                        d(byteBuffer);
                    }
                    if (!this.n) {
                        exc = a(th);
                    }
                    f(exc);
                    return;
                }
            }
            throw new IllegalStateException("AudioRecord read failed: " + read);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void d(ByteBuffer byteBuffer) {
        if (!this.w) {
            this.l.offer(byteBuffer);
        }
    }

    public final void e() {
        this.n = true;
        if (!this.o) {
            this.i.postAtFrontOfQueue(new h00(this, (byte) 1));
        }
    }

    public final void f(Exception exc) {
        if (this.o) {
            return;
        }
        this.o = true;
        this.n = true;
        if (exc != null) {
            this.f.a("capture failed", exc);
        }
        AudioRecord audioRecord = this.p;
        if (audioRecord != null) {
            try {
                if (audioRecord.getRecordingState() == 3) {
                    this.p.stop();
                }
            } finally {
                if (exc == null) {
                    try {
                    } finally {
                    }
                }
            }
        }
        this.k.post(new b(this, this.q, exc));
        this.h.quitSafely();
    }
}
