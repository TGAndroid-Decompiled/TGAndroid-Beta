package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class yy2 extends hda {
    public final ContactsActivity O;

    public yy2(ContactsActivity contactsActivity, Context context, fv6 fv6Var, boolean z, boolean z2, boolean z3) {
        this.O = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.L = new ArrayList();
        this.c = context;
        this.h = fv6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        oda odaVar = new oda(true);
        this.f = odaVar;
        odaVar.a = new fda(this);
    }

    @Override
    public final void F() {
        if (!this.H && !this.f.e() && b() == 0) {
            this.O.c.e(false, true);
        }
    }
}
