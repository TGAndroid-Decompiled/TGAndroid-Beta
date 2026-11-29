package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yga extends ky9 {
    @Override
    public final boolean d(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.Chat) && !de2.B((TLRPC.Chat) tLObject)) {
            return false;
        }
        return true;
    }
}
