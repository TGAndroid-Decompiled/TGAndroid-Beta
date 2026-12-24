package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class wp3 implements Runnable {
    public final byte a;
    public final cq3 b;

    public wp3(cq3 cq3Var, byte b) {
        this.a = b;
        this.b = cq3Var;
    }

    @Override
    public final void run() {
        fq3 fq3Var;
        fq3 fq3Var2;
        fq3 fq3Var3;
        byte b = this.a;
        boolean z = false;
        cq3 cq3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = cq3Var.r;
                if ((b2 == 3 || b2 == 4) && !qi3.B(cq3Var.f.a.F3)) {
                    cq3Var.w.setIsland(true);
                    return;
                }
                return;
            case 1:
                cq3Var.getClass();
                DictationAsr.D0(true);
                if (cq3Var.r == 1 && cq3Var.G != null) {
                    cq3Var.w.setLanguage(null);
                    fr3 fr3Var = cq3Var.G;
                    dr3 dr3Var = fr3Var.I;
                    Handler handler = fr3Var.f;
                    if (!fr3Var.i && !fr3Var.h && fr3Var.n && fr3Var.l != null) {
                        fr3Var.t = true;
                        fr3Var.x = false;
                        fr3Var.w = false;
                        fr3Var.H = null;
                        fr3Var.G = null;
                        fr3Var.D = 0;
                        fr3Var.E = 0;
                        fr3Var.z = 0;
                        fr3Var.y = 0;
                        fr3Var.F = 0L;
                        fr3Var.C = null;
                        boolean z2 = fr3Var.A;
                        Context context = fr3Var.a;
                        if (z2) {
                            if (context == null) {
                                ExecutorService executorService = DictationLid.a;
                            } else {
                                DictationLid.a(context, true, true);
                            }
                        } else {
                            ExecutorService executorService2 = DictationLid.a;
                            if (DictationAsr.R()) {
                                np3[] k0 = DictationAsr.k0();
                                int length = k0.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        np3 np3Var = k0[i];
                                        if (DictationAsr.N(np3Var) && DictationAsr.V(np3Var)) {
                                            z = true;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                                DictationLid.a(context, z, true);
                            }
                        }
                        zf4.b("Dictation: tinyasr: Auto-Detect picked, tinylid on (route " + fr3Var.m + ")");
                        handler.removeCallbacks(dr3Var);
                        handler.post(dr3Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ty1 ty1Var = cq3Var.f.a.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                    return;
                }
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = cq3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                return;
            case 4:
                d dVar = cq3Var.f;
                String B = cq3Var.B();
                zh3 zh3Var = new zh3(cq3Var, (byte) 4);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i2 = ChatActivityEnterView.V7;
                chatActivityEnterView2.n1(B, zh3Var);
                return;
            case 5:
                ty1 ty1Var2 = cq3Var.f.a.F0;
                if (ty1Var2 != null) {
                    ty1Var2.requestFocus();
                    return;
                }
                return;
            case 6:
                if (cq3Var.r == 3 && (fq3Var = cq3Var.s) != null) {
                    fq3Var.e();
                    return;
                }
                return;
            case 7:
                if (cq3Var.r == 1) {
                    cq3Var.Q(true);
                    return;
                }
                return;
            case 8:
                if (cq3Var.r == 1) {
                    cq3Var.Q(false);
                    return;
                }
                return;
            case 9:
                cq3Var.b(0.0f, 320L, a73.h);
                bm.h3(new wp3(cq3Var, (byte) 12), 360L);
                return;
            case 10:
                if (!cq3Var.s()) {
                    cq3Var.f.d(null);
                    cq3Var.b(0.0f, 240L, a73.g);
                    return;
                }
                return;
            case 11:
                if (!cq3Var.s() && (fq3Var2 = cq3Var.s) != null) {
                    fq3Var2.setShown(false);
                    return;
                }
                return;
            default:
                if (!cq3Var.s() && (fq3Var3 = cq3Var.s) != null) {
                    fq3Var3.e();
                    return;
                }
                return;
        }
    }
}
