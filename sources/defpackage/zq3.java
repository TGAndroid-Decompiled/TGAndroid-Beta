package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class zq3 implements Runnable {
    public final byte a;
    public final br3 b;

    public zq3(br3 br3Var, byte b) {
        this.a = b;
        this.b = br3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                br3 br3Var = this.b;
                if (!br3Var.i && !br3Var.h) {
                    br3Var.f.postDelayed(this, 700L);
                    if (!br3Var.v && DictationLid.c != 0) {
                        int c = br3Var.l.c();
                        if (c - br3Var.y >= 16000) {
                            br3Var.y = c;
                            br3Var.v = true;
                            byte[] b = br3Var.l.b(0, c);
                            DictationLid.a.execute(new vj3(b, new ux1(this, b, (byte) 15), (byte) 18));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                br3 br3Var2 = this.b;
                if (!br3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - br3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < br3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    br3Var2.d.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    br3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
