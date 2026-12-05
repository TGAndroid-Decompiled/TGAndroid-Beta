package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class za3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {lvb.Yj, lvb.Zj, lvb.ck, lvb.bk, lvb.ak, lvb.gk, lvb.hk};
    public static final int[] w = {2131232149, 2131232143, 2131232146, 2131232144, 2131232145, 2131232150, 2131232142};
    public static final int[] x = {2131748502, 2131748511, 2131748506, 2131748192, 2131748508, 2131748518, 2131752568};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public mqc a;
    public lqc b;
    public FrameLayout c;
    public View d;
    public final gf9 e;
    public boolean f;
    public int h;
    public int n;

    public za3() {
        super(null);
        this.e = new gf9(0, false);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ag6.M0(2131748041, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 10));
        b6 b6Var = new b6(context, (byte) 10);
        jwb.h(lvb.a7, null, b6Var);
        mqc mqcVar = new mqc(context, null);
        this.a = mqcVar;
        mqcVar.setAdapter(new do2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.k(-2, true);
        b6Var.addView(this.a, j0f.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, j0f.e(-1, 0, 48));
        this.d.getLayoutParams().height = pl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(dh0.h(this.h) - pl.M(9.66f));
        this.c.addView(this.b, j0f.c(48.0f, -1));
        this.c.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        FrameLayout frameLayout = this.c;
        hm0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(x1e.l(this.resourceProvider));
        c.r(pl.M(9.66f));
        c.s(pl.M(18.0f));
        frameLayout.setBackground(c);
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        mqc mqcVar2 = this.a;
        nsa nsaVar = this.simpleActionBar;
        hvb hvbVar = this.resourceProvider;
        baseSimpleGlass.m = b6Var;
        baseSimpleGlass.n = mqcVar2;
        baseSimpleGlass.a.c(mqcVar2);
        baseSimpleGlass.l(b6Var, nsaVar, hvbVar);
        getBaseSimpleGlass().o = new ch0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().n = null;
        b6Var.addView(this.c, j0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final hvb getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (pl.B(lvb.w0(null, lvb.w8, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getY() <= pl.M(48.0f) + a.getCurrentActionBarHeight()) {
                return true;
            }
        }
        if (this.a.getCurrentPosition() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h = i2;
        this.n = i4;
        this.c.setTranslationY(dh0.h(i2) - pl.M(9.66f));
        this.d.getLayoutParams().height = pl.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            wa3 wa3Var = (wa3) it.next();
            za3 za3Var = wa3Var.w3;
            dh0.i(wa3Var, za3Var.h, za3Var.n, pl.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            rt7.e().k(rt7.w4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof wa3)) {
            return;
        }
        wa3 wa3Var = (wa3) currentView;
        wa3Var.i1(new sa3(wa3Var));
    }
}
