package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class xq3 implements Runnable {
    public final byte a;
    public final zq3 b;

    public xq3(zq3 zq3Var, byte b) {
        this.a = b;
        this.b = zq3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zq3 zq3Var = this.b;
                if (!zq3Var.i && !zq3Var.h) {
                    zq3Var.f.postDelayed(this, 700L);
                    if (!zq3Var.v && DictationLid.c != 0) {
                        int c = zq3Var.l.c();
                        if (c - zq3Var.y >= 16000) {
                            zq3Var.y = c;
                            zq3Var.v = true;
                            byte[] b = zq3Var.l.b(0, c);
                            DictationLid.a.execute(new uj3(b, new tx1(this, b, (byte) 15), (byte) 18));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                zq3 zq3Var2 = this.b;
                if (!zq3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - zq3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < zq3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    zq3Var2.d.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    zq3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
