package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class xu7 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        String M0;
        String str;
        int i;
        xq6 xq6Var = (xq6) view;
        long j = ykcVar.y;
        xq6Var.setDelegate(new f12((vpc) ykcVar.H, j, (byte) 11));
        TLRPC.Chat M02 = pk7.u1(znc.t0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = wi6.H(',', "Subscribers", i);
        } else {
            M0 = wi6.M0(2131752279, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        xq6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.y == ykcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        int i2;
        xq6 xq6Var = new xq6(6, 2, k0cVar, context, true);
        for (int i3 = 0; i3 < xq6Var.getChildCount(); i3++) {
            View childAt = xq6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && wi6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = bm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (wi6.a0) {
                    i2 = bm.M(2.7f);
                } else {
                    i2 = -bm.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(p0c.d0(p0c.u0(p0c.c6, k0cVar), 1, -1));
            }
        }
        return xq6Var;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.y == ykcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}
