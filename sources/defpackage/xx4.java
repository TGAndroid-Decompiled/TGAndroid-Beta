package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class xx4 implements ihc {
    public final byte a;
    public final phc b;

    public xx4(phc phcVar, byte b) {
        this.a = b;
        this.b = phcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        phc phcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    phcVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    phcVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    phcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    phcVar.a(new ArrayList());
                    return;
                }
        }
    }
}
