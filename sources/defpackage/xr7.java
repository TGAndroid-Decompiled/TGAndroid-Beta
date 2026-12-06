package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class xr7 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        String M0;
        String str;
        int i;
        co6 co6Var = (co6) view;
        long j = yfcVar.y;
        co6Var.setDelegate(new m12((fkc) yfcVar.H, j, (byte) 10));
        TLRPC.Chat M02 = qh7.s1(uic.t0).M0(Long.valueOf(j));
        if (M02 != null && (i = M02.participants_count) > 0) {
            M0 = fg6.H(',', "Subscribers", i);
        } else {
            M0 = fg6.M0(2131752281, null);
        }
        if (M02 != null) {
            str = M02.title;
        } else {
            str = "";
        }
        co6Var.c(M02, str, M0, z);
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.y == yfcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        int i2;
        co6 co6Var = new co6(context, 6, 2, true, nvbVar);
        for (int i3 = 0; i3 < co6Var.getChildCount(); i3++) {
            View childAt = co6Var.getChildAt(i3);
            if ((childAt instanceof ImageView) && fg6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = ul.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                if (fg6.a0) {
                    i2 = ul.M(2.7f);
                } else {
                    i2 = -ul.M(2.7f);
                }
                childAt.setTranslationX(i2);
                childAt.setBackground(svb.f0(svb.w0(svb.i6, nvbVar), 1, -1));
            }
        }
        return co6Var;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.y == yfcVar2.y) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }
}
