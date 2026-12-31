package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class zp3 implements Runnable {
    public final byte a;
    public final bq3 b;

    public zp3(bq3 bq3Var, byte b) {
        this.a = b;
        this.b = bq3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bq3 bq3Var = this.b;
                if (!bq3Var.i && !bq3Var.h) {
                    bq3Var.f.postDelayed(this, 700L);
                    if (!bq3Var.v && DictationLid.c != 0) {
                        int c = bq3Var.l.c();
                        if (c - bq3Var.y >= 16000) {
                            bq3Var.y = c;
                            bq3Var.v = true;
                            byte[] b = bq3Var.l.b(0, c);
                            DictationLid.a.execute(new jf3(b, new mw1(this, b, (byte) 16), (byte) 21));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                bq3 bq3Var2 = this.b;
                if (!bq3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - bq3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < bq3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    bq3Var2.d.h(Math.max(0.0f, Math.min(1.0f, sin)));
                    bq3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
