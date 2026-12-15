package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class zx7 extends cg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public yx7 f;
    public final p4a h;
    public final NotificationsCustomSettingsActivity n;

    public zx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.n = notificationsCustomSettingsActivity;
        this.c = context;
        p4a p4aVar = new p4a(true);
        this.h = p4aVar;
        p4aVar.a = new ts6(this, (byte) 19);
    }

    @Override
    public final boolean D(eh9 eh9Var) {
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
            p4a p4aVar = this.h;
            int i = this.n.s;
            if (i != 1 && i != 3) {
                z = true;
            } else {
                z = false;
            }
            p4aVar.g(null, true, z, true, false, 0L, false, 0, 0);
            f();
            return;
        }
        sr3 sr3Var = Utilities.g;
        yx7 yx7Var = new yx7(this, str, (byte) 0);
        this.f = yx7Var;
        sr3Var.c(yx7Var, 300L);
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
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            ((ub5) view).setText(hi6.M0(2131754369, "AddToExceptions"));
            return;
        }
        alc alcVar = (alc) view;
        int size = this.d.size();
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (i < size) {
            cy7 cy7Var = (cy7) arrayList.get(i);
            CharSequence charSequence = (CharSequence) this.e.get(i);
            if (i == this.d.size() - 1) {
                z = false;
            }
            alcVar.f(cy7Var, charSequence, z);
            alcVar.setAddButtonVisible(false);
            return;
        }
        int i3 = zu2.i(1, i, arrayList);
        ArrayList arrayList2 = this.h.e;
        TLObject tLObject = (TLObject) arrayList2.get(i3);
        String M0 = hi6.M0(2131747534, "NotificationsOn");
        if (i3 != arrayList2.size() - 1) {
            z2 = true;
        }
        alcVar.d(tLObject, null, M0, z2);
        alcVar.setAddButtonVisible(true);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View alcVar;
        if (i != 0) {
            alcVar = new ub5(this.c, null);
            alcVar.setBackgroundColor(0);
            alcVar.setTag(-33024);
        } else {
            alcVar = new alc(4, 0, null, this.c, false, true);
        }
        return new eh9(alcVar);
    }
}
