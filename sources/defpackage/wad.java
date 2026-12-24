package defpackage;

import java.util.Locale;
public final class wad implements Runnable {
    public final byte a;
    public final ebd b;

    public wad(ebd ebdVar, byte b) {
        this.a = b;
        this.b = ebdVar;
    }

    @Override
    public final void run() {
        String str;
        String str2;
        long j;
        byte b = this.a;
        boolean z = true;
        ebd ebdVar = this.b;
        switch (b) {
            case 0:
                ebdVar.h(true);
                return;
            case 1:
                if (ebdVar.c == 2) {
                    if (ebdVar.y == 0) {
                        tk4.l("VoiceLive: SELF-CHECK FAILED: no PCM from the recorder tap 1.5 s after lock (neither MediaController nor AudioCapture fed it)");
                        return;
                    }
                    StringBuilder sb = new StringBuilder("VoiceLive: self-check ok: chunks=");
                    sb.append(ebdVar.y);
                    sb.append(" in=");
                    sb.append(ebdVar.w);
                    sb.append("B out=");
                    sb.append(ebdVar.x);
                    sb.append("B (ratio ");
                    if (ebdVar.x > 0) {
                        str = String.format(Locale.US, "%.2f", Double.valueOf(ebdVar.w / ebdVar.x));
                    } else {
                        str = "-";
                    }
                    sb.append(str);
                    sb.append(", expect 3.00 at 48 kHz) source=");
                    if (ebdVar.I == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    dg9.s(str2, sb);
                    return;
                }
                return;
            case 2:
                if (ebdVar.c == 2) {
                    ebdVar.x();
                    return;
                }
                return;
            case 3:
                ebdVar.v();
                yx1 yx1Var = ebdVar.b.a.H3;
                if (yx1Var != null) {
                    yx1Var.presentFragment(new g8b());
                    return;
                }
                return;
            default:
                if (ebdVar.c != 4) {
                    z = false;
                }
                ebdVar.j("field send preview", false);
                vad vadVar = ebdVar.R;
                if (vadVar != null) {
                    a9d a9dVar = new a9d(ebdVar, vadVar, (byte) 4);
                    if (z) {
                        j = 470;
                    } else {
                        j = 60;
                    }
                    cn.h3(a9dVar, j);
                    return;
                }
                return;
        }
    }
}
