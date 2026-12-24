package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class wl6 extends e {
    public FrameLayout a;
    public uo9 b;
    public di6 c;
    public ae3 d;
    public w51 e;
    public int f;
    public final lq3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public wl6() {
        super(null);
        this.h = new lq3(this, (byte) 24);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131746629, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 3));
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        this.a = new FrameLayout(context);
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        uo9 uo9Var2 = this.b;
        di6 di6Var = new di6();
        this.c = di6Var;
        uo9Var2.setLayoutManager(di6Var);
        uo9 uo9Var3 = this.b;
        ae3 ae3Var = new ae3(this, (byte) 1);
        this.d = ae3Var;
        uo9Var3.setAdapter(ae3Var);
        this.b.setSectionsDrawBackground(true);
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.b.setItemAnimator(th3Var);
        this.a.addView(this.b, mgf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new g75(this, (byte) 28));
        this.fragmentView = this.a;
        if (cn.S1()) {
            i = 360864;
        } else {
            i = 360928;
        }
        this.f = i;
        j0();
        return this.fragmentView;
    }

    public final int g0(int i) {
        if (i == 3) {
            return 0;
        }
        if (i == 28700) {
            return 1;
        }
        if (i == this.f) {
            return 2;
        }
        return -1;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                if (((ql6) arrayList.get(i2)).e == i) {
                    this.b.k1(new ri(this, i2, (byte) 11));
                    return;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void i0(int i) {
        int g0 = g0(i);
        if (g0 == -1) {
            return;
        }
        this.n[g0] = true;
        k0();
        j0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        String a0;
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ql6(1, 0, 0, 0, null));
        if (ol6.c() <= 0) {
            a0 = xo6.M0(2131748507, null);
        } else if (ol6.c() >= 100) {
            a0 = xo6.M0(2131748506, null);
        } else {
            a0 = xo6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(ol6.c())));
        }
        arrayList2.add(new ql6(2, 0, 0, 0, a0));
        arrayList2.add(new ql6(0, 0, 0, 0, xo6.M0(2131748484, null)));
        arrayList2.add(ql6.c(2131232053, 3, xo6.M0(2131748486, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(ql6.b(1, xo6.M0(2131748498, null)));
            arrayList2.add(ql6.b(2, xo6.M0(2131748500, null)));
        }
        arrayList2.add(ql6.c(2131232051, 28700, xo6.M0(2131748491, null)));
        if (zArr[1]) {
            arrayList2.add(ql6.b(16388, xo6.M0(2131748498, null)));
            arrayList2.add(ql6.b(8200, xo6.M0(2131748497, null)));
            arrayList2.add(ql6.b(4112, xo6.M0(2131748500, null)));
        }
        arrayList2.add(ql6.c(2131232031, this.f, xo6.M0(2131748492, null)));
        if (zArr[2]) {
            arrayList2.add(ql6.b(32, xo6.N0("LiteOptionsBackground")));
            if (!cn.S1()) {
                arrayList2.add(ql6.b(64, xo6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(ql6.b(128, xo6.N0("LiteOptionsSpoiler")));
            if (yxa.e()) {
                arrayList2.add(ql6.b(256, xo6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (yxa.o() < 1) {
                    boolean z = g41.a;
                } else {
                    arrayList2.add(ql6.b(262144, xo6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(ql6.b(32768, xo6.N0("LiteOptionsScale")));
            if (t7c.c()) {
                arrayList2.add(ql6.b(65536, xo6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(ql6.c(2131232035, 512, xo6.M0(2131748493, null)));
        arrayList2.add(ql6.c(2131232055, 1024, xo6.M0(2131748496, null)));
        arrayList2.add(ql6.c(2131232042, 2048, xo6.M0(2131748499, null)));
        arrayList2.add(ql6.c(2131232558, 131072, xo6.M0(2131748489, null)));
        arrayList2.add(new ql6(2, 0, 0, 0, ""));
        arrayList2.add(new ql6(5, 0, 0, 1, xo6.M0(2131748482, null)));
        arrayList2.add(new ql6(2, 0, 0, 0, xo6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    public final void k0() {
        boolean z;
        float f;
        if (this.b != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt != null) {
                    this.b.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= 0) {
                        ArrayList arrayList = this.s;
                        if (U < arrayList.size()) {
                            ql6 ql6Var = (ql6) arrayList.get(U);
                            int i2 = ql6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((ul6) childAt).a();
                                }
                            } else {
                                vl6 vl6Var = (vl6) childAt;
                                ImageView imageView = vl6Var.e;
                                wl6 wl6Var = vl6Var.H;
                                int i3 = ql6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    vl6Var.w = z;
                                    if (z) {
                                        vl6Var.c(ql6Var, true);
                                        int g0 = wl6Var.g0(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (g0 >= 0 && wl6Var.n[g0]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        j19.u(animate.rotation(f), m93.h, 240L);
                                    }
                                    vl6Var.f.c(ol6.e(i3), true);
                                } else {
                                    vl6Var.h.a(ol6.e(i3), true);
                                }
                                vl6Var.b(ol6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !ol6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = ol6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        ol6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ol6.k();
        rn.s();
        l8c.t1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
