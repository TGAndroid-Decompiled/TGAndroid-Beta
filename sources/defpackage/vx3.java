package defpackage;

import android.os.Bundle;
import android.util.Pair;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
public final class vx3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public vx3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gl.d3(new kw2((wx3) obj2, (String) obj, tLObject, (byte) 19));
                return;
            case 1:
                gl.d3(new h14((fg4) obj2, (hd) obj, (byte) 24));
                return;
            case 2:
                gl.d3(new h14((lh4) obj2, (hd) obj, (byte) 28));
                return;
            case 3:
                gl.d3(new tg4((fh4) obj2, tL_error, (dh4) obj, (byte) 1));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                gl.d3(new nh4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 2));
                return;
            case 5:
                gl.d3(new po1((op4) obj2, tL_error, tLObject, (vhc) obj, false, (byte) 20));
                return;
            case 6:
                gl.d3(new nh4((op4) obj2, (Pair) obj, (byte) 8));
                return;
            case 7:
                gl.d3(new tg4((byte) 8, (xv4) obj2, (fg7) obj, tLObject));
                return;
            case 8:
                gl.d3(new tg4((pz4) obj2, (String) obj, tLObject, (byte) 9));
                return;
            case 9:
                gl.d3(new e95((ub5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                ig5 ig5Var = (ig5) obj2;
                if (Objects.equals(ig5Var.a.e, (String) obj)) {
                    gl.d3(new nh4(ig5Var, tLObject, (byte) 26));
                    return;
                }
                return;
            case 11:
                gl.d3(new e95((rg5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                yu5 yu5Var = (yu5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            gl.d3(new tg4(yu5Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 27));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.C1;
                gl.d3(new e95((hd) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.C1;
                gl.d3(new uv5((LaunchActivity) obj2, tLObject, (dtb) obj, false, (byte) 5));
                return;
            case 15:
                gl.d3(new e95((l86) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                gl.d3(new uv5((i96) obj2, tLObject, (String) obj, false, (byte) 11));
                return;
            case 17:
                gl.d3(new uv5((e96) obj2, tLObject, (TLRPC.User) obj, false, (byte) 12));
                return;
            case 18:
                gl.d3(new e95((e96) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                xk6 xk6Var = (xk6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    gl.d3(new uv5(xk6Var, bundle, tLObject, (byte) 21));
                    return;
                } else {
                    gl.d3(new ph6(xk6Var, (byte) 2));
                    return;
                }
            case 20:
                gl.d3(new e95((cj6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                gl.d3(new uv5((ak6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 25));
                return;
            case 22:
                gl.d3(new ok6((wk6) obj2, tLObject, (HashMap) obj, (byte) 0));
                return;
            case 23:
                gl.d3(new e95((wk6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                nv6 nv6Var = (nv6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && ue4.r(tL_error.text)) {
                    nv6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                gl.d3(new ok6((nv6) obj2, tLObject, (TLRPC.Document) obj, (byte) 6));
                return;
            case 26:
                nv6 nv6Var2 = (nv6) obj2;
                hz4 hz4Var = (hz4) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    nv6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    nv6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (hz4Var != null) {
                    gl.d3(hz4Var);
                    return;
                }
                return;
            case 27:
                gl.d3(new ok6((byte) 14, (v47) obj2, (String) obj, tLObject));
                return;
            case 28:
                gl.d3(new ok6((fg7) obj2, tLObject, (ArrayList) obj, (byte) 18));
                return;
            default:
                fg7 fg7Var = (fg7) obj2;
                vo2 vo2Var = (vo2) obj;
                if (tL_error == null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    if (vo2Var != null) {
                        gl.d3(vo2Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
