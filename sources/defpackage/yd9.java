package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class yd9 implements RequestTimeDelegate {
    public final byte a;
    public final wwa b;

    public yd9(wwa wwaVar, byte b) {
        this.a = b;
        this.b = wwaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final wwa wwaVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        wwa wwaVar2 = wwaVar;
                        switch (b2) {
                            case 0:
                                wwaVar2.e = SystemClock.elapsedRealtime();
                                wwaVar2.c = false;
                                if (j2 == -1) {
                                    wwaVar2.d = false;
                                    wwaVar2.b = 0L;
                                } else {
                                    wwaVar2.b = j2;
                                    wwaVar2.d = true;
                                }
                                v28.e().k(288, wwaVar2);
                                return;
                            default:
                                wwaVar2.e = SystemClock.elapsedRealtime();
                                wwaVar2.c = false;
                                if (j2 == -1) {
                                    wwaVar2.d = false;
                                    wwaVar2.b = 0L;
                                } else {
                                    wwaVar2.b = j2;
                                    wwaVar2.d = true;
                                }
                                v28.e().k(288, wwaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        wwa wwaVar2 = wwaVar;
                        switch (b2) {
                            case 0:
                                wwaVar2.e = SystemClock.elapsedRealtime();
                                wwaVar2.c = false;
                                if (j2 == -1) {
                                    wwaVar2.d = false;
                                    wwaVar2.b = 0L;
                                } else {
                                    wwaVar2.b = j2;
                                    wwaVar2.d = true;
                                }
                                v28.e().k(288, wwaVar2);
                                return;
                            default:
                                wwaVar2.e = SystemClock.elapsedRealtime();
                                wwaVar2.c = false;
                                if (j2 == -1) {
                                    wwaVar2.d = false;
                                    wwaVar2.b = 0L;
                                } else {
                                    wwaVar2.b = j2;
                                    wwaVar2.d = true;
                                }
                                v28.e().k(288, wwaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
