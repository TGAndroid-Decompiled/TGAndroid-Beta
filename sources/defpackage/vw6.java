package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vw6 implements RequestDelegate {
    public final byte a;
    public final jx6 b;
    public final TLRPC.TL_chatInviteExported c;

    public vw6(jx6 jx6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = jx6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final jx6 jx6Var = this.b;
                jx6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jx6 jx6Var2 = jx6Var;
                        switch (b) {
                            case 0:
                                jx6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    jx6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = jx6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (jx6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        bx6 t0 = jx6Var2.t0();
                                        jx6Var2.n0.add(0, tL_chatInviteExported2);
                                        jx6Var2.v0(t0);
                                        sw2.v(null, 2131748759, x51.b0(jx6Var2), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = jx6Var2.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof tlc) {
                                        tlc tlcVar = (tlc) tLObject2;
                                        if (!jx6Var2.s0) {
                                            jx6Var2.e = tlcVar.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        bx6 t02 = jx6Var2.t0();
                                        if (jx6Var2.s0 && jx6Var2.f == mfe.h(jx6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, tlcVar.new_invite);
                                        } else if (jx6Var2.e != null) {
                                            jx6Var2.e = tlcVar.new_invite;
                                        }
                                        jx6Var2.n0.add(0, tL_chatInviteExported2);
                                        jx6Var2.v0(t02);
                                    } else {
                                        jx6Var2.w0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = jx6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            jx6Var2.getMessagesStorage().B1(jx6Var2.d.invitesCount, jx6Var2.n);
                                        }
                                    }
                                    if (jx6Var2.getParentActivity() != null) {
                                        sw2.v(null, 2131748759, x51.b0(jx6Var2), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                final jx6 jx6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jx6 jx6Var22 = jx6Var2;
                        switch (b) {
                            case 0:
                                jx6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    jx6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = jx6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (jx6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        bx6 t0 = jx6Var22.t0();
                                        jx6Var22.n0.add(0, tL_chatInviteExported22);
                                        jx6Var22.v0(t0);
                                        sw2.v(null, 2131748759, x51.b0(jx6Var22), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = jx6Var22.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof tlc) {
                                        tlc tlcVar = (tlc) tLObject2;
                                        if (!jx6Var22.s0) {
                                            jx6Var22.e = tlcVar.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        bx6 t02 = jx6Var22.t0();
                                        if (jx6Var22.s0 && jx6Var22.f == mfe.h(jx6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, tlcVar.new_invite);
                                        } else if (jx6Var22.e != null) {
                                            jx6Var22.e = tlcVar.new_invite;
                                        }
                                        jx6Var22.n0.add(0, tL_chatInviteExported22);
                                        jx6Var22.v0(t02);
                                    } else {
                                        jx6Var22.w0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = jx6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            jx6Var22.getMessagesStorage().B1(jx6Var22.d.invitesCount, jx6Var22.n);
                                        }
                                    }
                                    if (jx6Var22.getParentActivity() != null) {
                                        sw2.v(null, 2131748759, x51.b0(jx6Var22), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                jx6 jx6Var3 = this.b;
                jx6Var3.getClass();
                an.h3(new rt6(jx6Var3, tL_error, this.c, (byte) 7));
                return;
        }
    }
}
