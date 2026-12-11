package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class wvc implements xkc {
    public final byte a;
    public final dwc b;

    public wvc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override
    public final void a(Object obj) {
        gwc gwcVar;
        String str;
        int I0;
        byte b = this.a;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (dwcVar.c == 3 && (gwcVar = dwcVar.h) != null) {
                    gwcVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        dwcVar.n = str2;
                        dwcVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!dwcVar.n.trim().isEmpty()) {
                    c cVar = dwcVar.b;
                    String trim = dwcVar.n.trim();
                    if (!trim.isEmpty() && dwcVar.h != null) {
                        am.r(dwcVar.m0);
                        am.r(dwcVar.l0);
                        Drawable drawable = null;
                        if (ybf.a == dwcVar) {
                            ybf.a = null;
                        }
                        lq3 lq3Var = dwcVar.f;
                        if (lq3Var != null) {
                            lq3Var.c();
                            dwcVar.f = null;
                        }
                        bp3 bp3Var = dwcVar.d;
                        if (bp3Var != null) {
                            bp3Var.d();
                            dwcVar.d = null;
                        }
                        dwcVar.e = null;
                        dwcVar.c = (byte) 3;
                        lf4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        dwcVar.h.setListening(false);
                        cVar.e();
                        if (dwcVar.H == null) {
                            dwcVar.H = trim;
                        }
                        gwc gwcVar2 = dwcVar.h;
                        boolean z = obj instanceof ho3;
                        if (z) {
                            str = ((ho3) obj).a();
                        } else {
                            str = null;
                        }
                        gwcVar2.setStyleLabel(str);
                        gwc gwcVar3 = dwcVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            ho3 ho3Var = (ho3) obj;
                            long j = ho3Var.b;
                            if (j != 0) {
                                drawable = pm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (ho3Var.d) {
                                drawable = new rc(chatActivityEnterView.getContext());
                                if (jwb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = jwb.G6;
                                    int i2 = ChatActivityEnterView.W7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        gwcVar3.setStyleIcon(drawable);
                        dwcVar.h.setReview(true);
                        dwcVar.h.setBusy(true);
                        cVar.f(obj, dwcVar.H, new wvc(dwcVar, (byte) 0));
                        am.g3(dwcVar.I, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
