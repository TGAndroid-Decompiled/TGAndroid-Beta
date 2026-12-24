package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class xad implements kyc {
    public final byte a;
    public final ebd b;

    public xad(ebd ebdVar, byte b) {
        this.a = b;
        this.b = ebdVar;
    }

    @Override
    public final void a(Object obj) {
        hbd hbdVar;
        String str;
        int M0;
        byte b = this.a;
        ebd ebdVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (ebdVar.c == 3 && (hbdVar = ebdVar.h) != null) {
                    hbdVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        ebdVar.n = str2;
                        ebdVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!ebdVar.n.trim().isEmpty()) {
                    c cVar = ebdVar.b;
                    String trim = ebdVar.n.trim();
                    if (!trim.isEmpty() && ebdVar.h != null) {
                        cn.r(ebdVar.s0);
                        cn.r(ebdVar.r0);
                        Drawable drawable = null;
                        if (orf.a == ebdVar) {
                            orf.a = null;
                        }
                        xu3 xu3Var = ebdVar.f;
                        if (xu3Var != null) {
                            xu3Var.c();
                            ebdVar.f = null;
                        }
                        lt3 lt3Var = ebdVar.d;
                        if (lt3Var != null) {
                            lt3Var.d();
                            ebdVar.d = null;
                        }
                        ebdVar.e = null;
                        ebdVar.c = (byte) 3;
                        tk4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        ebdVar.h.setListening(false);
                        cVar.e();
                        if (ebdVar.N == null) {
                            ebdVar.N = trim;
                        }
                        hbd hbdVar2 = ebdVar.h;
                        boolean z = obj instanceof ns3;
                        if (z) {
                            str = ((ns3) obj).a();
                        } else {
                            str = null;
                        }
                        hbdVar2.setStyleLabel(str);
                        hbd hbdVar3 = ebdVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            ns3 ns3Var = (ns3) obj;
                            long j = ns3Var.b;
                            if (j != 0) {
                                drawable = rn.m(chatActivityEnterView.U, j, null, 2);
                            } else if (ns3Var.d) {
                                drawable = new ud(chatActivityEnterView.getContext());
                                if (l8c.I.o()) {
                                    M0 = -1;
                                } else {
                                    int i = l8c.A6;
                                    float f = ChatActivityEnterView.s9;
                                    M0 = chatActivityEnterView.M0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(M0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        hbdVar3.setStyleIcon(drawable);
                        ebdVar.h.setReview(true);
                        ebdVar.h.setBusy(true);
                        cVar.f(obj, ebdVar.N, new xad(ebdVar, (byte) 0));
                        cn.h3(ebdVar.O, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
