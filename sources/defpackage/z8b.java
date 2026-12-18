package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class z8b implements yvc {
    public final byte a;
    public final pcb b;

    public z8b(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                pcbVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    pcbVar.P0 = true;
                }
                pcbVar.dismiss();
                return;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview == null) {
                    pcbVar.getClass();
                    return;
                }
                pcbVar.q3 = stargiftupgradepreview.sample_attributes;
                pcbVar.r3 = stargiftupgradepreview.prices;
                pcbVar.s3 = stargiftupgradepreview.next_prices;
                pcbVar.c2();
                return;
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                pcbVar.K2 = false;
                pcbVar.L2 = true;
                if (savedStarGift != null) {
                    pcbVar.o3 = Boolean.valueOf(savedStarGift.unsaved);
                    ug7 ug7Var = pcbVar.E2;
                    if (ug7Var != null && (message = ug7Var.k) != null) {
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
                        pcbVar.i2(ug7Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
