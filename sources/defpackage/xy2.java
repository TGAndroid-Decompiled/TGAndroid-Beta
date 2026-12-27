package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class xy2 implements eo9, s78, ve {
    public final ContactsActivity a;

    public xy2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        int i = J0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.o0 = i;
        wi0.i(contactsActivity.d, J0.b, i, a.getCurrentActionBarHeight(), contactsActivity.l0);
        contactsActivity.l0();
        contactsActivity.k0();
        return w9f.b;
    }

    @Override
    public final boolean e(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        to9 adapter = contactsActivity.d.getAdapter();
        zy2 zy2Var = contactsActivity.b;
        if (adapter == zy2Var) {
            int S = zy2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            q51 q51Var = q51.x;
            if (q51Var != null) {
                q51Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.M;
        if (!z && !contactsActivity.N && (view instanceof jfe)) {
            contactsActivity.u0((jfe) view);
            return true;
        } else if (!z && !contactsActivity.N && (view instanceof pc9)) {
            pc9 pc9Var = (pc9) view;
            if (pc9Var.getUser() != null && pc9Var.getUser().contact) {
                contactsActivity.u0(pc9Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        ContactsActivity contactsActivity = this.a;
        fv6 fv6Var = contactsActivity.d0;
        ArrayList arrayList = new ArrayList(fv6Var.m());
        for (int i2 = 0; i2 < fv6Var.m(); i2++) {
            arrayList.add((TLRPC.User) fv6Var.f(fv6Var.j(i2)));
        }
        b03 contactsController = contactsActivity.getContactsController();
        Activity parentActivity = contactsActivity.getParentActivity();
        contactsController.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.User user = (TLRPC.User) arrayList.get(i3);
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) contactsController.j0.get(Long.valueOf(user.id));
                user.contact = false;
                contactsController.i0.remove(tL_contact);
                contactsController.j0.remove(Long.valueOf(user.id));
                hashMap.put(user, tL_contact);
            }
            contactsController.d(false);
            e38 notificationCenter = contactsController.getNotificationCenter();
            int i4 = kq7.A5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(e38.N, new Object[0]);
            i51 i51Var = new i51(parentActivity, contactsActivity.getResourceProvider());
            i51Var.setTimer();
            i51Var.b.setText(qo6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            o51 o51Var = new o51(contactsActivity.getResourceProvider(), parentActivity, true, true);
            o51Var.b = new ce2(contactsController, hashMap, (byte) 28);
            o51Var.c = new qz2(contactsController, arrayList, (byte) 2);
            i51Var.setButton(o51Var);
            q51.g(contactsActivity, i51Var, 5000).j();
        }
        contactsActivity.p0();
    }
}
