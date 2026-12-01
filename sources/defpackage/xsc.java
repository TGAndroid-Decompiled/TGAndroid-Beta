package defpackage;

import android.util.Log;
public final class xsc implements Runnable {
    public final byte a;
    public final btc b;

    public xsc(btc btcVar, byte b) {
        this.a = b;
        this.b = btcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        btc btcVar = this.b;
        switch (b) {
            case 0:
                if (btcVar.c == 3) {
                    if (!btcVar.b.c()) {
                        btcVar.k("draft gone", true);
                        return;
                    } else {
                        gl.e3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = btcVar.W;
                if (btcVar.c == 4) {
                    if (btcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - btcVar.Q) > 5.0E-4f || Math.abs(f2 - btcVar.R) > 5.0E-4f || z != btcVar.U) {
                            if (z && !btcVar.U) {
                                btcVar.S = btcVar.Q;
                                btcVar.T = btcVar.R;
                            }
                            if (z != btcVar.U) {
                                StringBuilder sb = new StringBuilder("field: trim ");
                                if (z) {
                                    str = "drag";
                                } else {
                                    str = "release";
                                }
                                sb.append(str);
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(btcVar.P);
                                sb.append(" frozen=");
                                if (btcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                Log.d("VoiceLive", sb.toString());
                            }
                            btcVar.Q = f;
                            btcVar.R = f2;
                            btcVar.U = z;
                            btcVar.q();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : btcVar.j(btcVar.b(), btcVar.Q, btcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder l = nm9.l(i, "field: trim applied, ", " of ");
                                l.append(btcVar.b().size());
                                l.append(" words cut, text ");
                                l.append(btcVar.n.length());
                                l.append(" chars");
                                Log.d("VoiceLive", l.toString());
                            }
                        }
                    }
                    gl.e3(this, 50L);
                    return;
                }
                return;
            default:
                if (btcVar.c != 0) {
                    btcVar.u();
                    if (btcVar.c != 0) {
                        gl.e3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
