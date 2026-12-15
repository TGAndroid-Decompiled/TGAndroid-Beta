package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class zz4 implements qmc {
    public final byte a;
    public final xmc b;

    public zz4(xmc xmcVar, byte b) {
        this.a = b;
        this.b = xmcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    xmcVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    xmcVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    xmcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    xmcVar.a(new ArrayList());
                    return;
                }
        }
    }
}
