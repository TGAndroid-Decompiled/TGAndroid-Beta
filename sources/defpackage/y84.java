package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y84 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public y84(Object obj, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = z;
    }

    @Override
    public final void run() {
        String G;
        int i;
        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                h94 h94Var = (h94) obj;
                ic3 ic3Var = h94Var.N;
                byte b2 = h94Var.a[i2].a.b;
                ik U = ic3Var.U();
                ic3Var.V(U, 1033, new iw2(U, i2, b2, z));
                return;
            case 1:
                h41 b0 = h41.b0((vi4) obj);
                if (z) {
                    G = fg6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = fg6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                z31 I = b0.I(i, G, fg6.M0(2131750621, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                qh7 qh7Var = (qh7) obj;
                int i3 = 0;
                while (i3 < qh7Var.I0.size()) {
                    if (((wg7) qh7Var.I0.get(i3)).a == i2) {
                        qh7Var.I0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                qh7Var.J0 = null;
                qh7Var.K0.clear();
                qh7Var.getNotificationCenter().k(186, new Object[0]);
                if (z) {
                    qh7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((vea) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 4:
                oqa oqaVar = ((noa) obj).a;
                e eVar = oqaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = oqa.a0(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(oqaVar.g1.id);
                        TLRPC.ChatFull chatFull = oqaVar.g1;
                        chatFull.flags2 |= 4194304;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab a0 = oqa.a0(i2, true);
                        tL_account_setMainProfileTab2.tab = a0;
                        TLRPC.UserFull userFull = oqaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= 1048576;
                            userFull.main_tab = a0;
                            eVar.getMessagesStorage().m2(oqaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    oqaVar.S1(true);
                    return;
                }
                return;
            default:
                x4b x4bVar = (x4b) obj;
                if (z) {
                    x4bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) x4bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public y84(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
