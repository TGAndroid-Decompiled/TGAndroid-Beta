package defpackage;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class vw2 implements Runnable {
    public final byte a;
    public final ContactsActivity b;

    public vw2(ContactsActivity contactsActivity, byte b) {
        this.a = b;
        this.b = contactsActivity;
    }

    @Override
    public final void run() {
        float f;
        int i;
        byte b = this.a;
        ContactsActivity contactsActivity = this.b;
        switch (b) {
            case 0:
                contactsActivity.f0 = null;
                return;
            default:
                rb4 rb4Var = contactsActivity.a;
                if (contactsActivity.r) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                rb4Var.c(f);
                ax2 ax2Var = contactsActivity.b;
                float f2 = rb4Var.f;
                ArrayList arrayList = ax2Var.O;
                ax2Var.M = f2;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((l96) arrayList.get(i2)).setLetterProgress(f2);
                }
                ax2 ax2Var2 = contactsActivity.b;
                if (contactsActivity.r) {
                    i = 1;
                } else {
                    i = 2;
                }
                ax2Var2.Y(i, false);
                contactsActivity.d.A0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(f73.h).withEndAction(new vw2(contactsActivity, (byte) 0));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    rb4Var.e = (byte) 80;
                    rb4Var.a(1.0f);
                    return;
                }
                return;
        }
    }
}
