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
public final class xy3 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public xy3(Object obj, Object obj2, byte b) {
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
                am.f3(new d13((yy3) obj2, (String) obj, tLObject, (byte) 18));
                return;
            case 1:
                am.f3(new g04((sh4) obj2, (ce) obj, (byte) 27));
                return;
            case 2:
                am.f3(new ci4((yi4) obj2, (ce) obj, (byte) 1));
                return;
            case 3:
                am.f3(new qi4((si4) obj2, tL_error, (pi4) obj, (byte) 0));
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                am.f3(new ci4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 5));
                return;
            case 5:
                am.f3(new lp1((xq4) obj2, tL_error, tLObject, (xkc) obj, false, (byte) 20));
                return;
            case 6:
                am.f3(new ci4((xq4) obj2, (Pair) obj, (byte) 11));
                return;
            case 7:
                am.f3(new qi4((jx4) obj2, tLObject, (li7) obj, (byte) 7));
                return;
            case 8:
                am.f3(new qi4((d25) obj2, (String) obj, tLObject, (byte) 8));
                return;
            case 9:
                am.f3(new tb5((ie5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                return;
            case 10:
                vi5 vi5Var = (vi5) obj2;
                if (Objects.equals(vi5Var.a.e, (String) obj)) {
                    am.f3(new ti5(vi5Var, tLObject, (byte) 1));
                    return;
                }
                return;
            case 11:
                am.f3(new tb5((ej5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                return;
            case 12:
                kx5 kx5Var = (kx5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            am.f3(new qi4(kx5Var, (TLRPC.TL_langPackString) langPackString, str, (byte) 25));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                String str2 = LaunchActivity.D1;
                am.f3(new tb5((ce) obj2, tLObject, (w8) obj, tL_error, (byte) 9));
                return;
            case 14:
                String str3 = LaunchActivity.D1;
                am.f3(new ty5((LaunchActivity) obj2, tLObject, (iwb) obj, (byte) 2));
                return;
            case 15:
                am.f3(new tb5((bb6) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                return;
            case 16:
                am.f3(new ty5((wb6) obj2, tLObject, (String) obj, (byte) 11));
                return;
            case 17:
                am.f3(new ty5((tb6) obj2, tLObject, (TLRPC.User) obj, (byte) 14));
                return;
            case 18:
                am.f3(new tb5((tb6) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                return;
            case 19:
                nn6 nn6Var = (nn6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    am.f3(new ty5(nn6Var, bundle, tLObject, (byte) 23));
                    return;
                } else {
                    am.f3(new ek6(nn6Var, (byte) 2));
                    return;
                }
            case 20:
                am.f3(new tb5((sl6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                return;
            case 21:
                am.f3(new ty5((qm6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 27));
                return;
            case 22:
                am.f3(new vm6((mn6) obj2, tLObject, (HashMap) obj, (byte) 2));
                return;
            case 23:
                am.f3(new tb5((mn6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                return;
            case 24:
                rx6 rx6Var = (rx6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && hg4.r(tL_error.text)) {
                    rx6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    return;
                }
                return;
            case 25:
                am.f3(new vm6((rx6) obj2, tLObject, (TLRPC.Document) obj, (byte) 8));
                return;
            case 26:
                rx6 rx6Var2 = (rx6) obj2;
                v15 v15Var = (v15) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    rx6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    rx6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (v15Var != null) {
                    am.f3(v15Var);
                    return;
                }
                return;
            case 27:
                am.f3(new vm6((byte) 16, (y67) obj2, (String) obj, tLObject));
                return;
            case 28:
                am.f3(new vm6((li7) obj2, tLObject, (ArrayList) obj, (byte) 19));
                return;
            default:
                li7 li7Var = (li7) obj2;
                rp2 rp2Var = (rp2) obj;
                if (tL_error == null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (rp2Var != null) {
                        am.f3(rp2Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
