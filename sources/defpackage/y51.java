package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class y51 implements RequestDelegate {
    public final byte a;
    public final a61 b;

    public y51(a61 a61Var, byte b) {
        this.a = b;
        this.b = a61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final a61 a61Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        a61 a61Var2 = a61Var;
                        switch (b2) {
                            case 0:
                                int i = a61Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    a61Var2.b.add(tL_businessChatLink);
                                    dv7.f(i).k(128, new Object[0]);
                                    dv7.f(i).k(129, tL_businessChatLink);
                                    a61Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = a61Var2.b;
                                int i2 = a61Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    xi7.s1(i2).k4(businesschatlinks.users, false);
                                    xi7.s1(i2).d4(businesschatlinks.chats, false);
                                    ml7.a0(i2).o1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    dv7.f(i2).k(128, new Object[0]);
                                    a61Var2.f();
                                } else {
                                    mf4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                a61Var2.c = false;
                                a61Var2.d = true;
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        a61 a61Var2 = a61Var;
                        switch (b2) {
                            case 0:
                                int i = a61Var2.a;
                                if (tLObject2 instanceof TL_account.TL_businessChatLink) {
                                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) tLObject2;
                                    a61Var2.b.add(tL_businessChatLink);
                                    dv7.f(i).k(128, new Object[0]);
                                    dv7.f(i).k(129, tL_businessChatLink);
                                    a61Var2.f();
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = a61Var2.b;
                                int i2 = a61Var2.a;
                                if (tLObject2 instanceof TL_account.businessChatLinks) {
                                    TL_account.businessChatLinks businesschatlinks = (TL_account.businessChatLinks) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(businesschatlinks.links);
                                    xi7.s1(i2).k4(businesschatlinks.users, false);
                                    xi7.s1(i2).d4(businesschatlinks.chats, false);
                                    ml7.a0(i2).o1(businesschatlinks.users, businesschatlinks.chats, true, true);
                                    dv7.f(i2).k(128, new Object[0]);
                                    a61Var2.f();
                                } else {
                                    mf4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                a61Var2.c = false;
                                a61Var2.d = true;
                                return;
                        }
                    }
                });
                return;
        }
    }
}
