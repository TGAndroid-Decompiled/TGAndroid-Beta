package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class vx8 implements re {
    public final byte a;
    public final PrivacySettingsActivity b;

    public vx8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                n82 n82Var = privacySettingsActivity.a;
                if (n82Var != null && (i = privacySettingsActivity.s) >= 0) {
                    n82Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.L0();
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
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
                    ug4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = fj6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M02;
                zeVar2.X = fj6.M0(2131746329, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(fj6.M0(2131752022, "ClearButton"), new vx8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(zeVar2);
                privacySettingsActivity.showDialog(zeVar2);
                TextView textView = (TextView) zeVar2.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                    return;
                }
                return;
            case 1:
                privacySettingsActivity.getClass();
                ?? tLMethod = new TLMethod();
                boolean[] zArr = privacySettingsActivity.d0;
                tLMethod.credentials = zArr[1];
                tLMethod.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = fj6.M0(2131746325, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = fj6.M0(2131746324, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = fj6.M0(2131746326, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                v41.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                ze o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    t9f userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                jx2 contactsController = privacySettingsActivity.getContactsController();
                ux8 ux8Var = new ux8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                xvd xvdVar = new xvd();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    xvdVar.id.add(contactsController.getMessagesController().s1(((zzb) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(xvdVar, new wm(contactsController, ux8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                kp6 kp6Var = new kp6();
                ux8 ux8Var2 = new ux8(privacySettingsActivity, (byte) 2);
                kp6Var.J = (byte) 3;
                kp6Var.a = 12;
                kp6Var.j0 = ux8Var2;
                privacySettingsActivity.presentFragment(kp6Var);
                return;
        }
    }
}
