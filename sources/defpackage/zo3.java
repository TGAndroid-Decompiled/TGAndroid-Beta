package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class zo3 implements Runnable {
    public final byte a = 1;
    public final ArrayList b;
    public final kp3 c;
    public final ue3 d;
    public final lp3 e;
    public final rfc f;
    public final boolean[] h;

    public zo3(ArrayList arrayList, kp3 kp3Var, ue3 ue3Var, lp3 lp3Var, rfc rfcVar, boolean[] zArr) {
        this.b = arrayList;
        this.c = kp3Var;
        this.d = ue3Var;
        this.e = lp3Var;
        this.f = rfcVar;
        this.h = zArr;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.h;
                final kp3 kp3Var = this.c;
                final ue3 ue3Var = this.d;
                final rfc rfcVar = this.f;
                final ArrayList arrayList = this.b;
                final lp3 lp3Var = this.e;
                np3[] np3VarArr = DictationAsr.a;
                if (zArr[0]) {
                    if (kp3Var != null) {
                        kp3Var.close();
                        return;
                    }
                    return;
                } else if (ue3Var == null) {
                    if (kp3Var != null) {
                        kp3Var.close();
                    }
                    fc7 fc7Var = rfcVar.b;
                    Integer valueOf = Integer.valueOf(tfc.v(fc7Var));
                    int i = fc7Var.K1;
                    tfc.q(valueOf);
                    tfc.U.remove(valueOf);
                    tfc.V.remove(valueOf);
                    HashMap hashMap = tfc.R;
                    if (hashMap != null) {
                        hashMap.remove(valueOf);
                    }
                    if (l21.a) {
                        zf4.b("local transcription of msg_id=" + fc7Var.i1() + ": unknown language, no words");
                    }
                    TLRPC.Message message = fc7Var.k;
                    message.voiceTranscription = "";
                    message.voiceTranscriptionWords = null;
                    message.voiceTranscriptionLocal = true;
                    message.voiceTranscriptionFinal = true;
                    message.voiceTranscriptionOpen = true;
                    message.voiceTranscriptionId = 0L;
                    tfc.u(fc7Var);
                    xw7 f = xw7.f(i);
                    Boolean bool = Boolean.TRUE;
                    f.k(118, fc7Var, null, null, bool, bool);
                    return;
                } else {
                    np3 np3Var = (np3) ue3Var.b;
                    final Runnable[] runnableArr = {null};
                    if (!DictationAsr.S(np3Var) && !DictationAsr.N(np3Var) && !DictationAsr.m0(np3Var)) {
                        gg7 gg7Var = new gg7(runnableArr, zArr, ue3Var, rfcVar, cq3.t(ue3Var.s()), new long[2]);
                        runnableArr[0] = gg7Var;
                        DictationAsr.p(gg7Var);
                    }
                    DictationAsr.O0(np3Var, false, new op3() {
                        @Override
                        public final void a(boolean z) {
                            Runnable[] runnableArr2 = runnableArr;
                            rfc rfcVar2 = rfcVar;
                            boolean[] zArr2 = zArr;
                            kp3 kp3Var2 = kp3Var;
                            ue3 ue3Var2 = ue3Var;
                            ArrayList arrayList2 = arrayList;
                            lp3 lp3Var2 = lp3Var;
                            np3[] np3VarArr2 = DictationAsr.a;
                            Runnable runnable = runnableArr2[0];
                            if (runnable != null) {
                                DictationAsr.t0(runnable);
                                runnableArr2[0] = null;
                                rfcVar2.b(false, null, 0L, 0L);
                            }
                            if (zArr2[0]) {
                                if (kp3Var2 != null) {
                                    kp3Var2.close();
                                }
                            } else if (!z) {
                                if (kp3Var2 != null) {
                                    kp3Var2.close();
                                }
                                if (DictationAsr.m0((np3) ue3Var2.b)) {
                                    String s = ue3Var2.s();
                                    HashMap hashMap2 = tfc.V;
                                    Integer num = rfcVar2.a;
                                    hashMap2.remove(num);
                                    tfc.U.remove(num);
                                    tfc.s(rfcVar2.b, s);
                                    return;
                                }
                                rfcVar2.a(null, null, true);
                            } else {
                                new Thread(new zo3(arrayList2, kp3Var2, ue3Var2, lp3Var2, rfcVar2, zArr2), "DictationAsrFile").start();
                            }
                        }
                    });
                    return;
                }
            default:
                ArrayList arrayList2 = this.b;
                kp3 kp3Var2 = this.c;
                ue3 ue3Var2 = this.d;
                lp3 lp3Var2 = this.e;
                rfc rfcVar2 = this.f;
                boolean[] zArr2 = this.h;
                try {
                    DictationAsr.I0(arrayList2, kp3Var2, ue3Var2, lp3Var2, rfcVar2, zArr2, true);
                    return;
                } catch (Throwable th) {
                    zf4.e("Dictation: tinyasr: transcription failed", th);
                    if (kp3Var2 != null) {
                        kp3Var2.close();
                    }
                    bm.g3(new yo3(zArr2, rfcVar2, (byte) 3));
                    return;
                }
        }
    }

    public zo3(boolean[] zArr, kp3 kp3Var, ue3 ue3Var, rfc rfcVar, ArrayList arrayList, lp3 lp3Var) {
        this.h = zArr;
        this.c = kp3Var;
        this.d = ue3Var;
        this.f = rfcVar;
        this.b = arrayList;
        this.e = lp3Var;
    }
}
