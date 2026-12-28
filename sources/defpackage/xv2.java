package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xv2 extends c6 {
    public final bw2 a;

    public xv2(bw2 bw2Var) {
        this.a = bw2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        bw2 bw2Var = this.a;
        if (i == -1) {
            bw2Var.finishFragment();
        } else if (i == 1 && bw2Var.b.getText().length() != 0) {
            qzc b2 = bw2Var.getMessagesController().b2(Long.valueOf(bw2Var.L));
            rzc c2 = bw2Var.getMessagesController().c2(bw2Var.L);
            b2.first_name = bw2Var.b.getText().toString();
            b2.last_name = bw2Var.c.getText().toString();
            b2.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = bw2Var.d.getTextWithEntities();
            bw2Var.getMessagesController().p4(b2, false, false);
            hx2 contactsController = bw2Var.getContactsController();
            if (bw2Var.O && bw2Var.b0) {
                z = true;
            } else {
                z = false;
            }
            contactsController.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.id = contactsController.getMessagesController().u1(b2);
            tLMethod.first_name = b2.first_name;
            tLMethod.last_name = b2.last_name;
            String str = b2.phone;
            tLMethod.phone = str;
            tLMethod.add_phone_privacy_exception = z;
            if (str == null) {
                tLMethod.phone = "";
            } else if (str.length() > 0 && !tLMethod.phone.startsWith("+")) {
                tLMethod.phone = "+" + tLMethod.phone;
            }
            if (textWithEntities != null) {
                tLMethod.note = textWithEntities;
            }
            contactsController.getConnectionsManager().sendRequest(tLMethod, new wm(contactsController, b2, (byte) 27), 6);
            i2 = ((e) bw2Var).currentAccount;
            gj7.w1(i2).c4.edit().putInt("dialog_bar_vis3" + bw2Var.L, 3).commit();
            bw2Var.getNotificationCenter().k(2, 1);
            bw2Var.getNotificationCenter().k(yv7.S0, Long.valueOf(bw2Var.L));
            if (c2 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    c2.flags2 |= 4194304;
                    c2.note = textWithEntities;
                } else {
                    c2.flags2 &= -4194305;
                    c2.note = null;
                }
                i3 = ((e) bw2Var).currentAccount;
                xl7.b0(i3).q2(c2, true);
                bw2Var.getNotificationCenter().k(yv7.G0, Long.valueOf(c2.id), c2);
            }
            bw2Var.finishFragment();
            aw2 aw2Var = bw2Var.S;
            if (aw2Var != null) {
                aw2Var.b();
            }
        }
    }
}
