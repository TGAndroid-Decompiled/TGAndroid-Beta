package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class yx4 implements lhc {
    public final byte a;
    public final shc b;

    public yx4(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    shcVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    shcVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    shcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    shcVar.a(new ArrayList());
                    return;
                }
        }
    }
}
