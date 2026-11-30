package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wa7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public wa7(ce7 ce7Var, Context context, hd hdVar, mg7 mg7Var, long j, la2 la2Var, e eVar, TLRPC.TL_messages_migrateChat tL_messages_migrateChat) {
        this.d = ce7Var;
        this.c = context;
        this.e = hdVar;
        this.f = mg7Var;
        this.b = j;
        this.g = la2Var;
        this.h = eVar;
        this.i = tL_messages_migrateChat;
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
                ce7 ce7Var = (ce7) obj6;
                hd hdVar = (hd) obj5;
                mg7 mg7Var = (mg7) obj4;
                la2 la2Var = (la2) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                Context context = this.c;
                if (tL_error == null) {
                    if (context != null) {
                        gl.d3(new ud(hdVar, context));
                    }
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ce7Var.Y3(updates, false);
                    gl.d3(new fr6(mg7Var, updates, this.b, (byte) 6));
                    return;
                }
                if (la2Var != null) {
                    la2Var.run();
                }
                gl.d3(new zb7(ce7Var, mg7Var, context, hdVar, tL_error, eVar, tL_messages_migrateChat, (byte) 0));
                return;
            default:
                final wza wzaVar = (wza) obj6;
                final zec zecVar = (zec) obj5;
                final String str = (String) obj4;
                final kqb kqbVar = (kqb) obj3;
                final TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        e31 Y;
                        String str3;
                        long j2;
                        a36 a36Var;
                        wza wzaVar2 = wza.this;
                        TLObject tLObject2 = tLObject;
                        zec zecVar2 = zecVar;
                        long j3 = j;
                        String str4 = str;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Context context3 = context2;
                        kqb kqbVar2 = kqbVar;
                        TLRPC.ChatInvite chatInvite2 = chatInvite;
                        String str5 = str2;
                        e Q = LaunchActivity.Q();
                        if (!gl.t1(Q)) {
                            Y = e31.b0(Q);
                        } else {
                            Y = e31.Y();
                        }
                        if (tLObject2 instanceof TLRPC.TL_payments_paymentResult) {
                            TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                            Utilities.d.c(new tya(wzaVar2, tL_payments_paymentResult, (byte) 1));
                            TLRPC.Updates updates2 = tL_payments_paymentResult.updates;
                            TLRPC.Update update = updates2.update;
                            if (update instanceof TL_update.TL_updateChannel) {
                                j2 = -((TL_update.TL_updateChannel) update).channel_id;
                            } else {
                                j2 = 0;
                            }
                            if (updates2.updates != null) {
                                for (int i = 0; i < tL_payments_paymentResult.updates.updates.size(); i++) {
                                    if (tL_payments_paymentResult.updates.updates.get(i) instanceof TL_update.TL_updateChannel) {
                                        j2 = -((TL_update.TL_updateChannel) tL_payments_paymentResult.updates.updates.get(i)).channel_id;
                                    }
                                }
                            }
                            zecVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624222, sc6.M0(2131744643, null), gl.T2(sc6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && (a36Var = launchActivity.w0) != null) {
                                a36Var.c(true);
                            }
                            wzaVar2.Q(true);
                            wzaVar2.P();
                        } else if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                            if (!ce7.s1(wzaVar2.a).i5()) {
                                zecVar2.a(0L, Boolean.FALSE);
                                wza.d0(context3, kqbVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            r1b r1bVar = new r1b(context3, kqbVar2, j3, 1, chatInvite2.title, new xq7(wzaVar2, zArr, str5, chatInvite2, zecVar2, (byte) 27), 0L);
                            r1bVar.setOnDismissListener(new uya((byte) 0, zecVar2, zArr));
                            r1bVar.show();
                        } else {
                            zecVar2.a(0L, Boolean.FALSE);
                            if (tL_error2 != null) {
                                str3 = tL_error2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, sc6.a0(null, null, 2131743525, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public wa7(wza wzaVar, zec zecVar, long j, String str, Context context, kqb kqbVar, TLRPC.ChatInvite chatInvite, String str2) {
        this.d = wzaVar;
        this.e = zecVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = kqbVar;
        this.h = chatInvite;
        this.i = str2;
    }
}
