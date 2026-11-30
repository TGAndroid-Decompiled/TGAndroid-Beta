package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class yta implements gfc {
    public final byte a;
    public final kxa b;

    public yta(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                kxaVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    kxaVar.O0 = true;
                }
                kxaVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    kxaVar.getClass();
                    return;
                }
                kxaVar.m3 = stargiftupgradepreview.sample_attributes;
                kxaVar.n3 = stargiftupgradepreview.prices;
                kxaVar.o3 = stargiftupgradepreview.next_prices;
                kxaVar.f2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                kxaVar.I2 = false;
                kxaVar.J2 = true;
                if (savedStarGift != null) {
                    kxaVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    y57 y57Var = kxaVar.C2;
                    if (y57Var != null && (message = y57Var.k) != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                            boolean z = tL_messageActionStarGiftUnique.saved;
                            boolean z2 = !savedStarGift.unsaved;
                            if (z != z2) {
                                tL_messageActionStarGiftUnique.saved = z2;
                            } else {
                                return;
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                            boolean z3 = tL_messageActionStarGift.saved;
                            boolean z4 = !savedStarGift.unsaved;
                            if (z3 != z4) {
                                tL_messageActionStarGift.saved = z4;
                            } else {
                                return;
                            }
                        }
                        kxaVar.m2(y57Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
