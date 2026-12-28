package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class xt7 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        String M0;
        String str;
        int i;
        kq6 kq6Var = (kq6) view;
        long j = d3fVar.y;
        kq6Var.setDelegate(new j12((w7f) d3fVar.H, j, (byte) 10));
        tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(j));
        if (O0 != null && (i = O0.participants_count) > 0) {
            M0 = ki6.H(',', "Subscribers", i);
        } else {
            M0 = ki6.M0(2131752247, null);
        }
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        kq6Var.c(O0, str, M0, z);
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.y == d3fVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        int i2;
        kq6 kq6Var = new kq6(6, 2, wieVar, context, true);
        for (int i3 = 0; i3 < kq6Var.getChildCount(); i3++) {
            View childAt = kq6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && ki6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = nm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (ki6.a0) {
                    i2 = nm.M(2.7f);
                } else {
                    i2 = -nm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(aje.d0(aje.u0(aje.c6, wieVar), 1, -1));
            }
        }
        return kq6Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.y == d3fVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}
