package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class zo3 extends xja {
    public final oja[] i2;
    public final gq3 j2;

    public zo3(gq3 gq3Var, gq3 gq3Var2, Activity activity, Integer num, h8c h8cVar, oja[] ojaVarArr) {
        super(gq3Var2, activity, true, num, 0, h8cVar);
        this.j2 = gq3Var;
        this.i2 = ojaVarArr;
    }

    @Override
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.j2).currentAccount;
            if (ygb.v(i, false).k(tL_starGiftUnique.id) != null && pq7.f1().getInt("statusgiftpage", 0) < 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        h8c h8cVar;
        TLRPC.TL_emojiStatusEmpty tL_emojiStatusEmpty;
        oja[] ojaVarArr = this.i2;
        gq3 gq3Var = this.j2;
        if (l == null) {
            tL_emojiStatusEmpty = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) gq3Var).currentAccount;
            TL_stars.SavedStarGift k = ygb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && pq7.f1().getInt("statusgiftpage", 0) < 2) {
                pq7.f1().edit().putInt("statusgiftpage", pq7.f1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) gq3Var).currentAccount;
                i3 = ((e) gq3Var).currentAccount;
                long e = hwc.h(i3).e();
                h8cVar = ((e) gq3Var).resourceProvider;
                meb mebVar = new meb(context, i2, e, h8cVar, null);
                mebVar.n2(k, null);
                mebVar.t2();
                mebVar.show();
                oja ojaVar = ojaVarArr[0];
                if (ojaVar != null) {
                    gq3Var.Q0 = null;
                    ojaVar.dismiss();
                    return;
                }
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
            tL_emojiStatusEmpty = tL_inputEmojiStatusCollectible;
            if (num != null) {
                tL_inputEmojiStatusCollectible.flags |= 1;
                tL_inputEmojiStatusCollectible.until = num.intValue();
                tL_emojiStatusEmpty = tL_inputEmojiStatusCollectible;
            }
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = l.longValue();
            tL_emojiStatusEmpty = tL_emojiStatus;
            if (num != null) {
                tL_emojiStatus.flags |= 1;
                tL_emojiStatus.until = num.intValue();
                tL_emojiStatusEmpty = tL_emojiStatus;
            }
        }
        gq3Var.getMessagesController().A5(tL_emojiStatusEmpty, tL_starGiftUnique);
        if (l != null) {
            ap apVar = gq3Var.J3;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            apVar.a(obj);
        }
        oja ojaVar2 = ojaVarArr[0];
        if (ojaVar2 != null) {
            gq3Var.Q0 = null;
            ojaVar2.dismiss();
        }
    }
}
