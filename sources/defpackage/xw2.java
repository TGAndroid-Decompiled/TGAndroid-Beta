package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class xw2 implements wf9, yz7, vd {
    public final ContactsActivity a;

    public xw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        lg9 adapter = contactsActivity.d.getAdapter();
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
        if (!z && !contactsActivity.K && (view instanceof elc)) {
            contactsActivity.n0((elc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof k49)) {
            k49 k49Var = (k49) view;
            if (k49Var.getUser() != null && k49Var.getUser().contact) {
                contactsActivity.n0(k49Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        ContactsActivity contactsActivity = this.a;
        wo6 wo6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(wo6Var.m());
        for (int i2 = 0; i2 < wo6Var.m(); i2++) {
            arrayList.add((TLRPC.User) wo6Var.f(wo6Var.j(i2)));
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
            uv7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = oj7.w5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(uv7.N, new Object[0]);
            w31 w31Var = new w31(parentActivity, contactsActivity.getResourceProvider());
            w31Var.setTimer();
            w31Var.b.setText(ki6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            c41 c41Var = new c41(contactsActivity.getResourceProvider(), parentActivity, true, true);
            c41Var.b = new kc2(contactsController, hashMap, (byte) 26);
            c41Var.c = new rx2(contactsController, arrayList, (byte) 2);
            w31Var.setButton(c41Var);
            e41.g(contactsActivity, w31Var, 5000).j();
        }
        contactsActivity.i0();
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        oh0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.e0();
        contactsActivity.d0();
        return rdd.b;
    }
}
