package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class xd3 extends e {
    public static final int[][] r = {new int[]{-14899731, -15431455}, new int[]{-11154873, -14175180}, new int[]{-11565578, -13276952}, new int[]{-1007845, -1996271}, new int[]{-765355, -2148011}, new int[]{-3903756, -6335009}, new int[]{-13451058, -14836538}};
    public static final int[] s = {ord.Qj, ord.Rj, ord.Uj, ord.Tj, ord.Sj, ord.Yj, ord.Zj};
    public static final int[] w = {2131232156, 2131232150, 2131232153, 2131232151, 2131232152, 2131232157, 2131232149};
    public static final int[] x = {2131748398, 2131748407, 2131748402, 2131748083, 2131748404, 2131748414, 2131752538};
    public static final int[] y = {2, 5, 4, 1, 7, 3, 0};
    public fpe a;
    public epe b;
    public FrameLayout c;
    public View d;
    public final bq9 e;
    public boolean f;
    public int h;
    public int n;

    public xd3() {
        super(null);
        this.e = new bq9(0, false);
    }

    public final void F0() {
        View currentView = this.a.getCurrentView();
        if (!(currentView instanceof ud3)) {
            return;
        }
        ud3 ud3Var = (ud3) currentView;
        ud3Var.k1(new qd3(ud3Var));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131747932, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 11));
        b6 b6Var = new b6(context, (byte) 11);
        qsd.h(ord.U6, null, b6Var);
        fpe fpeVar = new fpe(context, null);
        this.a = fpeVar;
        fpeVar.setAdapter(new xq2(this, (byte) 2));
        this.c = new FrameLayout(context);
        this.b = this.a.k(-2, true);
        b6Var.addView(this.a, tzg.e(-1, -1, 119));
        View view = new View(context);
        this.d = view;
        b6Var.addView(view, tzg.e(-1, 0, 48));
        this.d.getLayoutParams().height = an.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        this.c.setTranslationY(wi0.h(this.h) - an.M(9.66f));
        this.c.addView(this.b, tzg.c(48.0f, -1));
        this.c.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        FrameLayout frameLayout = this.c;
        eo0 c = getBaseSimpleGlass().c.c(this.c, null, false);
        c.q(r1g.m(this.resourceProvider));
        c.r(an.M(9.66f));
        c.s(an.M(18.0f));
        frameLayout.setBackground(c);
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        fpe fpeVar2 = this.a;
        n4b n4bVar = this.simpleActionBar;
        krd krdVar = this.resourceProvider;
        baseSimpleGlass.n = b6Var;
        baseSimpleGlass.o = fpeVar2;
        baseSimpleGlass.a.c(fpeVar2);
        baseSimpleGlass.l(b6Var, n4bVar, krdVar);
        getBaseSimpleGlass().p = new vi0(this, b6Var, (byte) 4);
        getBaseSimpleGlass().o = null;
        b6Var.addView(this.c, tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        this.d.setBackground(getBaseSimpleGlass().b(this.d));
        this.simpleActionBar.setBackground(null);
        this.fragmentView = b6Var;
        return b6Var;
    }

    @Override
    public final krd getResourceProvider() {
        return null;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (!this.f) {
            return super.isLightStatusBar();
        }
        if (an.B(ord.v0(null, ord.q8, false)) <= 0.721f) {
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
            if (motionEvent.getY() <= an.M(48.0f) + a.getCurrentActionBarHeight()) {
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
        this.c.setTranslationY(wi0.h(i2) - an.M(9.66f));
        this.d.getLayoutParams().height = an.M(44.0f) + a.getCurrentActionBarHeight() + this.h;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ud3 ud3Var = (ud3) it.next();
            xd3 xd3Var = ud3Var.z3;
            wi0.i(ud3Var, xd3Var.h, xd3Var.n, an.M(42.0f) + a.getCurrentActionBarHeight(), 0);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        if (f > 0.5f && !this.f) {
            this.f = true;
            e38.e().k(e38.A4, new Object[0]);
        }
        super.onTransitionAnimationProgress(z, f);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
