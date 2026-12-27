package defpackage;

import android.content.Context;
import org.telegram.ui.ContactsActivity;
public final class zy2 extends ez2 {
    public final ContactsActivity S;

    public zy2(ContactsActivity contactsActivity, Context context, int i, boolean z, fv6 fv6Var, int i2) {
        super(context, i, z, fv6Var, i2);
        this.S = contactsActivity;
    }

    @Override
    public final int R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy2.R():int");
    }

    @Override
    public final void f() {
        boolean z = false;
        X(false);
        ContactsActivity contactsActivity = this.S;
        oo9 oo9Var = contactsActivity.d;
        if (oo9Var != null && oo9Var.getAdapter() == this) {
            int b = b();
            boolean z2 = contactsActivity.J;
            oo9 oo9Var2 = contactsActivity.d;
            if (z2) {
                if (b != 2) {
                    z = true;
                }
                oo9Var2.setFastScrollVisible(z);
                return;
            }
            if (b != 0) {
                z = true;
            }
            oo9Var2.setFastScrollVisible(z);
        }
    }
}
