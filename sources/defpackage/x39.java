package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class x39 implements RequestTimeDelegate {
    public final byte a;
    public final sla b;

    public x39(sla slaVar, byte b) {
        this.a = b;
        this.b = slaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final sla slaVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        sla slaVar2 = slaVar;
                        switch (b2) {
                            case 0:
                                slaVar2.e = SystemClock.elapsedRealtime();
                                slaVar2.c = false;
                                if (j2 == -1) {
                                    slaVar2.d = false;
                                    slaVar2.b = 0L;
                                } else {
                                    slaVar2.b = j2;
                                    slaVar2.d = true;
                                }
                                rt7.e().k(284, slaVar2);
                                return;
                            default:
                                slaVar2.e = SystemClock.elapsedRealtime();
                                slaVar2.c = false;
                                if (j2 == -1) {
                                    slaVar2.d = false;
                                    slaVar2.b = 0L;
                                } else {
                                    slaVar2.b = j2;
                                    slaVar2.d = true;
                                }
                                rt7.e().k(284, slaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        sla slaVar2 = slaVar;
                        switch (b2) {
                            case 0:
                                slaVar2.e = SystemClock.elapsedRealtime();
                                slaVar2.c = false;
                                if (j2 == -1) {
                                    slaVar2.d = false;
                                    slaVar2.b = 0L;
                                } else {
                                    slaVar2.b = j2;
                                    slaVar2.d = true;
                                }
                                rt7.e().k(284, slaVar2);
                                return;
                            default:
                                slaVar2.e = SystemClock.elapsedRealtime();
                                slaVar2.c = false;
                                if (j2 == -1) {
                                    slaVar2.d = false;
                                    slaVar2.b = 0L;
                                } else {
                                    slaVar2.b = j2;
                                    slaVar2.d = true;
                                }
                                rt7.e().k(284, slaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
