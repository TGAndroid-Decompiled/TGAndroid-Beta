package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class zt8 implements rf9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public zt8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        xd9 xd9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                eu8 eu8Var = (eu8) obj;
                if (view instanceof st8) {
                    st8 st8Var = (st8) view;
                    PremiumPreviewFragment.w0(i2, st8Var.f.a);
                    eu8Var.t(new rt8(eVar, (int) st8Var.f.a, false));
                    return;
                }
                return;
            default:
                l5a l5aVar = (l5a) obj;
                ArrayList arrayList = l5aVar.r;
                wc9 wc9Var = l5aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!dlc.h(i2).p()) {
                        new rt8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((i5a) arrayList.get(i)).a.h;
                    if (l5aVar.h == j) {
                        xd9Var = null;
                    } else {
                        xd9Var = ((i5a) arrayList.get(i)).a;
                    }
                    if (l5aVar.f(xd9Var)) {
                        for (int i3 = 0; i3 < wc9Var.getChildCount(); i3++) {
                            if (wc9Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    wc9Var.B0(-bm.M(f), 0, null);
                                } else if (i3 >= wc9Var.getChildCount() - 2) {
                                    if (i3 == wc9Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    wc9Var.B0(bm.M(f), 0, null);
                                }
                            }
                        }
                        wc9Var.O(new j62((byte) 3));
                        if (l5aVar.h == j) {
                            l5aVar.h = 0L;
                            return;
                        }
                        l5aVar.h = j;
                        ((k5a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
