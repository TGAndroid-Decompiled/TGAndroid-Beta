package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class w85 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public z85 b;
    public byte[] c;

    @Override
    public final void close() {
        this.b.close();
    }
}
