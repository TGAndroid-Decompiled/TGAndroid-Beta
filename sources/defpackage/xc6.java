package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class xc6 implements ac9, jic {
    public final aa8 a;

    public xc6(aa8 aa8Var) {
        this.a = aa8Var;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        aa8 aa8Var = this.a;
        ru ruVar = aa8Var.c;
        ArrayList arrayList = aa8Var.r;
        nd6 nd6Var = ((ld6) view).f;
        int i5 = aa8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= nd6Var.f.size()) {
                break;
            }
            md6 md6Var = (md6) nd6Var.f.get(i7);
            long j2 = md6Var.g;
            if (j2 > 0 && currentTime - md6Var.d <= xj5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(md6Var.a));
            }
            i7++;
        }
        wd6 wd6Var = aa8Var.Q;
        if (wd6Var != null) {
            j = wd6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                md6 md6Var2 = (md6) arrayList.get(i8);
                if (md6Var2.b || !md6Var2.e || md6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(md6Var2.a)) || (aa8Var.x == nd6Var.b && (i4 = aa8Var.y) != 0 && md6Var2.a >= i4)) {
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
                md6 md6Var3 = (md6) arrayList.get(i6);
                if (md6Var3.b || !md6Var3.e || md6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(md6Var3.a))) {
                        i2 = md6Var3.a;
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
        aa8Var.x = nd6Var.b;
        aa8Var.y = i2;
        aa8Var.E = true;
        wc9 itemAnimator = ruVar.getItemAnimator();
        ruVar.setItemAnimator(null);
        aa8Var.d.h1(i9, ruVar.getHeight() / 2, true);
        aa8Var.e.g(i9);
        ruVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
