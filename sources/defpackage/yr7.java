package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class yr7 extends t99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public xr7 f;
    public final ky9 h;
    public final NotificationsCustomSettingsActivity n;

    public yr7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        ky9 ky9Var = new ky9(true);
        this.h = ky9Var;
        ky9Var.a = new lh6(this, (byte) 22);
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int k = ht2.k(1, i, this.d);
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
            ky9 ky9Var = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            ky9Var.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        aq3 aq3Var = Utilities.g;
        xr7 xr7Var = new xr7(this, str, (byte) 0);
        this.f = xr7Var;
        aq3Var.d(xr7Var, 300L);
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
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((h75) view).setText(nd6.M0(2131754369, "AddToExceptions"));
            return;
        }
        xdc xdcVar = (xdc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            bs7 bs7Var = (bs7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            xdcVar.f(bs7Var, charSequence, z);
            xdcVar.setAddButtonVisible(false);
            return;
        }
        int k = ht2.k(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(k);
        String M0 = nd6.M0(2131747587, "NotificationsOn");
        if (k != arrayList2.size() - 1) {
            z2 = true;
        }
        xdcVar.d(tLObject, null, M0, z2);
        xdcVar.setAddButtonVisible(true);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View xdcVar;
        if (i != 0) {
            xdcVar = new h75(this.c, null);
            xdcVar.setBackgroundColor(0);
            xdcVar.setTag(-33024);
        } else {
            xdcVar = new xdc(4, 0, null, this.c, false, true);
        }
        return new xa9(xdcVar);
    }
}
