package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class wk6 implements qm9, svc {
    public final mk8 a;

    public wk6(mk8 mk8Var) {
        this.a = mk8Var;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        mk8 mk8Var = this.a;
        ev evVar = mk8Var.c;
        ArrayList arrayList = mk8Var.r;
        nl6 nl6Var = ((ll6) view).f;
        int i5 = mk8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= nl6Var.f.size()) {
                break;
            }
            ml6 ml6Var = (ml6) nl6Var.f.get(i7);
            long j2 = ml6Var.g;
            if (j2 > 0 && currentTime - ml6Var.d <= ir5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(ml6Var.a));
            }
            i7++;
        }
        wl6 wl6Var = mk8Var.T;
        if (wl6Var != null) {
            j = wl6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                ml6 ml6Var2 = (ml6) arrayList.get(i8);
                if (ml6Var2.b || !ml6Var2.e || ml6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(ml6Var2.a)) || (mk8Var.x == nl6Var.b && (i4 = mk8Var.y) != 0 && ml6Var2.a >= i4)) {
                        i9++;
                    }
                }
                i8++;
            } else {
                i3 = -1;
                break;
            }
        }
        if (i3 < 0) {
            int i10 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                ml6 ml6Var3 = (ml6) arrayList.get(i6);
                if (ml6Var3.b || !ml6Var3.e || ml6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(ml6Var3.a))) {
                        i2 = ml6Var3.a;
                        break;
                    }
                    i10++;
                }
                i6++;
            }
            i9 = i10;
        } else {
            i2 = i3;
        }
        if (i2 < 0) {
            return;
        }
        mk8Var.x = nl6Var.b;
        mk8Var.y = i2;
        mk8Var.H = true;
        ln9 itemAnimator = evVar.getItemAnimator();
        evVar.setItemAnimator(null);
        mk8Var.d.h1(i9, evVar.getHeight() / 2, true);
        mk8Var.e.g(i9);
        evVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
