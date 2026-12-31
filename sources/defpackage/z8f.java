package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class z8f extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    public static aff i(TL_wallet.walletTransaction wallettransaction, a9f a9fVar) {
        String a;
        aff M = aff.M(z8f.class);
        y8f y8fVar = new y8f(wallettransaction);
        y8fVar.set(wallettransaction);
        y8fVar.id = wallettransaction.id;
        y8fVar.random_id = wallettransaction.random_id;
        y8fVar.gasless = wallettransaction.gasless;
        y8fVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        y8fVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        y8fVar.nft = wallettransaction.nft;
        M.H = y8fVar;
        M.I = a9fVar;
        dcd dcdVar = wallettransaction.peer;
        if (dcdVar == null) {
            a = null;
        } else {
            a = a9fVar.a(dcdVar.address);
        }
        M.m = a;
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.walletTransaction wallettransaction4;
        if (wallettransaction instanceof y8f) {
            wallettransaction3 = ((y8f) wallettransaction).a;
        } else {
            wallettransaction3 = wallettransaction;
        }
        if (wallettransaction2 instanceof y8f) {
            wallettransaction4 = ((y8f) wallettransaction2).a;
        } else {
            wallettransaction4 = wallettransaction2;
        }
        if (wallettransaction3 != wallettransaction4 && !c.D0(wallettransaction, wallettransaction2) && !c.D0(wallettransaction3, wallettransaction4)) {
            return false;
        }
        return true;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((b9f) view).h((TL_wallet.walletTransaction) affVar.H, (a9f) affVar.I, z);
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        Object obj = affVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = affVar2.H;
            if (obj2 instanceof TL_wallet.walletTransaction) {
                return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
            }
            return false;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new b9f(i, wueVar, context);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        Object obj = affVar.H;
        if (obj instanceof TL_wallet.walletTransaction) {
            Object obj2 = affVar2.H;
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
