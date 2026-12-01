package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z74 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public z74(Object obj, int i, boolean z, byte b) {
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
                i84 i84Var = (i84) obj;
                kb3 kb3Var = i84Var.N;
                byte b2 = i84Var.a[i2].a.b;
                tj U = kb3Var.U();
                kb3Var.V(U, 1033, new kv2(U, i2, b2, z));
                return;
            case 1:
                p31 b0 = p31.b0((lh4) obj);
                if (z) {
                    G = ue6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = ue6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                h31 I = b0.I(i, G, ue6.M0(2131750620, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                fg7 fg7Var = (fg7) obj;
                int i3 = 0;
                while (i3 < fg7Var.G0.size()) {
                    if (((lf7) fg7Var.G0.get(i3)).a == i2) {
                        fg7Var.G0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                fg7Var.H0 = null;
                fg7Var.I0.clear();
                fg7Var.getNotificationCenter().k(184, new Object[0]);
                if (z) {
                    fg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((oca) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 4:
                foa foaVar = ((dma) obj).a;
                e eVar = foaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = foa.Y(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(foaVar.g1.id);
                        TLRPC.ChatFull chatFull = foaVar.g1;
                        chatFull.flags2 |= 4194304;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab Y = foa.Y(i2, true);
                        tL_account_setMainProfileTab2.tab = Y;
                        TLRPC.UserFull userFull = foaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= 1048576;
                            userFull.main_tab = Y;
                            eVar.getMessagesStorage().l2(foaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    foaVar.N1(true);
                    return;
                }
                return;
            default:
                j2b j2bVar = (j2b) obj;
                if (z) {
                    j2bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) j2bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public z74(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
