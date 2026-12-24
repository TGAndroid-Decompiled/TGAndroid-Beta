package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zw0 implements dyc {
    public final byte a;
    public final my0 b;
    public final jy0 c;
    public final String d;

    public zw0(my0 my0Var, jy0 jy0Var, String str, byte b) {
        this.a = b;
        this.b = my0Var;
        this.c = jy0Var;
        this.d = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        kw7 kw7Var;
        byte b = this.a;
        String str = this.d;
        jy0 jy0Var = this.c;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) p1c.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                my0 my0Var2 = this.b;
                jy0 jy0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                        Context context = my0Var2.getContext();
                        int i2 = my0Var2.Q;
                        TLRPC.User user = my0Var2.b0;
                        gx0 gx0Var = new gx0(my0Var2, jy0Var2, str2, tL_buttonTypeRequestPeer, (byte) 0);
                        h8c h8cVar = my0Var2.e;
                        s53.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, gx0Var, h8cVar, new d61(my0Var2, h8cVar));
                        return;
                    } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                        boolean[] zArr = new boolean[1];
                        Boolean bool = tL_requestPeerTypeUser.bot;
                        Boolean bool2 = tL_requestPeerTypeUser.premium;
                        hx0 hx0Var = new hx0(my0Var2, zArr, str2, tL_buttonTypeRequestPeer, jy0Var2);
                        kw7 kw7Var2 = kw7.o2;
                        e R = LaunchActivity.R();
                        if (R == null) {
                            kw7Var = null;
                        } else {
                            kw7Var = kw7.o2;
                            if (kw7Var == null) {
                                kw7 kw7Var3 = new kw7(R, i, bool, bool2, hx0Var);
                                kw7Var3.show();
                                kw7.o2 = kw7Var3;
                                kw7Var = kw7Var3;
                            }
                        }
                        if (kw7Var != null) {
                            kw7Var.setOnDismissListener(new ix0(my0Var2, zArr, jy0Var2, str2));
                            return;
                        }
                        return;
                    } else {
                        Bundle k = rl4.k(15, "onlySelect", "dialogsType", true);
                        k.putLong("requestPeerBotId", my0Var2.b0.id);
                        try {
                            SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                            tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                            k.putByteArray("requestPeerType", serializedData.toByteArray());
                            serializedData.cleanup();
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        boolean[] zArr2 = new boolean[1];
                        ox0 ox0Var = new ox0(my0Var2, k, zArr2, jy0Var2);
                        ox0Var.H2 = new hx0(my0Var2, zArr2, str2, tL_buttonTypeRequestPeer, jy0Var2);
                        e T = LaunchActivity.T();
                        if (T != 0) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            T.showAsSheet(ox0Var, obj3);
                            return;
                        }
                        return;
                    }
                }
                h8c h8cVar2 = my0Var2.e;
                if (tL_error != null) {
                    new d61(my0Var2, h8cVar2).g0(tL_error, false);
                    my0Var2.u(jy0Var2, "requested_chat_failed", my0.x(str2, "req_id"));
                    return;
                }
                new d61(my0Var2, h8cVar2).f0("UNKNOWN_BUTTON", false);
                my0Var2.u(jy0Var2, "requested_chat_failed", my0.x(str2, "req_id"));
                return;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    pq7.v1(my0Var.Q).d4(updates, false);
                    my0Var.u(jy0Var, "requested_chat_sent", my0.x(str, "req_id"));
                    return;
                }
                h8c h8cVar3 = my0Var.e;
                if (tL_error2 != null) {
                    new d61(my0Var, h8cVar3).g0(tL_error2, false);
                    my0Var.u(jy0Var, "requested_chat_failed", my0.x(str, "req_id"));
                    return;
                }
                new d61(my0Var, h8cVar3).f0("UNKNOWN_BUTTON", false);
                my0Var.u(jy0Var, "requested_chat_failed", my0.x(str, "req_id"));
                return;
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    pq7.v1(my0Var.Q).d4(updates2, false);
                    my0Var.u(jy0Var, "requested_chat_sent", my0.x(str, "req_id"));
                    return;
                }
                h8c h8cVar4 = my0Var.e;
                if (tL_error3 != null) {
                    new d61(my0Var, h8cVar4).g0(tL_error3, false);
                    my0Var.u(jy0Var, "requested_chat_failed", my0.x(str, "req_id"));
                    return;
                }
                new d61(my0Var, h8cVar4).f0("UNKNOWN_BUTTON", false);
                my0Var.u(jy0Var, "requested_chat_failed", my0.x(str, "req_id"));
                return;
        }
    }
}
