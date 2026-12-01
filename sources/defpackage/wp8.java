package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class wp8 implements ib9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public wp8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        o99 o99Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                bq8 bq8Var = (bq8) obj;
                if (view instanceof pp8) {
                    pp8 pp8Var = (pp8) view;
                    PremiumPreviewFragment.v0(i2, pp8Var.f.a);
                    bq8Var.t(new op8(eVar, (int) pp8Var.f.a, false));
                    return;
                }
                return;
            default:
                k1a k1aVar = (k1a) obj;
                ArrayList arrayList = k1aVar.r;
                c1a c1aVar = k1aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!dgc.h(i2).p()) {
                        new op8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((h1a) arrayList.get(i)).a.h;
                    if (k1aVar.h == j) {
                        o99Var = null;
                    } else {
                        o99Var = ((h1a) arrayList.get(i)).a;
                    }
                    if (k1aVar.f(o99Var)) {
                        for (int i3 = 0; i3 < c1aVar.getChildCount(); i3++) {
                            if (c1aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    c1aVar.A0(-gl.M(f), 0, null);
                                } else if (i3 >= c1aVar.getChildCount() - 2) {
                                    if (i3 == c1aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    c1aVar.A0(gl.M(f), 0, null);
                                }
                            }
                        }
                        c1aVar.N(new q52((byte) 3));
                        if (k1aVar.h == j) {
                            k1aVar.h = 0L;
                            return;
                        }
                        k1aVar.h = j;
                        ((j1a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
