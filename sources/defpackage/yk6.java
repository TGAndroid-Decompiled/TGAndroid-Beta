package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yk6 implements x66 {
    public final hl6 a;

    public yk6(hl6 hl6Var) {
        this.a = hl6Var;
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.a.h0(tL_chatInviteExported);
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        hl6 hl6Var = this.a;
        ArrayList arrayList = hl6Var.j0;
        if (tLObject instanceof TLRPC.TL_messages_exportedChatInvite) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject).invite;
            hl6Var.d0(tL_chatInviteExported2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((TLRPC.TL_chatInviteExported) arrayList.get(i)).link.equals(tL_chatInviteExported.link)) {
                    if (tL_chatInviteExported2.revoked) {
                        zk6 j0 = hl6Var.j0();
                        arrayList.remove(i);
                        hl6Var.k0.add(0, tL_chatInviteExported2);
                        hl6Var.l0(j0);
                        return;
                    }
                    arrayList.set(i, tL_chatInviteExported2);
                    hl6Var.m0(true);
                    return;
                }
            }
        }
    }

    @Override
    public final void c(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_chatInviteExported) {
            gl.e3(new c76(this, tLObject, (byte) 27), 200L);
        }
    }
}
