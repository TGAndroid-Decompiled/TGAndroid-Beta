package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ws8 implements me9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public ws8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void d(int i, View view) {
        sc9 sc9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                bt8 bt8Var = (bt8) obj;
                if (view instanceof ps8) {
                    ps8 ps8Var = (ps8) view;
                    PremiumPreviewFragment.w0(i2, ps8Var.f.a);
                    bt8Var.u(new os8(eVar, (int) ps8Var.f.a, false));
                    return;
                }
                return;
            default:
                d4a d4aVar = (d4a) obj;
                ArrayList arrayList = d4aVar.r;
                k3a k3aVar = d4aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!djc.h(i2).p()) {
                        new os8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((a4a) arrayList.get(i)).a.h;
                    if (d4aVar.h == j) {
                        sc9Var = null;
                    } else {
                        sc9Var = ((a4a) arrayList.get(i)).a;
                    }
                    if (d4aVar.f(sc9Var)) {
                        for (int i3 = 0; i3 < k3aVar.getChildCount(); i3++) {
                            if (k3aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    k3aVar.A0(-am.M(f), 0, null);
                                } else if (i3 >= k3aVar.getChildCount() - 2) {
                                    if (i3 == k3aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    k3aVar.A0(am.M(f), 0, null);
                                }
                            }
                        }
                        k3aVar.N(new j62((byte) 3));
                        if (d4aVar.h == j) {
                            d4aVar.h = 0L;
                            return;
                        }
                        d4aVar.h = j;
                        ((c4a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
