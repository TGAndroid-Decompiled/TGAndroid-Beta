package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
public final class wx4 implements ohc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public wx4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                ((mg) obj3).a(((cy4) obj4).b(j), (TLRPC.TL_error) obj2);
                return;
            case 1:
                lz5 lz5Var = (lz5) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    fg7.s1(lz5Var.a).Y3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    gl.d3(new gz5(lz5Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                gl.d3(new e95(lz5Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                return;
            case 2:
                fg7 fg7Var = (fg7) obj4;
                fq2 fq2Var = (fq2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    fg7Var.e3(0, j, true);
                }
                fq2Var.a(bool, tL_error2);
                return;
            case 3:
                fg7 fg7Var2 = (fg7) obj4;
                fq2 fq2Var2 = (fq2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    fg7Var2.e3(0, j, true);
                }
                fq2Var2.a(bool2, tL_error3);
                return;
            case 4:
                pk6 pk6Var = (pk6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((hd) obj4).dismiss();
                if (tL_error4 != null) {
                    pk6Var.a(Long.valueOf(j), null, tL_error4.text);
                    return;
                } else {
                    pk6Var.a(Long.valueOf(j), auth_authorization, null);
                    return;
                }
            case 5:
                hi9 hi9Var = (hi9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                aza azaVar = (aza) obj;
                x01 x01Var = (x01) obj2;
                x01Var.d();
                j2b.u(hi9Var.a, azaVar.a).f(azaVar.b, tL_starGiftUnique, this.b, null, true, new p(hi9Var, x01Var, tL_starGiftUnique, (byte) 26));
                return;
            default:
                ((y3b) obj4).T0((hdc) obj3, this.b, (Boolean) obj, (String) obj2);
                return;
        }
    }

    public wx4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
