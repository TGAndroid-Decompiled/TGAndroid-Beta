package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zv8 extends y6a {
    public final o6a[] f2;
    public final ProfileActivity g2;

    public zv8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, stb stbVar, int i2, o6a[] o6aVarArr) {
        super(profileActivity2, activity, true, num, i, true, stbVar, i2);
        this.g2 = profileActivity;
        this.f2 = o6aVarArr;
    }

    @Override
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique != null) {
            i = ((e) this.g2).currentAccount;
            if (c3b.v(i, false).k(tL_starGiftUnique.id) != null && ah7.e1().getInt("statusgiftpage", 0) < 2) {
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
        o6a[] o6aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = c3b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ah7.e1().getInt("statusgiftpage", 0) < 2) {
                ah7.e1().edit().putInt("statusgiftpage", ah7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                q0b q0bVar = new q0b(context, i2, ygc.h(i3).e(), profileActivity.A0, null);
                q0bVar.i2(k, null);
                q0bVar.n2();
                q0bVar.show();
                o6a o6aVar = o6aVarArr[0];
                if (o6aVar != null) {
                    profileActivity.T5 = null;
                    o6aVar.dismiss();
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
        ah7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        messagesController.v5(j, tL_inputEmojiStatusCollectible, tL_starGiftUnique);
        cm cmVar = profileActivity.G;
        if (cmVar != null) {
            if (l == null) {
                if (profileActivity.F2 == null) {
                    cmVar.g(profileActivity.i2(), true);
                } else {
                    cmVar.g(null, true);
                }
            } else {
                cmVar.j(l.longValue(), true);
            }
            cm cmVar2 = profileActivity.G;
            if (tL_starGiftUnique != null) {
                z = true;
            } else {
                z = false;
            }
            cmVar2.m(z, true);
        }
        if (l != null) {
            mn mnVar = profileActivity.e0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            mnVar.a(obj);
        }
        profileActivity.M3();
        profileActivity.O3();
        o6a o6aVar2 = o6aVarArr[0];
        if (o6aVar2 != null) {
            profileActivity.T5 = null;
            o6aVar2.dismiss();
        }
    }
}
