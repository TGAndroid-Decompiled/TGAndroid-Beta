package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zw6 implements RequestDelegate {
    public final byte a;
    public final nx6 b;
    public final TLRPC.TL_chatInviteExported c;

    public zw6(nx6 nx6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = nx6Var;
        this.c = tL_chatInviteExported;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final nx6 nx6Var = this.b;
                nx6Var.getClass();
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nx6 nx6Var2 = nx6Var;
                        switch (b) {
                            case 0:
                                nx6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    nx6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = nx6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (nx6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        fx6 s0 = nx6Var2.s0();
                                        nx6Var2.n0.add(0, tL_chatInviteExported2);
                                        nx6Var2.v0(s0);
                                        yw2.v(null, 2131748759, b61.b0(nx6Var2), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = nx6Var2.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!nx6Var2.s0) {
                                            nx6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        fx6 s02 = nx6Var2.s0();
                                        if (nx6Var2.s0 && nx6Var2.f == yuc.h(nx6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (nx6Var2.e != null) {
                                            nx6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        nx6Var2.n0.add(0, tL_chatInviteExported2);
                                        nx6Var2.v0(s02);
                                    } else {
                                        nx6Var2.w0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = nx6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            nx6Var2.getMessagesStorage().A1(nx6Var2.d.invitesCount, nx6Var2.n);
                                        }
                                    }
                                    if (nx6Var2.getParentActivity() != null) {
                                        yw2.v(null, 2131748759, b61.b0(nx6Var2), 2131624098, 36);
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
                final nx6 nx6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nx6 nx6Var22 = nx6Var2;
                        switch (b) {
                            case 0:
                                nx6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    nx6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = nx6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (nx6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        fx6 s0 = nx6Var22.s0();
                                        nx6Var22.n0.add(0, tL_chatInviteExported22);
                                        nx6Var22.v0(s0);
                                        yw2.v(null, 2131748759, b61.b0(nx6Var22), 2131624098, 36);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList = nx6Var22.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!nx6Var22.s0) {
                                            nx6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        fx6 s02 = nx6Var22.s0();
                                        if (nx6Var22.s0 && nx6Var22.f == yuc.h(nx6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (nx6Var22.e != null) {
                                            nx6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        nx6Var22.n0.add(0, tL_chatInviteExported22);
                                        nx6Var22.v0(s02);
                                    } else {
                                        nx6Var22.w0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = nx6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            nx6Var22.getMessagesStorage().A1(nx6Var22.d.invitesCount, nx6Var22.n);
                                        }
                                    }
                                    if (nx6Var22.getParentActivity() != null) {
                                        yw2.v(null, 2131748759, b61.b0(nx6Var22), 2131624098, 36);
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
                nx6 nx6Var3 = this.b;
                nx6Var3.getClass();
                cn.g3(new vt6((Object) nx6Var3, (Object) tL_error, (Object) this.c, (byte) 7));
                return;
        }
    }
}
