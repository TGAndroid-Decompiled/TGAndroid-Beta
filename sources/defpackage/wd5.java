package defpackage;

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class wd5 implements Runnable {
    public final byte a;
    public final c b;
    public final boolean[] c;
    public final jhe d;
    public final vg5 e;

    public wd5(c cVar, boolean[] zArr, jhe jheVar, vg5 vg5Var, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = zArr;
        this.d = jheVar;
        this.e = vg5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vg5 vg5Var = this.e;
        final jhe jheVar = this.d;
        final boolean[] zArr = this.c;
        c cVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine2 = cVar.b;
                    if (walletEngine2 == null) {
                        jheVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine2.previewTonConnect(vg5Var, new jhe() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                jhe jheVar2 = jheVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            jheVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            jheVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    WalletEngine2 walletEngine22 = cVar.b;
                    if (walletEngine22 == null) {
                        jheVar.a(null, "NULL_ENGINE");
                        return;
                    } else {
                        walletEngine22.previewTonConnect(vg5Var, new jhe() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                byte b2 = r1;
                                jhe jheVar2 = jheVar;
                                boolean[] zArr2 = zArr;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                                String str = (String) obj2;
                                switch (b2) {
                                    case 0:
                                        if (!zArr2[0]) {
                                            jheVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                    default:
                                        if (!zArr2[0]) {
                                            jheVar2.a(wallettransaction, str);
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                }
                return;
        }
    }
}
