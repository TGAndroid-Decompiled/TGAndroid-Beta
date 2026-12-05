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
public final class zc6 extends e {
    public FrameLayout a;
    public td9 b;
    public g96 c;
    public ua3 d;
    public u31 e;
    public int f;
    public final wl3 h;
    public final boolean[] n;
    public final ArrayList r;
    public final ArrayList s;

    public zc6() {
        super(null);
        this.h = new wl3(this, (byte) 23);
        this.n = new boolean[3];
        this.r = new ArrayList();
        this.s = new ArrayList();
    }

    public final int Z(int i) {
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

    public final void a0(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 < arrayList.size()) {
                if (((tc6) arrayList.get(i2)).e == i) {
                    this.b.i1(new eh(this, i2, (byte) 11));
                    return;
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void b0(int i) {
        int Z = Z(i);
        if (Z == -1) {
            return;
        }
        this.n[Z] = true;
        d0();
        c0();
    }

    public final void c0() {
        String a0;
        ArrayList arrayList = this.r;
        arrayList.clear();
        ArrayList arrayList2 = this.s;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new tc6(1, 0, 0, 0, null));
        if (rc6.c() <= 0) {
            a0 = ag6.M0(2131748614, null);
        } else if (rc6.c() >= 100) {
            a0 = ag6.M0(2131748613, null);
        } else {
            a0 = ag6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(rc6.c())));
        }
        arrayList2.add(new tc6(2, 0, 0, 0, a0));
        arrayList2.add(new tc6(0, 0, 0, 0, ag6.M0(2131748591, null)));
        arrayList2.add(tc6.c(2131232046, 3, ag6.M0(2131748593, null)));
        boolean[] zArr = this.n;
        if (zArr[0]) {
            arrayList2.add(tc6.b(1, ag6.M0(2131748605, null)));
            arrayList2.add(tc6.b(2, ag6.M0(2131748607, null)));
        }
        arrayList2.add(tc6.c(2131232044, 28700, ag6.M0(2131748598, null)));
        if (zArr[1]) {
            arrayList2.add(tc6.b(16388, ag6.M0(2131748605, null)));
            arrayList2.add(tc6.b(8200, ag6.M0(2131748604, null)));
            arrayList2.add(tc6.b(4112, ag6.M0(2131748607, null)));
        }
        arrayList2.add(tc6.c(2131232024, this.f, ag6.M0(2131748599, null)));
        if (zArr[2]) {
            arrayList2.add(tc6.b(32, ag6.N0("LiteOptionsBackground")));
            if (!pl.Q1()) {
                arrayList2.add(tc6.b(64, ag6.N0("LiteOptionsTopics")));
            }
            arrayList2.add(tc6.b(128, ag6.N0("LiteOptionsSpoiler")));
            if (tla.o() < 1) {
                boolean z = e21.a;
            } else {
                arrayList2.add(tc6.b(256, ag6.N0("LiteOptionsBlur2")));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                if (tla.o() < 1) {
                    boolean z2 = e21.a;
                } else {
                    arrayList2.add(tc6.b(262144, ag6.N0("LiteOptionsLiquidGlass")));
                }
            }
            arrayList2.add(tc6.b(32768, ag6.N0("LiteOptionsScale")));
            if (tub.c()) {
                arrayList2.add(tc6.b(65536, ag6.N0("LiteOptionsThanos")));
            }
        }
        arrayList2.add(tc6.c(2131232028, 512, ag6.M0(2131748600, null)));
        arrayList2.add(tc6.c(2131232048, 1024, ag6.M0(2131748603, null)));
        arrayList2.add(tc6.c(2131232035, 2048, ag6.M0(2131748606, null)));
        arrayList2.add(tc6.c(2131232551, 131072, ag6.M0(2131748596, null)));
        arrayList2.add(new tc6(2, 0, 0, 0, ""));
        arrayList2.add(new tc6(5, 0, 0, 1, ag6.M0(2131748589, null)));
        arrayList2.add(new tc6(2, 0, 0, 0, ag6.N0("LiteSmoothTransitionsInfo")));
        this.d.E(arrayList, arrayList2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ag6.M0(2131746742, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 3));
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        this.a = new FrameLayout(context);
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.x1();
        td9 td9Var2 = this.b;
        g96 g96Var = new g96();
        this.c = g96Var;
        td9Var2.setLayoutManager(g96Var);
        td9 td9Var3 = this.b;
        ua3 ua3Var = new ua3(this, (byte) 1);
        this.d = ua3Var;
        td9Var3.setAdapter(ua3Var);
        this.b.setSectionsDrawBackground(true);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.b.setItemAnimator(yd3Var);
        this.a.addView(this.b, j0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new x35(this, (byte) 25));
        this.fragmentView = this.a;
        if (pl.Q1()) {
            i = 360864;
        } else {
            i = 360928;
        }
        this.f = i;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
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
                            tc6 tc6Var = (tc6) arrayList.get(S);
                            int i2 = tc6Var.a;
                            if (i2 != 3 && i2 != 4) {
                                if (i2 == 1) {
                                    ((xc6) childAt).a();
                                }
                            } else {
                                yc6 yc6Var = (yc6) childAt;
                                ImageView imageView = yc6Var.e;
                                zc6 zc6Var = yc6Var.E;
                                int i3 = tc6Var.e;
                                if (i2 == 3) {
                                    if (Integer.bitCount(i3) > 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    yc6Var.w = z;
                                    if (z) {
                                        yc6Var.c(tc6Var, true);
                                        int Z = zc6Var.Z(i3);
                                        imageView.clearAnimation();
                                        ViewPropertyAnimator animate = imageView.animate();
                                        if (Z >= 0 && zc6Var.n[Z]) {
                                            f = 180.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        xq8.t(animate.rotation(f), j63.h, 240L);
                                    }
                                    yc6Var.f.c(rc6.e(i3), true);
                                } else {
                                    yc6Var.h.a(rc6.e(i3), true);
                                }
                                yc6Var.b(rc6.f(), true);
                            }
                        }
                    }
                }
            }
            if (this.e != null && !rc6.f()) {
                this.e.b();
                this.e = null;
            }
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        HashSet hashSet = rc6.n;
        if (hashSet != null) {
            hashSet.remove(this.h);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        rc6.a(this.h);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rc6.k();
        em.t();
        lvb.s1(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
