package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;
public final class ww2 extends f6a {
    public final ContactsActivity L;

    public ww2(ContactsActivity contactsActivity, Context context, kp6 kp6Var, boolean z, boolean z2, boolean z3) {
        this.L = contactsActivity;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.I = new ArrayList();
        this.c = context;
        this.h = kp6Var;
        this.r = z;
        this.s = z2;
        this.y = 0L;
        this.w = z3;
        this.x = true;
        m6a m6aVar = new m6a(true);
        this.f = m6aVar;
        m6aVar.a = new d6a(this);
    }

    @Override
    public final void F() {
        if (!this.E && !this.f.e() && b() == 0) {
            this.L.c.e(false, true);
        }
    }
}
