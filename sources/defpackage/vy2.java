package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_addContact;
import org.telegram.ui.ActionBar.e;
public final class vy2 extends d6 {
    public final zy2 a;

    public vy2(zy2 zy2Var) {
        this.a = zy2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        zy2 zy2Var = this.a;
        if (i == -1) {
            zy2Var.finishFragment();
        } else if (i == 1 && zy2Var.b.getText().length() != 0) {
            TLRPC.User b2 = zy2Var.getMessagesController().b2(Long.valueOf(zy2Var.L));
            TLRPC.UserFull c2 = zy2Var.getMessagesController().c2(zy2Var.L);
            b2.first_name = zy2Var.b.getText().toString();
            b2.last_name = zy2Var.c.getText().toString();
            b2.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = zy2Var.d.getTextWithEntities();
            zy2Var.getMessagesController().o4(b2, false, false);
            h03 contactsController = zy2Var.getContactsController();
            if (zy2Var.O && zy2Var.b0) {
                z = true;
            } else {
                z = false;
            }
            contactsController.getClass();
            TLMethod_contacts_addContact tLMethod_contacts_addContact = new TLMethod_contacts_addContact();
            tLMethod_contacts_addContact.id = contactsController.getMessagesController().u1(b2);
            tLMethod_contacts_addContact.first_name = b2.first_name;
            tLMethod_contacts_addContact.last_name = b2.last_name;
            String str = b2.phone;
            tLMethod_contacts_addContact.phone = str;
            tLMethod_contacts_addContact.add_phone_privacy_exception = z;
            if (str == null) {
                tLMethod_contacts_addContact.phone = "";
            } else if (str.length() > 0 && !tLMethod_contacts_addContact.phone.startsWith("+")) {
                tLMethod_contacts_addContact.phone = "+" + tLMethod_contacts_addContact.phone;
            }
            if (textWithEntities != null) {
                tLMethod_contacts_addContact.note = textWithEntities;
            }
            contactsController.getConnectionsManager().sendRequest(tLMethod_contacts_addContact, new ln(contactsController, b2, (byte) 27), 6);
            i2 = ((e) zy2Var).currentAccount;
            cq7.w1(i2).c4.edit().putInt("dialog_bar_vis3" + zy2Var.L, 3).commit();
            zy2Var.getNotificationCenter().k(2, 1);
            zy2Var.getNotificationCenter().k(v28.S0, Long.valueOf(zy2Var.L));
            if (c2 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    c2.flags2 |= 4194304;
                    c2.note = textWithEntities;
                } else {
                    c2.flags2 &= -4194305;
                    c2.note = null;
                }
                i3 = ((e) zy2Var).currentAccount;
                qs7.a0(i3).p2(c2, true);
                zy2Var.getNotificationCenter().k(v28.G0, Long.valueOf(c2.id), c2);
            }
            zy2Var.finishFragment();
            yy2 yy2Var = zy2Var.S;
            if (yy2Var != null) {
                yy2Var.b();
            }
        }
    }
}
