package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.c;
public final class wl6 extends e {
    public st a;
    public rb9 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131748347, null));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 7));
        this.a = new st((byte) 13, context, this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new l86(1, false));
        frameLayout.addView(this.b, g2i.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new vl6(this));
        this.b.z1();
        this.b.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    public final void e0(int i) {
        Integer num = null;
        if (i == this.c) {
            int i2 = 0;
            for (int i3 = 3; i3 >= 0; i3--) {
                if (!zhf.h(i3).o()) {
                    i2++;
                    if (num == null) {
                        num = Integer.valueOf(i3);
                    }
                }
            }
            if (!zhf.n()) {
                i2--;
            }
            if (i2 > 0 && num != null) {
                presentFragment(new tl6(num.intValue()));
            } else if (!zhf.n()) {
                showDialog(new z76(7, this.currentAccount, null, getParentActivity(), this));
            }
        } else if (i == this.d) {
            presentFragment(PasscodeActivity.u0());
        } else if (i == this.e) {
            presentFragment(new h81());
        } else if (i == this.f) {
            presentFragment(new x8(3));
        } else if (i == this.h) {
            showDialog(sk.R(this, null));
        } else if (i == this.r && getParentActivity() != null) {
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.r(500L);
            int i4 = this.currentAccount;
            mj6 mj6Var = new mj6(this, bfVar, (byte) 11);
            c[] cVarArr = c.U;
            if (!gg7.w1(i4).r4.D0.f) {
                mj6Var.run();
            } else {
                pm.h3(new w03(i4, mj6Var, (byte) 12));
            }
        }
    }

    public final void f0(defpackage.bf r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl6.f0(bf):void");
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void i0() {
        gg7.w1(this.currentAccount).O3(1);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ls3.q(this.currentAccount).g();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        this.w = 1;
        if (zhf.c() < 4) {
            int i = this.w;
            this.w = i + 1;
            this.c = i;
        } else {
            this.c = -1;
        }
        if (oia.q.length() <= 0) {
            int i2 = this.w;
            this.w = i2 + 1;
            this.d = i2;
        } else {
            this.d = -1;
        }
        int i3 = this.w;
        this.e = i3;
        this.f = i3 + 1;
        this.h = i3 + 2;
        this.n = i3 + 3;
        this.r = i3 + 4;
        this.w = i3 + 6;
        this.s = i3 + 5;
        return true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
