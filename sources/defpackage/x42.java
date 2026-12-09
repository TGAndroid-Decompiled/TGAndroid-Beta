package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class x42 implements glc {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;

    public x42(feb febVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = febVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override
    public final void a(Object obj) {
        long j;
        String str;
        k5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        boolean z2 = true;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((l52) obj3).f0.n((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                return;
            case 1:
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                ie8 ie8Var = ((ed8) obj3).a;
                TLRPC.User user = ie8Var.D2.getAdapter().x0;
                if (user != null) {
                    j = user.id;
                } else {
                    j = 0;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("id", botInlineResult.id);
                hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
                hashMap.put("bot", String.valueOf(j));
                TLRPC.User user2 = ie8Var.D2.getAdapter().x0;
                if (user2 == null) {
                    str = "";
                } else {
                    str = user2.username;
                }
                hashMap.put("bot_name", str);
                e eVar = ie8Var.j0.f;
                accountInstance = ie8Var.getAccountInstance();
                long j2 = j;
                qfa.R(this.c, ie8Var.b1, 0L, l.longValue(), accountInstance, null, null, null, null, hashMap, botInlineResult, ie8Var.o1.a, eVar, this.b);
                ie8Var.B1.setFieldText("");
                if (l.longValue() > 0) {
                    z2 = false;
                }
                ie8Var.U(z2);
                dy6.d0(ie8Var.c2).w0(j2, false);
                return;
            case 2:
                feb febVar = (feb) obj3;
                List list = (List) obj2;
                Long l2 = (Long) obj;
                heb hebVar = febVar.q;
                TLObject c2 = xi7.s1(febVar.c).c2(febVar.D);
                febVar.G = false;
                if (c2 != null) {
                    febVar.q(i, list, z);
                    return;
                }
                febVar.J = 0;
                febVar.H = "";
                bm.r(hebVar);
                bm.f3(hebVar);
                return;
            default:
                final khc khcVar = (khc) obj2;
                final r71 r71Var = new r71((boolean[]) obj3, i, (Runnable) obj, (byte) 7);
                if (z) {
                    lhc lhcVar = khcVar.i;
                    if (khcVar.a) {
                        TL_account.confirmBotConnection confirmbotconnection = new TL_account.confirmBotConnection();
                        confirmbotconnection.bot_id = xi7.s1(lhcVar.a).o1(khcVar.c);
                        ConnectionsManager.getInstance(lhcVar.a).sendRequestTyped(confirmbotconnection, new lg7(khcVar, r71Var, (byte) 17));
                        return;
                    }
                    TL_account.changeAuthorizationSettings changeauthorizationsettings = new TL_account.changeAuthorizationSettings();
                    changeauthorizationsettings.hash = khcVar.b;
                    changeauthorizationsettings.confirmed = true;
                    ConnectionsManager.getInstance(lhcVar.a).sendRequest(changeauthorizationsettings, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    khc khcVar2 = khcVar;
                                    khcVar2.getClass();
                                    bm.f3(new jhc(khcVar2, tLObject, r71Var, tL_error));
                                    return;
                                case 1:
                                    khc khcVar3 = khcVar;
                                    khcVar3.getClass();
                                    bm.f3(new jhc(khcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    khc khcVar4 = khcVar;
                                    khcVar4.getClass();
                                    bm.f3(new jhc(khcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                lhc lhcVar2 = khcVar.i;
                if (khcVar.a) {
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = xi7.s1(lhcVar2.a).o1(khcVar.c);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(lhcVar2.a).sendRequest(updateconnectedbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            switch (r3) {
                                case 0:
                                    khc khcVar2 = khcVar;
                                    khcVar2.getClass();
                                    bm.f3(new jhc(khcVar2, tLObject, r71Var, tL_error));
                                    return;
                                case 1:
                                    khc khcVar3 = khcVar;
                                    khcVar3.getClass();
                                    bm.f3(new jhc(khcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                    return;
                                default:
                                    khc khcVar4 = khcVar;
                                    khcVar4.getClass();
                                    bm.f3(new jhc(khcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                    return;
                            }
                        }
                    });
                    return;
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = khcVar.b;
                ConnectionsManager.getInstance(lhcVar2.a).sendRequest(resetauthorization, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        switch (r3) {
                            case 0:
                                khc khcVar2 = khcVar;
                                khcVar2.getClass();
                                bm.f3(new jhc(khcVar2, tLObject, r71Var, tL_error));
                                return;
                            case 1:
                                khc khcVar3 = khcVar;
                                khcVar3.getClass();
                                bm.f3(new jhc(khcVar3, r71Var, tLObject, tL_error, (byte) 2));
                                return;
                            default:
                                khc khcVar4 = khcVar;
                                khcVar4.getClass();
                                bm.f3(new jhc(khcVar4, r71Var, tLObject, tL_error, (byte) 0));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public x42(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public x42(boolean[] zArr, int i, boolean z, khc khcVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = khcVar;
    }
}
