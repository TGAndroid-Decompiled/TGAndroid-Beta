package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class wt8 implements of9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public wt8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        ud9 ud9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                bu8 bu8Var = (bu8) obj;
                if (view instanceof pt8) {
                    pt8 pt8Var = (pt8) view;
                    PremiumPreviewFragment.w0(i2, pt8Var.f.a);
                    bu8Var.t(new ot8(eVar, (int) pt8Var.f.a, false));
                    return;
                }
                return;
            default:
                i5a i5aVar = (i5a) obj;
                ArrayList arrayList = i5aVar.r;
                tc9 tc9Var = i5aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!wkc.h(i2).p()) {
                        new ot8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((f5a) arrayList.get(i)).a.h;
                    if (i5aVar.h == j) {
                        ud9Var = null;
                    } else {
                        ud9Var = ((f5a) arrayList.get(i)).a;
                    }
                    if (i5aVar.f(ud9Var)) {
                        for (int i3 = 0; i3 < tc9Var.getChildCount(); i3++) {
                            if (tc9Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    tc9Var.B0(-bm.M(f), 0, null);
                                } else if (i3 >= tc9Var.getChildCount() - 2) {
                                    if (i3 == tc9Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    tc9Var.B0(bm.M(f), 0, null);
                                }
                            }
                        }
                        tc9Var.O(new j62((byte) 3));
                        if (i5aVar.h == j) {
                            i5aVar.h = 0L;
                            return;
                        }
                        i5aVar.h = j;
                        ((h5a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
