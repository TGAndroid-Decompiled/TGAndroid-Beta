package defpackage;

import java.util.function.ToDoubleFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x48 implements ToDoubleFunction {
    public final byte a;

    public x48(byte b) {
        this.a = b;
    }

    @Override
    public final double applyAsDouble(Object obj) {
        switch (this.a) {
            case 0:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 1:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 2:
                return ((TLRPC.TL_topPeer) obj).rating;
            case 3:
                return q9b.V0((TL_stars.starGiftAttributeBackdrop) obj);
            case 4:
                return q9b.V0((TL_stars.starGiftAttributePattern) obj);
            case 5:
                return q9b.V0((TL_stars.starGiftAttributeModel) obj);
            default:
                return ((u1d) obj).a;
        }
    }
}
