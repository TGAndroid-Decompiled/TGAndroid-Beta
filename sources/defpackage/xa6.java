package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class xa6 implements j99, lfc {
    public final k78 a;

    public xa6(k78 k78Var) {
        this.a = k78Var;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        k78 k78Var = this.a;
        fv fvVar = k78Var.c;
        ArrayList arrayList = k78Var.r;
        nb6 nb6Var = ((lb6) view).f;
        int i5 = k78Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= nb6Var.f.size()) {
                break;
            }
            mb6 mb6Var = (mb6) nb6Var.f.get(i7);
            long j2 = mb6Var.g;
            if (j2 > 0 && currentTime - mb6Var.d <= xh5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(mb6Var.a));
            }
            i7++;
        }
        wb6 wb6Var = k78Var.Q;
        if (wb6Var != null) {
            j = wb6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                mb6 mb6Var2 = (mb6) arrayList.get(i8);
                if (mb6Var2.b || !mb6Var2.e || mb6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(mb6Var2.a)) || (k78Var.x == nb6Var.b && (i4 = k78Var.y) != 0 && mb6Var2.a >= i4)) {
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
                mb6 mb6Var3 = (mb6) arrayList.get(i6);
                if (mb6Var3.b || !mb6Var3.e || mb6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(mb6Var3.a))) {
                        i2 = mb6Var3.a;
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
        k78Var.x = nb6Var.b;
        k78Var.y = i2;
        k78Var.E = true;
        fa9 itemAnimator = fvVar.getItemAnimator();
        fvVar.setItemAnimator(null);
        k78Var.d.h1(i9, fvVar.getHeight() / 2, true);
        k78Var.e.g(i9);
        fvVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
