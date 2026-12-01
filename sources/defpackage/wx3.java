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
public final class wx3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public wx3(Object obj, Object obj2, byte b) {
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
                gl.d3(new kw2((xx3) obj2, (String) obj, tLObject, (byte) 19));
                return;
            case 1:
                gl.d3(new i14((gg4) obj2, (hd) obj, (byte) 24));
                return;
            case 2:
                gl.d3(new i14((mh4) obj2, (hd) obj, (byte) 28));
                return;
            case 3:
                gl.d3(new ug4((gh4) obj2, tL_error, (eh4) obj, (byte) 1));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                gl.d3(new oh4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 2));
                return;
            case 5:
                gl.d3(new po1((pp4) obj2, tL_error, tLObject, (shc) obj, false, (byte) 20));
                return;
            case 6:
                gl.d3(new oh4((pp4) obj2, (Pair) obj, (byte) 8));
                return;
            case 7:
                gl.d3(new ug4((byte) 8, (yv4) obj2, (fg7) obj, tLObject));
                return;
            case 8:
                gl.d3(new ug4((qz4) obj2, (String) obj, tLObject, (byte) 9));
                return;
            case 9:
                gl.d3(new f95((ub5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                jg5 jg5Var = (jg5) obj2;
                if (Objects.equals(jg5Var.a.e, (String) obj)) {
                    gl.d3(new oh4(jg5Var, tLObject, (byte) 26));
                    return;
                }
                return;
            case 11:
                gl.d3(new f95((sg5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                zu5 zu5Var = (zu5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            gl.d3(new ug4(zu5Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 27));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.C1;
                gl.d3(new f95((hd) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.C1;
                gl.d3(new vv5((LaunchActivity) obj2, tLObject, (btb) obj, false, (byte) 5));
                return;
            case 15:
                gl.d3(new f95((m86) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                gl.d3(new vv5((i96) obj2, tLObject, (String) obj, false, (byte) 11));
                return;
            case 17:
                gl.d3(new vv5((f96) obj2, tLObject, (TLRPC.User) obj, false, (byte) 12));
                return;
            case 18:
                gl.d3(new f95((f96) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                yk6 yk6Var = (yk6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    gl.d3(new vv5(yk6Var, bundle, tLObject, (byte) 21));
                    return;
                } else {
                    gl.d3(new qh6(yk6Var, (byte) 2));
                    return;
                }
            case 20:
                gl.d3(new f95((dj6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                gl.d3(new vv5((bk6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 25));
                return;
            case 22:
                gl.d3(new pk6((xk6) obj2, tLObject, (HashMap) obj, (byte) 0));
                return;
            case 23:
                gl.d3(new f95((xk6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                ov6 ov6Var = (ov6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && ve4.r(tL_error.text)) {
                    ov6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                gl.d3(new pk6((ov6) obj2, tLObject, (TLRPC.Document) obj, (byte) 6));
                return;
            case 26:
                ov6 ov6Var2 = (ov6) obj2;
                iz4 iz4Var = (iz4) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    ov6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    ov6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (iz4Var != null) {
                    gl.d3(iz4Var);
                    return;
                }
                return;
            case 27:
                gl.d3(new pk6((byte) 14, (w47) obj2, (String) obj, tLObject));
                return;
            case 28:
                gl.d3(new pk6((fg7) obj2, tLObject, (ArrayList) obj, (byte) 18));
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
