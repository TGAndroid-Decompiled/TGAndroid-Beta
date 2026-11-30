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
public final class yw3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public yw3(Object obj, Object obj2, byte b) {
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
                hl.d3(new nv2((zw3) obj2, (String) obj, tLObject, (byte) 20));
                return;
            case 1:
                hl.d3(new hy3((kf4) obj2, (id) obj, (byte) 25));
                return;
            case 2:
                hl.d3(new hy3((qg4) obj2, (id) obj, (byte) 29));
                return;
            case 3:
                hl.d3(new uf4((kg4) obj2, tL_error, (ig4) obj, (byte) 2));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                hl.d3(new vf4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 3));
                return;
            case 5:
                hl.d3(new co1((so4) obj2, tL_error, tLObject, (ngc) obj, false, (byte) 20));
                return;
            case 6:
                hl.d3(new vf4((so4) obj2, (Pair) obj, (byte) 9));
                return;
            case 7:
                hl.d3(new uf4((byte) 9, (bv4) obj2, (ef7) obj, tLObject));
                return;
            case 8:
                hl.d3(new uf4((ty4) obj2, (String) obj, tLObject, (byte) 10));
                return;
            case 9:
                hl.d3(new h85((wa5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                lf5 lf5Var = (lf5) obj2;
                if (Objects.equals(lf5Var.a.e, (String) obj)) {
                    hl.d3(new vf4(lf5Var, tLObject, (byte) 27));
                    return;
                }
                return;
            case 11:
                hl.d3(new h85((uf5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                bu5 bu5Var = (bu5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            hl.d3(new uf4(bu5Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 28));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.C1;
                hl.d3(new h85((id) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                return;
            case 14:
                String str3 = LaunchActivity.C1;
                hl.d3(new ou5((LaunchActivity) obj2, tLObject, (wrb) obj, (byte) 6));
                return;
            case 15:
                hl.d3(new h85((p76) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                hl.d3(new ou5((k86) obj2, tLObject, (String) obj, (byte) 12));
                return;
            case 17:
                hl.d3(new ou5((Object) ((h86) obj2), (Object) tLObject, (TLRPC.User) obj, (byte) 13));
                return;
            case 18:
                hl.d3(new h85((h86) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                ak6 ak6Var = (ak6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    hl.d3(new ou5(ak6Var, bundle, tLObject, (byte) 22));
                    return;
                } else {
                    hl.d3(new sg6(ak6Var, (byte) 2));
                    return;
                }
            case 20:
                hl.d3(new h85((fi6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                hl.d3(new ou5((dj6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 26));
                return;
            case 22:
                hl.d3(new ij6((zj6) obj2, tLObject, (HashMap) obj, (byte) 1));
                return;
            case 23:
                hl.d3(new h85((zj6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                qu6 qu6Var = (qu6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && zd4.r(tL_error.text)) {
                    qu6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                hl.d3(new ij6((qu6) obj2, tLObject, (TLRPC.Document) obj, (byte) 7));
                return;
            case 26:
                qu6 qu6Var2 = (qu6) obj2;
                ly4 ly4Var = (ly4) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    qu6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    qu6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (ly4Var != null) {
                    hl.d3(ly4Var);
                    return;
                }
                return;
            case 27:
                hl.d3(new ij6((x37) obj2, (String) obj, tLObject, (byte) 15));
                return;
            case 28:
                hl.d3(new ij6((ef7) obj2, tLObject, (ArrayList) obj, (byte) 19));
                return;
            default:
                ef7 ef7Var = (ef7) obj2;
                co2 co2Var = (co2) obj;
                if (tL_error == null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    if (co2Var != null) {
                        hl.d3(co2Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
