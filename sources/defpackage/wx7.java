package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class wx7 extends zf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public vx7 f;
    public final m4a h;
    public final NotificationsCustomSettingsActivity n;

    public wx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        m4a m4aVar = new m4a(true);
        this.h = m4aVar;
        m4aVar.a = new rs6(this, (byte) 19);
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final Object E(int i) {
        ArrayList arrayList = this.h.e;
        if (i >= 0 && i < this.d.size()) {
            return this.d.get(i);
        }
        int i2 = zu2.i(1, i, this.d);
        if (i2 >= 0 && i2 < arrayList.size()) {
            return arrayList.get(i2);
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
            m4a m4aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            m4aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        qr3 qr3Var = Utilities.g;
        vx7 vx7Var = new vx7(this, str, (byte) 0);
        this.f = vx7Var;
        qr3Var.c(vx7Var, 300L);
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
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((sb5) view).setText(fi6.M0(2131754369, "AddToExceptions"));
            return;
        }
        tkc tkcVar = (tkc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            zx7 zx7Var = (zx7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            tkcVar.f(zx7Var, charSequence, z);
            tkcVar.setAddButtonVisible(false);
            return;
        }
        int i3 = zu2.i(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(i3);
        String M0 = fi6.M0(2131747534, "NotificationsOn");
        if (i3 != arrayList2.size() - 1) {
            z2 = true;
        }
        tkcVar.d(tLObject, null, M0, z2);
        tkcVar.setAddButtonVisible(true);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View tkcVar;
        if (i != 0) {
            tkcVar = new sb5(this.c, null);
            tkcVar.setBackgroundColor(0);
            tkcVar.setTag(-33024);
        } else {
            tkcVar = new tkc(4, 0, null, this.c, false, true);
        }
        return new bh9(tkcVar);
    }
}
