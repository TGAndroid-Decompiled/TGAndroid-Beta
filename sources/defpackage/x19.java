package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class x19 implements RequestTimeDelegate {
    public final byte a;
    public final uja b;

    public x19(uja ujaVar, byte b) {
        this.a = b;
        this.b = ujaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final uja ujaVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        uja ujaVar2 = ujaVar;
                        switch (b2) {
                            case 0:
                                ujaVar2.e = SystemClock.elapsedRealtime();
                                ujaVar2.c = false;
                                if (j2 == -1) {
                                    ujaVar2.d = false;
                                    ujaVar2.b = 0L;
                                } else {
                                    ujaVar2.b = j2;
                                    ujaVar2.d = true;
                                }
                                nr7.e().k(282, ujaVar2);
                                return;
                            default:
                                ujaVar2.e = SystemClock.elapsedRealtime();
                                ujaVar2.c = false;
                                if (j2 == -1) {
                                    ujaVar2.d = false;
                                    ujaVar2.b = 0L;
                                } else {
                                    ujaVar2.b = j2;
                                    ujaVar2.d = true;
                                }
                                nr7.e().k(282, ujaVar2);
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
                        uja ujaVar2 = ujaVar;
                        switch (b2) {
                            case 0:
                                ujaVar2.e = SystemClock.elapsedRealtime();
                                ujaVar2.c = false;
                                if (j2 == -1) {
                                    ujaVar2.d = false;
                                    ujaVar2.b = 0L;
                                } else {
                                    ujaVar2.b = j2;
                                    ujaVar2.d = true;
                                }
                                nr7.e().k(282, ujaVar2);
                                return;
                            default:
                                ujaVar2.e = SystemClock.elapsedRealtime();
                                ujaVar2.c = false;
                                if (j2 == -1) {
                                    ujaVar2.d = false;
                                    ujaVar2.b = 0L;
                                } else {
                                    ujaVar2.b = j2;
                                    ujaVar2.d = true;
                                }
                                nr7.e().k(282, ujaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
