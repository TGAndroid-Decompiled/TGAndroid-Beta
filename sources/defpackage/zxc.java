package defpackage;

import java.util.Locale;
public final class zxc implements Runnable {
    public final byte a;
    public final hyc b;

    public zxc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                hycVar.i(true);
                return;
            case 1:
                if (hycVar.c == 2) {
                    if (hycVar.y == 0) {
                        cg4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(hycVar.y);
                    sb.append(" in=");
                    sb.append(hycVar.w);
                    sb.append("B out=");
                    sb.append(hycVar.x);
                    sb.append("B (ratio ");
                    if (hycVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(hycVar.w / hycVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (hycVar.F == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    qs9.r(str2, sb);
                    return;
                }
                return;
            case 2:
                if (hycVar.c == 2) {
                    hycVar.x();
                    return;
                }
                return;
            case 3:
                hycVar.v();
                gw1 gw1Var = hycVar.b.a.E3;
                if (gw1Var != null) {
                    gw1Var.presentFragment(new mya());
                    return;
                }
                return;
            default:
                if (hycVar.c != 4) {
                    z = false;
                }
                hycVar.j("field send preview", false);
                yxc yxcVar = hycVar.O;
                if (yxcVar != null) {
                    iwc iwcVar = new iwc(hycVar, yxcVar, (byte) 2);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    bm.g3(iwcVar, j);
                    return;
                }
                return;
        }
    }
}
