package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.UsersSelectActivity;
public final class z51 {
    public final Context a;
    public final int b;
    public final wue c;
    public final e d;
    public final Runnable e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public jnb l;
    public int m;
    public boolean n;

    public z51(e eVar, Runnable runnable) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = eVar.getContext();
        this.b = eVar.getCurrentAccount();
        this.d = eVar;
        this.e = runnable;
        this.c = eVar.getResourceProvider();
    }

    public final void a(java.util.ArrayList r18, defpackage.kgf r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z51.a(java.util.ArrayList, kgf, boolean):void");
    }

    public final xzb b() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        xzb xzbVar = new xzb();
        int d = d();
        xzbVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        xzbVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        xzbVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        xzbVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        xzbVar.non_contacts = z4;
        boolean z5 = this.h;
        xzbVar.exclude_selected = z5;
        ArrayList arrayList2 = this.k;
        if (z5) {
            arrayList = arrayList2;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            gg7 w1 = gg7.w1(zhf.w0);
            xzbVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                xzbVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        if (!this.h) {
            gg7 w12 = gg7.w1(zhf.w0);
            xzbVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                Long l2 = (Long) arrayList2.get(i2);
                l2.getClass();
                xzbVar.exclude_users.add(w12.u1(w12.b2(l2)));
            }
        }
        return xzbVar;
    }

    public final jnb c() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        jnb jnbVar = new jnb();
        int d = d();
        jnbVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        jnbVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        jnbVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        jnbVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        jnbVar.non_contacts = z4;
        boolean z5 = this.h;
        jnbVar.exclude_selected = z5;
        ArrayList arrayList2 = this.k;
        if (z5) {
            arrayList = arrayList2;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            gg7 w1 = gg7.w1(zhf.w0);
            jnbVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                jnbVar.users.add((Long) arrayList.get(i));
            }
        }
        if (!this.h) {
            gg7 w12 = gg7.w1(zhf.w0);
            jnbVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                Long l2 = (Long) arrayList2.get(i2);
                l2.getClass();
                w12.u1(w12.b2(l2));
                jnbVar.users.add((Long) arrayList2.get(i2));
            }
        }
        return jnbVar;
    }

    public final int d() {
        if (this.h) {
            return this.g;
        }
        return this.f;
    }

    public final b0c e() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        b0c b0cVar = new b0c();
        int d = d();
        b0cVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        b0cVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        b0cVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        b0cVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        b0cVar.non_contacts = z4;
        boolean z5 = this.h;
        b0cVar.exclude_selected = z5;
        if (z5) {
            arrayList = this.k;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            gg7 w1 = gg7.w1(zhf.w0);
            b0cVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                b0cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        return b0cVar;
    }

    public final pnb f() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        pnb pnbVar = new pnb();
        int d = d();
        pnbVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        pnbVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        pnbVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        pnbVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        pnbVar.non_contacts = z4;
        boolean z5 = this.h;
        pnbVar.exclude_selected = z5;
        if (z5) {
            arrayList = this.k;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            gg7 w1 = gg7.w1(zhf.w0);
            pnbVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                pnbVar.users.add((Long) arrayList.get(i));
            }
        }
        return pnbVar;
    }

    public final boolean g() {
        ArrayList arrayList;
        jnb jnbVar = this.l;
        if (jnbVar != null && jnbVar.exclude_selected == this.h && (jnbVar.flags & (-49)) == d()) {
            boolean z = this.h;
            ArrayList arrayList2 = this.k;
            if (z) {
                arrayList = arrayList2;
            } else {
                arrayList = this.j;
            }
            if (arrayList.size() == this.l.users.size()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (!this.l.users.contains(arrayList.get(i))) {
                        return true;
                    }
                }
                if (this.i && !this.h) {
                    if (arrayList2.size() == this.l.exclude_users.size()) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (!this.l.exclude_users.contains(arrayList2.get(i2))) {
                                return true;
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean h(aff affVar) {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3 = affVar.d;
        e eVar = this.d;
        if (i3 != 101) {
            if (i3 == 103) {
                z = false;
            } else {
                Runnable runnable = this.e;
                if (i3 == 102) {
                    runnable.run();
                    return true;
                } else if (i3 == 104) {
                    runnable.run();
                    return true;
                } else if (affVar.a != 11) {
                    return false;
                } else {
                    boolean z4 = affVar.x;
                    String E1 = gg7.w1(this.b).E1(affVar.y, false);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, this.a);
                    if (!z4) {
                        i = 2131752629;
                    } else {
                        i = 2131752627;
                    }
                    String M0 = rf6.M0(i, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    if (!z4) {
                        i2 = 2131752630;
                    } else {
                        i2 = 2131752628;
                    }
                    bfVar.X = rf6.a0(null, null, i2, E1);
                    alertDialog$Builder.j(rf6.M0(2131745852, null), new li(this, z4, affVar, (byte) 1));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    if (eVar != null) {
                        eVar.showDialog(bfVar);
                        return true;
                    }
                    bfVar.show();
                    return true;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            arrayList = this.j;
        } else {
            arrayList = this.k;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(d(), arrayList, z);
        usersSelectActivity.y = (byte) 2;
        usersSelectActivity.K = false;
        boolean z5 = this.i;
        if (z5 && !this.h && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        usersSelectActivity.J = z2;
        usersSelectActivity.K = false;
        usersSelectActivity.L = z5;
        if (!z && this.n) {
            z3 = true;
        } else {
            z3 = false;
        }
        usersSelectActivity.M = z3;
        usersSelectActivity.n = new y51(this, z, (byte) 0);
        if (eVar != null) {
            eVar.presentFragment(usersSelectActivity);
            return true;
        }
        e T = LaunchActivity.T();
        if (T == 0) {
            return true;
        }
        ?? obj = new Object();
        obj.a = true;
        T.showAsSheet(usersSelectActivity, obj);
        return true;
    }

    public final void i(jnb jnbVar) {
        this.i = true;
        this.l = jnbVar;
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (jnbVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = jnbVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = jnbVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = jnbVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final void j(pnb pnbVar) {
        jnb jnbVar;
        this.i = false;
        if (pnbVar != null) {
            jnbVar = new jnb();
            this.l = jnbVar;
            jnbVar.flags = pnbVar.flags;
            jnbVar.existing_chats = pnbVar.existing_chats;
            jnbVar.new_chats = pnbVar.new_chats;
            jnbVar.contacts = pnbVar.contacts;
            jnbVar.non_contacts = pnbVar.non_contacts;
            jnbVar.exclude_selected = pnbVar.exclude_selected;
            jnbVar.users = pnbVar.users;
        } else {
            jnbVar = null;
            this.l = null;
        }
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (jnbVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = jnbVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = jnbVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = jnbVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final boolean k(pgf pgfVar) {
        if (!this.h && this.j.isEmpty() && this.f == 0) {
            dy0.APP_ERROR.a();
            View K1 = pgfVar.K1(101);
            int i = -this.m;
            this.m = i;
            pm.F3(i, K1, null);
            pgfVar.E0(pgfVar.J1(101));
            return false;
        }
        return true;
    }

    public z51(Activity activity, int i, p92 p92Var, wue wueVar) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = activity;
        this.b = i;
        this.d = null;
        this.e = p92Var;
        this.c = wueVar;
    }
}
