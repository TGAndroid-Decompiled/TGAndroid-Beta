package defpackage;
public final class zad implements Runnable {
    public final byte a;
    public final ebd b;

    public zad(ebd ebdVar, byte b) {
        this.a = b;
        this.b = ebdVar;
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        boolean z2 = true;
        ebd ebdVar = this.b;
        switch (b) {
            case 0:
                if (ebdVar.c == 3) {
                    if (!ebdVar.b.c()) {
                        ebdVar.j("draft gone", true);
                        return;
                    } else {
                        cn.h3(this, 300L);
                        return;
                    }
                }
                return;
            case 1:
                float[] fArr = ebdVar.c0;
                if (ebdVar.c == 4) {
                    if (ebdVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        if (fArr[2] > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Math.abs(f - ebdVar.W) > 5.0E-4f || Math.abs(f2 - ebdVar.X) > 5.0E-4f || z != ebdVar.a0) {
                            if (z && !ebdVar.a0) {
                                ebdVar.Y = ebdVar.W;
                                ebdVar.Z = ebdVar.X;
                            }
                            if (z != ebdVar.a0) {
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
                                sb.append(ebdVar.V);
                                sb.append(" frozen=");
                                if (ebdVar.m0 == null) {
                                    z2 = false;
                                }
                                sb.append(z2);
                                tk4.b(sb.toString());
                            }
                            ebdVar.W = f;
                            ebdVar.X = f2;
                            ebdVar.a0 = z;
                            ebdVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z3 : ebdVar.d(ebdVar.a(), ebdVar.W, ebdVar.X)) {
                                    if (z3) {
                                        i++;
                                    }
                                }
                                StringBuilder k = xyb.k(i, "VoiceLive: field: trim applied, ", " of ");
                                k.append(ebdVar.a().size());
                                k.append(" words cut, text ");
                                k.append(ebdVar.n.length());
                                k.append(" chars");
                                tk4.b(k.toString());
                            }
                        }
                    }
                    cn.h3(this, 50L);
                    return;
                }
                return;
            default:
                if (ebdVar.c != 0) {
                    ebdVar.v();
                    if (ebdVar.c != 0) {
                        cn.h3(this, 250L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
