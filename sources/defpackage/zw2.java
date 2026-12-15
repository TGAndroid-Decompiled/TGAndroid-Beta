package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class zw2 extends f4a {
    public final ContactsActivity L;

    public zw2(ContactsActivity contactsActivity, Context context, ro6 ro6Var, boolean z, boolean z2, boolean z3) {
        this.L = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.I = new ArrayList();
        this.c = context;
        this.h = ro6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        m4a m4aVar = new m4a(true);
        this.f = m4aVar;
        m4aVar.a = new d4a(this);
    }

    @Override
    public final void F() {
        if (!this.E && !this.f.e() && b() == 0) {
            this.L.c.e(false, true);
        }
    }
}
