package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class yf6 implements rg9, obf {
    public final if8 a;

    public yf6(if8 if8Var) {
        this.a = if8Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        if8 if8Var = this.a;
        ov ovVar = if8Var.c;
        ArrayList arrayList = if8Var.r;
        ng6 ng6Var = ((lg6) view).f;
        int i5 = if8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= ng6Var.f.size()) {
                break;
            }
            mg6 mg6Var = (mg6) ng6Var.f.get(i7);
            long j2 = mg6Var.g;
            if (j2 > 0 && currentTime - mg6Var.d <= tm5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(mg6Var.a));
            }
            i7++;
        }
        wg6 wg6Var = if8Var.T;
        if (wg6Var != null) {
            j = wg6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                mg6 mg6Var2 = (mg6) arrayList.get(i8);
                if (mg6Var2.b || !mg6Var2.e || mg6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(mg6Var2.a)) || (if8Var.x == ng6Var.b && (i4 = if8Var.y) != 0 && mg6Var2.a >= i4)) {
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
                mg6 mg6Var3 = (mg6) arrayList.get(i6);
                if (mg6Var3.b || !mg6Var3.e || mg6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(mg6Var3.a))) {
                        i2 = mg6Var3.a;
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
        if8Var.x = ng6Var.b;
        if8Var.y = i2;
        if8Var.H = true;
        lh9 itemAnimator = ovVar.getItemAnimator();
        ovVar.setItemAnimator(null);
        if8Var.d.h1(i9, ovVar.getHeight() / 2, true);
        if8Var.e.g(i9);
        ovVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
