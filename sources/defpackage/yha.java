package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yha extends jz9 {
    @Override
    public final boolean d(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.Chat) && !gd2.B((TLRPC.Chat) tLObject)) {
            return false;
        }
        return true;
    }
}
