package defpackage;
public final class zvc implements Runnable {
    public final byte a;
    public final dwc b;

    public zvc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                if (dwcVar.c == 3) {
                    if (!dwcVar.b.c()) {
                        dwcVar.i("draft gone", true);
                        return;
                    } else {
                        am.g3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = dwcVar.W;
                if (dwcVar.c == 4) {
                    if (dwcVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - dwcVar.Q) > 5.0E-4f || Math.abs(f2 - dwcVar.R) > 5.0E-4f || z != dwcVar.U) {
                            if (z && !dwcVar.U) {
                                dwcVar.S = dwcVar.Q;
                                dwcVar.T = dwcVar.R;
                            }
                            if (z != dwcVar.U) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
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
                                sb.append(dwcVar.P);
                                sb.append(" frozen=");
                                if (dwcVar.g0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                lf4.b(sb.toString());
                            }
                            dwcVar.Q = f;
                            dwcVar.R = f2;
                            dwcVar.U = z;
                            dwcVar.p();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : dwcVar.h(dwcVar.b(), dwcVar.Q, dwcVar.R)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder m = gp9.m(i, "VoiceLive: field: trim applied, ", " of ");
                                m.append(dwcVar.b().size());
                                m.append(" words cut, text ");
                                m.append(dwcVar.n.length());
                                m.append(" chars");
                                lf4.b(m.toString());
                            }
                        }
                    }
                    am.g3(this, 50L);
                    return;
                }
                return;
            default:
                if (dwcVar.c != 0) {
                    dwcVar.t();
                    if (dwcVar.c != 0) {
                        am.g3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
