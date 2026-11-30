package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class vwa extends dia {
    public final sya U2;

    public vwa(sya syaVar, Context context, String str, String str2, trb trbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, trbVar);
        this.U2 = syaVar;
        this.V1 = true;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            e31 j = j();
            if (ik6Var.m() == 1) {
                long j2 = ik6Var.j(0);
                if (j2 == wec.h(this.a).n) {
                    w21 G = j.G(2131624187, 5000, hl.T2(xd6.a0(null, null, 2131748632, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        w21 G2 = j.G(2131624029, 5000, hl.T2(xd6.a0(null, null, 2131748636, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        w21 G3 = j.G(2131624029, 5000, hl.T2(xd6.a0(null, null, 2131748636, ef7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                w21 Q = j.Q(2131624029, 36, hl.T2(xd6.G(ik6Var.m(), "LinkSharedToManyChats", Integer.valueOf(ik6Var.m()))));
                Q.s = false;
                Q.u = true;
                Q.j();
            }
            try {
                this.c.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void N0(View view) {
        jfb jfbVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof gia) {
                jfbVar = lfb.b((gia) view);
            } else {
                jfbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            sya syaVar = this.U2;
            a77 a77Var = syaVar.C2;
            if (a77Var != null) {
                arrayList.add(a77Var);
            } else if (syaVar.s1() instanceof TL_stars.TL_starGiftUnique) {
                long e = wec.h(syaVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ef7.s1(syaVar.a).y1(e);
                tL_messageService.from_id = ef7.s1(syaVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(syaVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) syaVar.s1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                a77 a77Var2 = new a77(syaVar.a, tL_messageService, false, false);
                a77Var2.K5();
                arrayList.add(a77Var2);
            } else {
                return;
            }
            qfb D = qfb.D(launchActivity, syaVar.a);
            D.S = new bu1(syaVar, D, view, (byte) 1);
            D.U(jfbVar, zbb.x(arrayList));
        }
    }
}
