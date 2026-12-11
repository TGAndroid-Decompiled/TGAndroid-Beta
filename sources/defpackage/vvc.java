package defpackage;

import java.util.Locale;
public final class vvc implements Runnable {
    public final byte a;
    public final dwc b;

    public vvc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                if (dwcVar.c == 2) {
                    if (dwcVar.y == 0) {
                        lf4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(dwcVar.y);
                    sb.append(" in=");
                    sb.append(dwcVar.w);
                    sb.append("B out=");
                    sb.append(dwcVar.x);
                    sb.append("B (ratio ");
                    if (dwcVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(dwcVar.w / dwcVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (dwcVar.F == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    gp9.s(str2, sb);
                    return;
                }
                return;
            case 1:
                if (dwcVar.c == 2) {
                    dwcVar.u();
                    return;
                }
                return;
            case 2:
                dwcVar.t();
                hw1 hw1Var = dwcVar.b.a.E3;
                if (hw1Var != null) {
                    hw1Var.presentFragment(new zwa());
                    return;
                }
                return;
            default:
                if (dwcVar.c != 4) {
                    z = false;
                }
                dwcVar.i("field send preview", false);
                uvc uvcVar = dwcVar.L;
                if (uvcVar != null) {
                    xvc xvcVar = new xvc(dwcVar, uvcVar, (byte) 0);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    am.g3(xvcVar, j);
                    return;
                }
                return;
        }
    }
}
