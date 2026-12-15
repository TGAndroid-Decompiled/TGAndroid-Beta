package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class xw2 implements tf9, vz7, vd {
    public final ContactsActivity a;

    public xw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        ig9 adapter = contactsActivity.d.getAdapter();
        ax2 ax2Var = contactsActivity.b;
        if (adapter == ax2Var) {
            int S = ax2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            e41 e41Var = e41.x;
            if (e41Var != null) {
                e41Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof alc)) {
            contactsActivity.n0((alc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof g49)) {
            g49 g49Var = (g49) view;
            if (g49Var.getUser() != null && g49Var.getUser().contact) {
                contactsActivity.n0(g49Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        ContactsActivity contactsActivity = this.a;
        to6 to6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(to6Var.m());
        for (int i2 = 0; i2 < to6Var.m(); i2++) {
            arrayList.add((TLRPC.User) to6Var.f(to6Var.j(i2)));
        }
        by2 contactsController = contactsActivity.getContactsController();
        Activity parentActivity = contactsActivity.getParentActivity();
        contactsController.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.User user = (TLRPC.User) arrayList.get(i3);
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) contactsController.g0.get(Long.valueOf(user.id));
                user.contact = false;
                contactsController.f0.remove(tL_contact);
                contactsController.g0.remove(Long.valueOf(user.id));
                hashMap.put(user, tL_contact);
            }
            contactsController.d(false);
            rv7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = lj7.w5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(rv7.N, new Object[0]);
            w31 w31Var = new w31(parentActivity, contactsActivity.getResourceProvider());
            w31Var.setTimer();
            w31Var.b.setText(hi6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            c41 c41Var = new c41(contactsActivity.getResourceProvider(), parentActivity, true, true);
            c41Var.b = new kc2(contactsController, hashMap, (byte) 26);
            c41Var.c = new rx2(contactsController, arrayList, (byte) 2);
            w31Var.setButton(c41Var);
            e41.g(contactsActivity, w31Var, 5000).j();
        }
        contactsActivity.i0();
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        oh0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.e0();
        contactsActivity.d0();
        return ndd.b;
    }
}
