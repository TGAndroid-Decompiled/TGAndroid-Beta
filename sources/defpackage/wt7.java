package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class wt7 extends pb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public vt7 f;
    public final i0a h;
    public final NotificationsCustomSettingsActivity n;

    public wt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        i0a i0aVar = new i0a(true);
        this.h = i0aVar;
        i0aVar.a = new gp6(this, (byte) 20);
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = et2.k(1, i, this.d);
        if (k >= 0 && k < arrayList.size()) {
            return arrayList.get(k);
        }
        return null;
    }

    public final void F(String str) {
        boolean z;
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            this.h.f(null, null);
            i0a i0aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            i0aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        zp3 zp3Var = Utilities.g;
        vt7 vt7Var = new vt7(this, str, (byte) 0);
        this.f = vt7Var;
        zp3Var.d(vt7Var, 300L);
    }

    @Override
    public final int b() {
        int size = this.d.size();
        ArrayList arrayList = this.h.e;
        if (!arrayList.isEmpty()) {
            return arrayList.size() + 1 + size;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        if (i == this.d.size()) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((m85) view).setText(ue6.M0(2131754369, "AddToExceptions"));
            return;
        }
        vfc vfcVar = (vfc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            zt7 zt7Var = (zt7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            vfcVar.f(zt7Var, charSequence, z);
            vfcVar.setAddButtonVisible(false);
            return;
        }
        int k = et2.k(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(k);
        String M0 = ue6.M0(2131747611, "NotificationsOn");
        if (k != arrayList2.size() - 1) {
            z2 = true;
        }
        vfcVar.d(tLObject, null, M0, z2);
        vfcVar.setAddButtonVisible(true);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View vfcVar;
        if (i != 0) {
            vfcVar = new m85(this.c, null);
            vfcVar.setBackgroundColor(0);
            vfcVar.setTag(-33024);
        } else {
            vfcVar = new vfc(4, 0, null, this.c, false, true);
        }
        return new vc9(vfcVar);
    }
}
