package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class zl6 implements do9, khe {
    public final tl8 a;

    public zl6(tl8 tl8Var) {
        this.a = tl8Var;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        tl8 tl8Var = this.a;
        cw cwVar = tl8Var.c;
        ArrayList arrayList = tl8Var.r;
        pm6 pm6Var = ((nm6) view).f;
        int i5 = tl8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= pm6Var.f.size()) {
                break;
            }
            om6 om6Var = (om6) pm6Var.f.get(i7);
            long j2 = om6Var.g;
            if (j2 > 0 && currentTime - om6Var.d <= gs5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(om6Var.a));
            }
            i7++;
        }
        ym6 ym6Var = tl8Var.T;
        if (ym6Var != null) {
            j = ym6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                om6 om6Var2 = (om6) arrayList.get(i8);
                if (om6Var2.b || !om6Var2.e || om6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(om6Var2.a)) || (tl8Var.x == pm6Var.b && (i4 = tl8Var.y) != 0 && om6Var2.a >= i4)) {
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
                om6 om6Var3 = (om6) arrayList.get(i6);
                if (om6Var3.b || !om6Var3.e || om6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(om6Var3.a))) {
                        i2 = om6Var3.a;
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
        tl8Var.x = pm6Var.b;
        tl8Var.y = i2;
        tl8Var.H = true;
        yo9 itemAnimator = cwVar.getItemAnimator();
        cwVar.setItemAnimator(null);
        tl8Var.d.h1(i9, cwVar.getHeight() / 2, true);
        tl8Var.e.g(i9);
        cwVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
