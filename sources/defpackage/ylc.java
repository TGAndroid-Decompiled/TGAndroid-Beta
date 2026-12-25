package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ylc extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    public static yrc i(TL_wallet.walletTransaction wallettransaction, zlc zlcVar) {
        String a;
        yrc M = yrc.M(ylc.class);
        xlc xlcVar = new xlc(wallettransaction);
        xlcVar.set(wallettransaction);
        xlcVar.id = wallettransaction.id;
        xlcVar.random_id = wallettransaction.random_id;
        xlcVar.gasless = wallettransaction.gasless;
        xlcVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        xlcVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        xlcVar.nft = wallettransaction.nft;
        M.H = xlcVar;
        M.I = zlcVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (walletTransactionPeer == null) {
            a = null;
        } else {
            a = zlcVar.a(walletTransactionPeer.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof xlc) {
            wallettransaction3 = ((xlc) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof xlc) {
            wallettransaction4 = ((xlc) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.D0(wallettransaction, wallettransaction2) && !c.D0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((amc) view).h((TL_wallet.walletTransaction) yrcVar.H, (zlc) yrcVar.I, z);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        Object obj = yrcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = yrcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new amc(i, z6cVar, context);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        Object obj = yrcVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = yrcVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}
