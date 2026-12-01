package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class y19 implements RequestTimeDelegate {
    public final byte a;
    public final vja b;

    public y19(vja vjaVar, byte b) {
        this.a = b;
        this.b = vjaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final vja vjaVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        vja vjaVar2 = vjaVar;
                        switch (b2) {
                            case 0:
                                vjaVar2.e = SystemClock.elapsedRealtime();
                                vjaVar2.c = false;
                                if (j2 == -1) {
                                    vjaVar2.d = false;
                                    vjaVar2.b = 0L;
                                } else {
                                    vjaVar2.b = j2;
                                    vjaVar2.d = true;
                                }
                                or7.e().k(282, vjaVar2);
                                return;
                            default:
                                vjaVar2.e = SystemClock.elapsedRealtime();
                                vjaVar2.c = false;
                                if (j2 == -1) {
                                    vjaVar2.d = false;
                                    vjaVar2.b = 0L;
                                } else {
                                    vjaVar2.b = j2;
                                    vjaVar2.d = true;
                                }
                                or7.e().k(282, vjaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        vja vjaVar2 = vjaVar;
                        switch (b2) {
                            case 0:
                                vjaVar2.e = SystemClock.elapsedRealtime();
                                vjaVar2.c = false;
                                if (j2 == -1) {
                                    vjaVar2.d = false;
                                    vjaVar2.b = 0L;
                                } else {
                                    vjaVar2.b = j2;
                                    vjaVar2.d = true;
                                }
                                or7.e().k(282, vjaVar2);
                                return;
                            default:
                                vjaVar2.e = SystemClock.elapsedRealtime();
                                vjaVar2.c = false;
                                if (j2 == -1) {
                                    vjaVar2.d = false;
                                    vjaVar2.b = 0L;
                                } else {
                                    vjaVar2.b = j2;
                                    vjaVar2.d = true;
                                }
                                or7.e().k(282, vjaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
