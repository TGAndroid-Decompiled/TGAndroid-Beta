package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ym7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public ym7(kq7 kq7Var, Context context, df dfVar, us7 us7Var, long j, ce2 ce2Var, e eVar, c9d c9dVar) {
        this.d = kq7Var;
        this.c = context;
        this.e = dfVar;
        this.f = us7Var;
        this.b = j;
        this.g = ce2Var;
        this.h = eVar;
        this.i = c9dVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj6;
                df dfVar = (df) obj5;
                us7 us7Var = (us7) obj4;
                ce2 ce2Var = (ce2) obj3;
                e eVar = (e) obj2;
                c9d c9dVar = (c9d) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        an.h3(new rf(dfVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7Var.f4(updates, false);
                    an.h3(new zo6(us7Var, updates, this.b, (byte) 7));
                    return;
                }
                if (ce2Var != null) {
                    ce2Var.run();
                }
                an.h3(new bo7(kq7Var, us7Var, context, dfVar, tL_error, eVar, c9dVar, (byte) 0));
                return;
            default:
                final sgb sgbVar = (sgb) obj6;
                final jhe jheVar = (jhe) obj5;
                final String str = (String) obj4;
                final krd krdVar = (krd) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        x51 Y;
                        String str3;
                        long j2;
                        ve6 ve6Var;
                        sgb sgbVar2 = sgb.this;
                        TLObject tLObject2 = tLObject;
                        jhe jheVar2 = jheVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        krd krdVar2 = krdVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str5 = str2;
                        e R = LaunchActivity.R();
                        if (!an.w1(R)) {
                            Y = x51.b0(R);
                        } else {
                            Y = x51.Y();
                        }
                        if (tLObject2 instanceof hoc) {
                            hoc hocVar = (hoc) tLObject2;
                            Utilities.d.b(new ofb(sgbVar2, hocVar, (byte) 1));
                            TLRPC.Updates updates2 = hocVar.updates;
                            x9c x9cVar = updates2.update;
                            if (x9cVar instanceof jac) {
                                j2 = -((jac) x9cVar).channel_id;
                            } else {
                                j2 = 0;
                            }
                            if (updates2.updates != null) {
                                for (int i = 0; i < hocVar.updates.updates.size(); i++) {
                                    if (hocVar.updates.updates.get(i) instanceof jac) {
                                        j2 = -((jac) hocVar.updates.updates.get(i)).channel_id;
                                    }
                                }
                            }
                            jheVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624237, qo6.M0(2131744447, null), an.X2(qo6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && (ve6Var = launchActivity.z0) != null) {
                                ve6Var.c(true);
                            }
                            sgbVar2.Q(true);
                            sgbVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!kq7.w1(sgbVar2.a).p5()) {
                                jheVar2.a(0L, Boolean.FALSE);
                                sgb.d0(context3, krdVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            lib libVar = new lib(context3, krdVar2, j3, 1, chatInvite2.title, new pfb(sgbVar2, zArr, str5, chatInvite2, jheVar2, (byte) 0), 0L);
                            libVar.setOnDismissListener(new qfb((byte) 0, jheVar2, zArr));
                            libVar.show();
                        } else {
                            jheVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, qo6.a0(null, null, 2131743327, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public ym7(sgb sgbVar, jhe jheVar, long j, String str, Context context, krd krdVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = sgbVar;
        this.e = jheVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = krdVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
