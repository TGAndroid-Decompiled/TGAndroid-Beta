package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
public final class wlc extends TL_wallet.walletTransactionPeerAddress {
    public wlc(String str) {
        this.address = str;
    }
}
