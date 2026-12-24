package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class xe9 implements RequestTimeDelegate {
    public final byte a;
    public final xxa b;

    public xe9(xxa xxaVar, byte b) {
        this.a = b;
        this.b = xxaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final xxa xxaVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        xxa xxaVar2 = xxaVar;
                        switch (b2) {
                            case 0:
                                xxaVar2.e = SystemClock.elapsedRealtime();
                                xxaVar2.c = false;
                                if (j2 == -1) {
                                    xxaVar2.d = false;
                                    xxaVar2.b = 0L;
                                } else {
                                    xxaVar2.b = j2;
                                    xxaVar2.d = true;
                                }
                                j38.e().k(288, xxaVar2);
                                return;
                            default:
                                xxaVar2.e = SystemClock.elapsedRealtime();
                                xxaVar2.c = false;
                                if (j2 == -1) {
                                    xxaVar2.d = false;
                                    xxaVar2.b = 0L;
                                } else {
                                    xxaVar2.b = j2;
                                    xxaVar2.d = true;
                                }
                                j38.e().k(288, xxaVar2);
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
                        xxa xxaVar2 = xxaVar;
                        switch (b2) {
                            case 0:
                                xxaVar2.e = SystemClock.elapsedRealtime();
                                xxaVar2.c = false;
                                if (j2 == -1) {
                                    xxaVar2.d = false;
                                    xxaVar2.b = 0L;
                                } else {
                                    xxaVar2.b = j2;
                                    xxaVar2.d = true;
                                }
                                j38.e().k(288, xxaVar2);
                                return;
                            default:
                                xxaVar2.e = SystemClock.elapsedRealtime();
                                xxaVar2.c = false;
                                if (j2 == -1) {
                                    xxaVar2.d = false;
                                    xxaVar2.b = 0L;
                                } else {
                                    xxaVar2.b = j2;
                                    xxaVar2.d = true;
                                }
                                j38.e().k(288, xxaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
