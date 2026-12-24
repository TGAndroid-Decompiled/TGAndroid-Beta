package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_addContact;
import org.telegram.ui.ActionBar.e;
public final class xy2 extends d6 {
    public final bz2 a;

    public xy2(bz2 bz2Var) {
        this.a = bz2Var;
    }

    @Override
    public final void b(int i) {
        boolean z;
        int i2;
        int i3;
        bz2 bz2Var = this.a;
        if (i == -1) {
            bz2Var.finishFragment();
        } else if (i == 1 && bz2Var.b.getText().length() != 0) {
            TLRPC.User a2 = bz2Var.getMessagesController().a2(Long.valueOf(bz2Var.L));
            TLRPC.UserFull b2 = bz2Var.getMessagesController().b2(bz2Var.L);
            a2.first_name = bz2Var.b.getText().toString();
            a2.last_name = bz2Var.c.getText().toString();
            a2.contact = true;
            TLRPC.TL_textWithEntities textWithEntities = bz2Var.d.getTextWithEntities();
            bz2Var.getMessagesController().n4(a2, false, false);
            j03 contactsController = bz2Var.getContactsController();
            if (bz2Var.O && bz2Var.b0) {
                z = true;
            } else {
                z = false;
            }
            contactsController.getClass();
            TLMethod_contacts_addContact tLMethod_contacts_addContact = new TLMethod_contacts_addContact();
            tLMethod_contacts_addContact.id = contactsController.getMessagesController().t1(a2);
            tLMethod_contacts_addContact.first_name = a2.first_name;
            tLMethod_contacts_addContact.last_name = a2.last_name;
            String str = a2.phone;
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
            contactsController.getConnectionsManager().sendRequest(tLMethod_contacts_addContact, new ln(contactsController, a2, (byte) 27), 6);
            i2 = ((e) bz2Var).currentAccount;
            pq7.v1(i2).c4.edit().putInt("dialog_bar_vis3" + bz2Var.L, 3).commit();
            bz2Var.getNotificationCenter().k(2, 1);
            bz2Var.getNotificationCenter().k(j38.S0, Long.valueOf(bz2Var.L));
            if (b2 != null) {
                if (textWithEntities != null && textWithEntities.text.length() > 0) {
                    b2.flags2 |= 4194304;
                    b2.note = textWithEntities;
                } else {
                    b2.flags2 &= -4194305;
                    b2.note = null;
                }
                i3 = ((e) bz2Var).currentAccount;
                et7.a0(i3).p2(b2, true);
                bz2Var.getNotificationCenter().k(j38.G0, Long.valueOf(b2.id), b2);
            }
            bz2Var.finishFragment();
            az2 az2Var = bz2Var.S;
            if (az2Var != null) {
                az2Var.b();
            }
        }
    }
}
