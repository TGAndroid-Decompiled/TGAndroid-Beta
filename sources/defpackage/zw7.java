package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class zw7 extends xe9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public yw7 f;
    public final g3a h;
    public final NotificationsCustomSettingsActivity n;

    public zw7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        g3a g3aVar = new g3a(true);
        this.h = g3aVar;
        g3aVar.a = new cp6(this, (byte) 20);
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int j = ku2.j(1, i, this.d);
        if (j >= 0 && j < arrayList.size()) {
            return arrayList.get(j);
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
            g3a g3aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            g3aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        cr3 cr3Var = Utilities.g;
        yw7 yw7Var = new yw7(this, str, (byte) 0);
        this.f = yw7Var;
        cr3Var.c(yw7Var, 300L);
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
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((ab5) view).setText(jh6.M0(2131754369, "AddToExceptions"));
            return;
        }
        ajc ajcVar = (ajc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            cx7 cx7Var = (cx7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            ajcVar.f(cx7Var, charSequence, z);
            ajcVar.setAddButtonVisible(false);
            return;
        }
        int j = ku2.j(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(j);
        String M0 = jh6.M0(2131747550, "NotificationsOn");
        if (j != arrayList2.size() - 1) {
            z2 = true;
        }
        ajcVar.d(tLObject, null, M0, z2);
        ajcVar.setAddButtonVisible(true);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View ajcVar;
        if (i != 0) {
            ajcVar = new ab5(this.c, null);
            ajcVar.setBackgroundColor(0);
            ajcVar.setTag(-33024);
        } else {
            ajcVar = new ajc(4, 0, null, this.c, false, true);
        }
        return new zf9(ajcVar);
    }
}
