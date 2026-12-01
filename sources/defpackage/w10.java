package defpackage;

import org.telegram.messenger.MediaController;
public final class w10 implements Runnable {
    public final byte a;
    public final x10 b;

    public w10(x10 x10Var, byte b) {
        this.a = b;
        this.b = x10Var;
    }

    @Override
    public final void run() {
        long U;
        long j;
        float f;
        byte b = this.a;
        x10 x10Var = this.b;
        switch (b) {
            case 0:
                int i = x10Var.w + 1;
                x10Var.w = i;
                if (i == 1) {
                    s20 s20Var = x10Var.I;
                    s20Var.w2 = -1;
                    s20Var.x2 = MediaController.z().v0.b0;
                    x10Var.x = System.currentTimeMillis();
                    gl.e3(this, 2000L);
                    gl.d3(x10Var.F);
                    return;
                } else if (i == 2) {
                    gl.e3(this, 2000L);
                    return;
                } else {
                    return;
                }
            default:
                s20 s20Var2 = x10Var.I;
                rkc rkcVar = MediaController.z().j0;
                if (rkcVar == null) {
                    U = 0;
                } else {
                    U = rkcVar.U();
                }
                if (U != 0 && U != -9223372036854775807L) {
                    float f2 = s20Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j2 = currentTimeMillis - x10Var.x;
                    x10Var.x = currentTimeMillis;
                    long j3 = currentTimeMillis - x10Var.y;
                    int i2 = x10Var.w;
                    if (i2 == 1) {
                        j = 3;
                    } else if (i2 == 2) {
                        j = 6;
                    } else {
                        j = 12;
                    }
                    long j4 = j2 * j;
                    float f3 = ((f2 * f) - ((float) j4)) / ((float) U);
                    if (f3 < 0.0f) {
                        f3 = 0.0f;
                    }
                    s20Var2.x2 = f3;
                    z77 z77Var = MediaController.z().v0;
                    if (z77Var != null && z77Var.I3()) {
                        s20Var2.R0(z77Var, false);
                    }
                    if (s20Var2.w2 == -1 && x10Var.w > 0) {
                        if (j3 > 200 || s20Var2.x2 == 0.0f) {
                            x10Var.y = currentTimeMillis;
                            if (s20Var2.x2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                rkc rkcVar2 = MediaController.z().j0;
                                if (rkcVar2 != null) {
                                    rkcVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f3);
                            }
                        }
                        if (x10Var.w > 0 && s20Var2.x2 > 0.0f) {
                            gl.e3(x10Var.F, 16L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                x10Var.x = System.currentTimeMillis();
                return;
        }
    }
}
