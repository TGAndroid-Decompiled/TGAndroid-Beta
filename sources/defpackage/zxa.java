package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class zxa extends ija {
    public final wza Q2;

    public zxa(wza wzaVar, Context context, String str, String str2, ysb ysbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, ysbVar);
        this.Q2 = wzaVar;
        this.R1 = true;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (z) {
            p31 j = j();
            if (gl6Var.m() == 1) {
                long j2 = gl6Var.j(0);
                if (j2 == bgc.h(this.a).n) {
                    h31 G = j.G(2131624187, 5000, gl.T2(ve6.a0(null, null, 2131748632, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-j2));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        h31 G2 = j.G(2131624029, 5000, gl.T2(ve6.a0(null, null, 2131748636, str)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        h31 G3 = j.G(2131624029, 5000, gl.T2(ve6.a0(null, null, 2131748636, fg7.s1(i3).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                h31 Q = j.Q(2131624029, 36, gl.T2(ve6.G(gl6Var.m(), "LinkSharedToManyChats", Integer.valueOf(gl6Var.m()))));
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
    public final void H0(View view) {
        ngb ngbVar;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            if (view instanceof lja) {
                ngbVar = pgb.b((lja) view);
            } else {
                ngbVar = null;
            }
            ArrayList arrayList = new ArrayList();
            wza wzaVar = this.Q2;
            a87 a87Var = wzaVar.y2;
            if (a87Var != null) {
                arrayList.add(a87Var);
            } else if (wzaVar.m1() instanceof TL_stars.TL_starGiftUnique) {
                long e = bgc.h(wzaVar.a).e();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = fg7.s1(wzaVar.a).y1(e);
                tL_messageService.from_id = fg7.s1(wzaVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(wzaVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = (TL_stars.TL_starGiftUnique) wzaVar.m1();
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                a87 a87Var2 = new a87(wzaVar.a, tL_messageService, false, false);
                a87Var2.K5();
                arrayList.add(a87Var2);
            } else {
                return;
            }
            ugb D = ugb.D(launchActivity, wzaVar.a);
            D.S = new nu1(wzaVar, D, view, (byte) 1);
            D.U(ngbVar, cdb.x(arrayList));
        }
    }
}
