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
public final class zy3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public zy3(Object obj, Object obj2, byte b) {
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
                bm.f3(new nx2((az3) obj2, (String) obj, tLObject, (byte) 19));
                return;
            case 1:
                bm.f3(new i04((th4) obj2, (de) obj, (byte) 27));
                return;
            case 2:
                bm.f3(new di4((zi4) obj2, (de) obj, (byte) 1));
                return;
            case 3:
                bm.f3(new ii4((ti4) obj2, tL_error, (ri4) obj, (byte) 1));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                bm.f3(new di4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 5));
                return;
            case 5:
                bm.f3(new np1((zq4) obj2, tL_error, tLObject, (glc) obj, false, (byte) 20));
                return;
            case 6:
                bm.f3(new di4((zq4) obj2, (Pair) obj, (byte) 11));
                return;
            case 7:
                bm.f3(new ii4((byte) 8, (lx4) obj2, (xi7) obj, tLObject));
                return;
            case 8:
                bm.f3(new ii4((d25) obj2, (String) obj, tLObject, (byte) 9));
                return;
            case 9:
                bm.f3(new tb5((ie5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                wi5 wi5Var = (wi5) obj2;
                if (Objects.equals(wi5Var.a.e, (String) obj)) {
                    bm.f3(new ui5(wi5Var, tLObject, (byte) 1));
                    return;
                }
                return;
            case 11:
                bm.f3(new tb5((fj5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                mx5 mx5Var = (mx5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            bm.f3(new ii4(mx5Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 26));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.C1;
                bm.f3(new tb5((de) obj2, tLObject, (w8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.C1;
                bm.f3(new ry5((LaunchActivity) obj2, tLObject, (mwb) obj, false, (byte) 5));
                return;
            case 15:
                bm.f3(new tb5((cb6) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                bm.f3(new ry5((xb6) obj2, tLObject, (String) obj, false, (byte) 11));
                return;
            case 17:
                bm.f3(new ry5((ub6) obj2, tLObject, (TLRPC.User) obj, false, (byte) 12));
                return;
            case 18:
                bm.f3(new tb5((ub6) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                nn6 nn6Var = (nn6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    bm.f3(new ry5(nn6Var, bundle, tLObject, (byte) 21));
                    return;
                } else {
                    bm.f3(new fk6(nn6Var, (byte) 2));
                    return;
                }
            case 20:
                bm.f3(new tb5((tl6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                bm.f3(new ry5((rm6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 25));
                return;
            case 22:
                bm.f3(new fn6((mn6) obj2, tLObject, (HashMap) obj, (byte) 0));
                return;
            case 23:
                bm.f3(new tb5((mn6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                dy6 dy6Var = (dy6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && ig4.r(tL_error.text)) {
                    dy6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                bm.f3(new fn6((dy6) obj2, tLObject, (TLRPC.Document) obj, (byte) 6));
                return;
            case 26:
                dy6 dy6Var2 = (dy6) obj2;
                v15 v15Var = (v15) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    dy6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    dy6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (v15Var != null) {
                    bm.f3(v15Var);
                    return;
                }
                return;
            case 27:
                bm.f3(new fn6((byte) 14, (k77) obj2, (String) obj, tLObject));
                return;
            case 28:
                bm.f3(new fn6((xi7) obj2, tLObject, (ArrayList) obj, (byte) 17));
                return;
            default:
                xi7 xi7Var = (xi7) obj2;
                sp2 sp2Var = (sp2) obj;
                if (tL_error == null) {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (sp2Var != null) {
                        bm.f3(sp2Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
