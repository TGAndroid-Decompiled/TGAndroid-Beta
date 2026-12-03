package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class xs8 implements md {
    public final byte a;
    public final PrivacySettingsActivity b;

    public xs8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                ys8 ys8Var = privacySettingsActivity.a;
                if (ys8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    ys8Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.D0();
                return;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        String M0;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 0:
                privacySettingsActivity.getClass();
                try {
                    Dialog dialog = privacySettingsActivity.visibleDialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = of6.M0(2131746510, "PrivacyPaymentsClearAlertTitle");
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.S = M02;
                pdVar2.U = of6.M0(2131746512, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(of6.M0(2131752056, "ClearButton"), new xs8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), null);
                privacySettingsActivity.showDialog(pdVar2);
                privacySettingsActivity.showDialog(pdVar2);
                TextView textView = (TextView) pdVar2.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                    return;
                }
                return;
            case 1:
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr = privacySettingsActivity.a0;
                tL_payments_clearSavedInfo.credentials = zArr[1];
                tL_payments_clearSavedInfo.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new ng2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = of6.M0(2131746508, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = of6.M0(2131746507, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = of6.M0(2131746509, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                b41.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                pd o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    xgc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                ix2 contactsController = privacySettingsActivity.getContactsController();
                vs8 vs8Var = new vs8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new xl(contactsController, vs8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                rl6 rl6Var = new rl6();
                vs8 vs8Var2 = new vs8(privacySettingsActivity, (byte) 2);
                rl6Var.G = (byte) 3;
                rl6Var.a = 12;
                rl6Var.e0 = vs8Var2;
                privacySettingsActivity.presentFragment(rl6Var);
                return;
        }
    }
}
