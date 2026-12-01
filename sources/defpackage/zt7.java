package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class zt7 extends sb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public yt7 f;
    public final l0a h;
    public final NotificationsCustomSettingsActivity n;

    public zt7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        l0a l0aVar = new l0a(true);
        this.h = l0aVar;
        l0aVar.a = new hp6(this, (byte) 20);
    }

    @Override
    public final boolean D(yc9 yc9Var) {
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
            l0a l0aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            l0aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        aq3 aq3Var = Utilities.g;
        yt7 yt7Var = new yt7(this, str, (byte) 0);
        this.f = yt7Var;
        aq3Var.d(yt7Var, 300L);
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
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((n85) view).setText(ve6.M0(2131754369, "AddToExceptions"));
            return;
        }
        yfc yfcVar = (yfc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            cu7 cu7Var = (cu7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            yfcVar.f(cu7Var, charSequence, z);
            yfcVar.setAddButtonVisible(false);
            return;
        }
        int k = et2.k(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(k);
        String M0 = ve6.M0(2131747611, "NotificationsOn");
        if (k != arrayList2.size() - 1) {
            z2 = true;
        }
        yfcVar.d(tLObject, null, M0, z2);
        yfcVar.setAddButtonVisible(true);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View yfcVar;
        if (i != 0) {
            yfcVar = new n85(this.c, null);
            yfcVar.setBackgroundColor(0);
            yfcVar.setTag(-33024);
        } else {
            yfcVar = new yfc(4, 0, null, this.c, false, true);
        }
        return new yc9(yfcVar);
    }
}
