package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yv2 extends c6 {
    public final cw2 a;

    public yv2(cw2 cw2Var) {
        this.a = cw2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        cw2 cw2Var = this.a;
        if (i == -1) {
            cw2Var.finishFragment();
        } else if (i == 1 && cw2Var.b.getText().length() != 0) {
            k2d b2 = cw2Var.getMessagesController().b2(Long.valueOf(cw2Var.L));
            l2d c2 = cw2Var.getMessagesController().c2(cw2Var.L);
            b2.first_name = cw2Var.b.getText().toString();
            b2.last_name = cw2Var.c.getText().toString();
            b2.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = cw2Var.d.getTextWithEntities();
            cw2Var.getMessagesController().n4(b2, false, false);
            jx2 contactsController = cw2Var.getContactsController();
            if (cw2Var.O && cw2Var.b0) {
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
            i2 = ((e) cw2Var).currentAccount;
            mk7.w1(i2).c4.edit().putInt("dialog_bar_vis3" + cw2Var.L, 3).commit();
            cw2Var.getNotificationCenter().k(2, 1);
            cw2Var.getNotificationCenter().k(ex7.S0, Long.valueOf(cw2Var.L));
            if (c2 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    c2.flags2 |= 4194304;
                    c2.note = textWithEntities;
                } else {
                    c2.flags2 &= -4194305;
                    c2.note = null;
                }
                i3 = ((e) cw2Var).currentAccount;
                cn7.c0(i3).r2(c2, true);
                cw2Var.getNotificationCenter().k(ex7.G0, Long.valueOf(c2.id), c2);
            }
            cw2Var.finishFragment();
            bw2 bw2Var = cw2Var.S;
            if (bw2Var != null) {
                bw2Var.b();
            }
        }
    }
}
