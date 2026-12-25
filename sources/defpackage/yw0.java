package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yw0 implements vwc {
    public final byte a;
    public final ly0 b;
    public final iy0 c;
    public final String d;

    public yw0(ly0 ly0Var, iy0 iy0Var, String str, byte b) {
        this.a = b;
        this.b = ly0Var;
        this.c = iy0Var;
        this.d = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        wv7 wv7Var;
        byte b = this.a;
        String str = this.d;
        iy0 iy0Var = this.c;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) i0c.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                ly0 ly0Var2 = this.b;
                iy0 iy0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer != null) {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot) {
                        Context context = ly0Var2.getContext();
                        int i2 = ly0Var2.Q;
                        TLRPC.User user = ly0Var2.b0;
                        fx0 fx0Var = new fx0(ly0Var2, iy0Var2, str2, tL_buttonTypeRequestPeer, (byte) 0);
                        z6c z6cVar = ly0Var2.e;
                        q53.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, fx0Var, z6cVar, new b61(ly0Var2, z6cVar));
                        return;
                    } else if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                        boolean[] zArr = new boolean[1];
                        Boolean bool = tL_requestPeerTypeUser.bot;
                        Boolean bool2 = tL_requestPeerTypeUser.premium;
                        gx0 gx0Var = new gx0(ly0Var2, zArr, str2, tL_buttonTypeRequestPeer, iy0Var2);
                        wv7 wv7Var2 = wv7.o2;
                        e R = LaunchActivity.R();
                        if (R == null) {
                            wv7Var = null;
                        } else {
                            wv7Var = wv7.o2;
                            if (wv7Var == null) {
                                wv7 wv7Var3 = new wv7(R, i, bool, bool2, gx0Var);
                                wv7Var3.show();
                                wv7.o2 = wv7Var3;
                                wv7Var = wv7Var3;
                            }
                        }
                        if (wv7Var != null) {
                            wv7Var.setOnDismissListener(new hx0(ly0Var2, zArr, iy0Var2, str2));
                            return;
                        }
                        return;
                    } else {
                        Bundle k = pl4.k(15, "onlySelect", "dialogsType", true);
                        k.putLong("requestPeerBotId", ly0Var2.b0.id);
                        try {
                            SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                            tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                            k.putByteArray("requestPeerType", serializedData.toByteArray());
                            serializedData.cleanup();
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        boolean[] zArr2 = new boolean[1];
                        nx0 nx0Var = new nx0(ly0Var2, k, zArr2, iy0Var2);
                        nx0Var.H2 = new gx0(ly0Var2, zArr2, str2, tL_buttonTypeRequestPeer, iy0Var2);
                        e T = LaunchActivity.T();
                        if (T != 0) {
                            ?? obj3 = new Object();
                            obj3.a = true;
                            T.showAsSheet(nx0Var, obj3);
                            return;
                        }
                        return;
                    }
                }
                z6c z6cVar2 = ly0Var2.e;
                if (tL_error != null) {
                    new b61(ly0Var2, z6cVar2).g0(tL_error, false);
                    ly0Var2.u(iy0Var2, "requested_chat_failed", ly0.x(str2, "req_id"));
                    return;
                }
                new b61(ly0Var2, z6cVar2).f0("UNKNOWN_BUTTON", false);
                ly0Var2.u(iy0Var2, "requested_chat_failed", ly0.x(str2, "req_id"));
                return;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    cq7.w1(ly0Var.Q).e4(updates, false);
                    ly0Var.u(iy0Var, "requested_chat_sent", ly0.x(str, "req_id"));
                    return;
                }
                z6c z6cVar3 = ly0Var.e;
                if (tL_error2 != null) {
                    new b61(ly0Var, z6cVar3).g0(tL_error2, false);
                    ly0Var.u(iy0Var, "requested_chat_failed", ly0.x(str, "req_id"));
                    return;
                }
                new b61(ly0Var, z6cVar3).f0("UNKNOWN_BUTTON", false);
                ly0Var.u(iy0Var, "requested_chat_failed", ly0.x(str, "req_id"));
                return;
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 != null) {
                    cq7.w1(ly0Var.Q).e4(updates2, false);
                    ly0Var.u(iy0Var, "requested_chat_sent", ly0.x(str, "req_id"));
                    return;
                }
                z6c z6cVar4 = ly0Var.e;
                if (tL_error3 != null) {
                    new b61(ly0Var, z6cVar4).g0(tL_error3, false);
                    ly0Var.u(iy0Var, "requested_chat_failed", ly0.x(str, "req_id"));
                    return;
                }
                new b61(ly0Var, z6cVar4).f0("UNKNOWN_BUTTON", false);
                ly0Var.u(iy0Var, "requested_chat_failed", ly0.x(str, "req_id"));
                return;
        }
    }
}
