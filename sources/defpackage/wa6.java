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
public final class wa6 extends e {
    public FrameLayout a;
    public ra9 b;
    public e76 c;
    public h93 d;
    public w21 e;
    public int f;
    public final lk3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public wa6() {
        super(null);
        this.h = new lk3(this, (byte) 23);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    public final int Y(int i) {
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

    public final void Z(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                if (((qa6) arrayList.get(i2)).e == i) {
                    this.b.i1(new wg(this, i2, (byte) 11), 700, true);
                    return;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void a0(int i) {
        int Y = Y(i);
        if (Y == -1) {
            return;
        }
        this.n[Y] = true;
        c0();
        b0();
    }

    public final void b0() {
        String a0;
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new qa6(1, 0, 0, 0, null));
        if (oa6.c() <= 0) {
            a0 = xd6.M0(2131748617, null);
        } else if (oa6.c() >= 100) {
            a0 = xd6.M0(2131748616, null);
        } else {
            a0 = xd6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(oa6.c())));
        }
        arrayList2.add(new qa6(2, 0, 0, 0, a0));
        arrayList2.add(new qa6(0, 0, 0, 0, xd6.M0(2131748594, null)));
        arrayList2.add(qa6.c(2131232046, 3, xd6.M0(2131748596, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(qa6.b(1, xd6.M0(2131748608, null)));
            arrayList2.add(qa6.b(2, xd6.M0(2131748610, null)));
        }
        arrayList2.add(qa6.c(2131232044, 28700, xd6.M0(2131748601, null)));
        if (zArr[1]) {
            arrayList2.add(qa6.b(16388, xd6.M0(2131748608, null)));
            arrayList2.add(qa6.b(8200, xd6.M0(2131748607, null)));
            arrayList2.add(qa6.b(4112, xd6.M0(2131748610, null)));
        }
        arrayList2.add(qa6.c(2131232024, this.f, xd6.M0(2131748602, null)));
        if (zArr[2]) {
            arrayList2.add(qa6.b(32, xd6.N0("LiteOptionsBackground")));
            if (!hl.P1()) {
                arrayList2.add(qa6.b(64, xd6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(qa6.b(128, xd6.N0("LiteOptionsSpoiler")));
            if (qia.o() < 1) {
                boolean z = g11.a;
            } else {
                arrayList2.add(qa6.b(256, xd6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (qia.o() < 1) {
                    boolean z2 = g11.a;
                } else {
                    arrayList2.add(qa6.b(262144, xd6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(qa6.b(32768, xd6.N0("LiteOptionsScale")));
            if (frb.c()) {
                arrayList2.add(qa6.b(65536, xd6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(qa6.c(2131232028, 512, xd6.M0(2131748603, null)));
        arrayList2.add(qa6.c(2131232048, 1024, xd6.M0(2131748606, null)));
        arrayList2.add(qa6.c(2131232035, 2048, xd6.M0(2131748609, null)));
        arrayList2.add(qa6.c(2131232546, 131072, xd6.M0(2131748599, null)));
        arrayList2.add(new qa6(2, 0, 0, 0, ""));
        arrayList2.add(new qa6(5, 0, 0, 1, xd6.M0(2131748592, null)));
        arrayList2.add(new qa6(2, 0, 0, 0, xd6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    public final void c0() {
        boolean z;
        float f;
        if (this.b != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt != null) {
                    this.b.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= 0) {
                        ArrayList arrayList = this.s;
                        if (S < arrayList.size()) {
                            qa6 qa6Var = (qa6) arrayList.get(S);
                            int i2 = qa6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((ua6) childAt).a();
                                }
                            } else {
                                va6 va6Var = (va6) childAt;
                                ImageView imageView = va6Var.e;
                                wa6 wa6Var = va6Var.E;
                                int i3 = qa6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    va6Var.w = z;
                                    if (z) {
                                        va6Var.c(qa6Var, true);
                                        int Y = wa6Var.Y(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (Y >= 0 && wa6Var.n[Y]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        tn8.t(animate.rotation(f), v43.h, 240L);
                                    }
                                    va6Var.f.c(oa6.e(i3), true);
                                } else {
                                    va6Var.h.a(oa6.e(i3), true);
                                }
                                va6Var.b(oa6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !oa6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(xd6.M0(2131746787, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 4));
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new FrameLayout(context);
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        ra9 ra9Var2 = this.b;
        e76 e76Var = new e76();
        this.c = e76Var;
        ra9Var2.setLayoutManager(e76Var);
        ra9 ra9Var3 = this.b;
        h93 h93Var = new h93(this, (byte) 1);
        this.d = h93Var;
        ra9Var3.setAdapter(h93Var);
        this.b.setSectionsDrawBackground(true);
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        this.b.setItemAnimator(lc3Var);
        this.a.addView(this.b, rwe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new n25(this, (byte) 24));
        this.fragmentView = this.a;
        if (hl.P1()) {
            i = 360864;
        } else {
            i = 360928;
        }
        this.f = i;
        b0();
        return this.fragmentView;
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = oa6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        oa6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        oa6.k();
        wl.t();
        xrb.s1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
