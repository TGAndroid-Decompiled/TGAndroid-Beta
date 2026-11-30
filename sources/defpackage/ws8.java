package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ws8 extends y3a {
    public final o3a[] f2;
    public final ProfileActivity g2;

    public ws8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, kqb kqbVar, int i2, o3a[] o3aVarArr) {
        super(profileActivity2, activity, true, num, i, true, kqbVar, i2);
        this.g2 = profileActivity;
        this.f2 = o3aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (wza.v(i, false).k(tL_starGiftUnique.id) != null && ce7.e1().getInt("statusgiftpage", 0) < 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible;
        Long l2;
        long j;
        boolean z;
        int i;
        int i2;
        int i3;
        o3a[] o3aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = wza.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ce7.e1().getInt("statusgiftpage", 0) < 2) {
                ce7.e1().edit().putInt("statusgiftpage", ce7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                kxa kxaVar = new kxa(context, i2, pdc.h(i3).e(), profileActivity.A0, null);
                kxaVar.o2(k, null);
                kxaVar.t2();
                kxaVar.show();
                o3a o3aVar = o3aVarArr[0];
                if (o3aVar != null) {
                    profileActivity.T5 = null;
                    o3aVar.dismiss();
                    return;
                }
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible2 = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible2.collectible_id = tL_starGiftUnique.id;
            tL_inputEmojiStatusCollectible = tL_inputEmojiStatusCollectible2;
            if (num != null) {
                tL_inputEmojiStatusCollectible2.flags |= 1;
                tL_inputEmojiStatusCollectible2.until = num.intValue();
                tL_inputEmojiStatusCollectible = tL_inputEmojiStatusCollectible2;
            }
        } else if (l == null) {
            tL_inputEmojiStatusCollectible = new TLRPC.TL_emojiStatusEmpty();
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = l.longValue();
            tL_inputEmojiStatusCollectible = tL_emojiStatus;
            if (num != null) {
                tL_emojiStatus.flags |= 1;
                tL_emojiStatus.until = num.intValue();
                tL_inputEmojiStatusCollectible = tL_emojiStatus;
            }
        }
        if (tL_starGiftUnique != null) {
            l2 = Long.valueOf(tL_starGiftUnique.id);
        } else {
            l2 = null;
        }
        profileActivity.F = l2;
        ce7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        messagesController.u5(j, tL_inputEmojiStatusCollectible, tL_starGiftUnique);
        tl tlVar = profileActivity.G;
        if (tlVar != null) {
            if (l == null) {
                if (profileActivity.F2 == null) {
                    tlVar.g(profileActivity.h2(), true);
                } else {
                    tlVar.g(null, true);
                }
            } else {
                tlVar.j(l.longValue(), true);
            }
            tl tlVar2 = profileActivity.G;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            tlVar2.m(z, true);
        }
        if (l != null) {
            ym ymVar = profileActivity.e0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            ymVar.a(obj);
        }
        profileActivity.L3();
        profileActivity.N3();
        o3a o3aVar2 = o3aVarArr[0];
        if (o3aVar2 != null) {
            profileActivity.T5 = null;
            o3aVar2.dismiss();
        }
    }
}
