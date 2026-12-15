package defpackage;

import java.util.Locale;
public final class wxc implements Runnable {
    public final byte a;
    public final fyc b;

    public wxc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        boolean z;
        long j;
        byte b = this.a;
        fyc fycVar = this.b;
        switch (b) {
            case 0:
                fycVar.i(true);
                return;
            case 1:
                if (fycVar.c == 2) {
                    if (fycVar.y == 0) {
                        bg4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(fycVar.y);
                    sb.append(" in=");
                    sb.append(fycVar.w);
                    sb.append("B out=");
                    sb.append(fycVar.x);
                    sb.append("B (ratio ");
                    if (fycVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(fycVar.w / fycVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (fycVar.F == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    ps9.r(str2, sb);
                    return;
                }
                return;
            case 2:
                if (fycVar.c == 2) {
                    fycVar.x();
                    return;
                }
                return;
            case 3:
                fycVar.v();
                gw1 gw1Var = fycVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new lya());
                    return;
                }
                return;
            default:
                if (fycVar.c == 4) {
                    z = true;
                } else {
                    z = false;
                }
                fycVar.j("field send preview", false);
                vxc vxcVar = fycVar.O;
                if (vxcVar != null) {
                    xxc xxcVar = new xxc(fycVar, vxcVar, (byte) 1);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    bm.g3(xxcVar, j);
                    return;
                }
                return;
        }
    }
}
