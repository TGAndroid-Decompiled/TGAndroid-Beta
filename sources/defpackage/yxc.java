package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class yxc implements xmc {
    public final byte a;
    public final fyc b;

    public yxc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override
    public final void a(Object obj) {
        iyc iycVar;
        String str;
        int I0;
        byte b = this.a;
        fyc fycVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                if (fycVar.c == 3 && (iycVar = fycVar.h) != null) {
                    iycVar.setBusy(false);
                    if (str2 != null && !str2.trim().isEmpty()) {
                        fycVar.n = str2;
                        fycVar.h.r(str2);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!fycVar.n.trim().isEmpty()) {
                    c cVar = fycVar.b;
                    String trim = fycVar.n.trim();
                    if (!trim.isEmpty() && fycVar.h != null) {
                        bm.r(fycVar.p0);
                        bm.r(fycVar.o0);
                        Drawable drawable = null;
                        if (bef.a == fycVar) {
                            bef.a = null;
                        }
                        br3 br3Var = fycVar.f;
                        if (br3Var != null) {
                            br3Var.c();
                            fycVar.f = null;
                        }
                        qp3 qp3Var = fycVar.d;
                        if (qp3Var != null) {
                            qp3Var.d();
                            fycVar.d = null;
                        }
                        fycVar.e = null;
                        fycVar.c = (byte) 3;
                        bg4.b("VoiceLive: review: voice paused, restyling " + trim.length() + " chars");
                        fycVar.h.setListening(false);
                        cVar.e();
                        if (fycVar.K == null) {
                            fycVar.K = trim;
                        }
                        iyc iycVar2 = fycVar.h;
                        boolean z = obj instanceof uo3;
                        if (z) {
                            str = ((uo3) obj).a();
                        } else {
                            str = null;
                        }
                        iycVar2.setStyleLabel(str);
                        iyc iycVar3 = fycVar.h;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        if (z) {
                            uo3 uo3Var = (uo3) obj;
                            long j = uo3Var.b;
                            if (j != 0) {
                                drawable = qm.m(chatActivityEnterView.R, j, null, 2);
                            } else if (uo3Var.d) {
                                drawable = new sc(chatActivityEnterView.getContext());
                                if (cyb.I.o()) {
                                    I0 = -1;
                                } else {
                                    int i = cyb.A6;
                                    int i2 = ChatActivityEnterView.U7;
                                    I0 = chatActivityEnterView.I0(i);
                                }
                                drawable.setColorFilter(new PorterDuffColorFilter(I0, PorterDuff.Mode.SRC_IN));
                            }
                        }
                        iycVar3.setStyleIcon(drawable);
                        fycVar.h.setReview(true);
                        fycVar.h.setBusy(true);
                        cVar.f(obj, fycVar.K, new yxc(fycVar, (byte) 0));
                        bm.g3(fycVar.L, 400L);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
