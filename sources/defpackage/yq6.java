package defpackage;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class yq6 extends djf implements ax7, lc4 {
    public static final int[] f0 = {1, 0, 2, 3, 4, 5};
    public h9f J;
    public w25 K;
    public FrameLayout L;
    public ar6 M;
    public in0 N;
    public vq6 O;
    public Integer P;
    public an3 Q;
    public h75[] R;
    public int S;
    public int T;
    public int U;
    public zia V;
    public boolean W;
    public an5 X;
    public boolean Y;
    public final a75 Z;
    public final e75 a0;
    public final e75 b0;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] H = new boolean[4];
    public final fo0 I = new fo0(0, this, i63.h, 380, true);
    public final RectF c0 = new RectF();
    public final RectF d0 = new RectF();
    public final tq6 e0 = new tq6(this, (byte) 0);

    public yq6() {
        if (Build.VERSION.SDK_INT >= 31) {
            e75 e75Var = new e75(null);
            f51 f51Var = new f51((Object) this, false, (byte) 10);
            if (e75Var.c == null) {
                e75Var.c = new dk9(e75Var.b, f51Var);
            }
            this.a0 = e75Var;
            e75 e75Var2 = new e75(null);
            f51 f51Var2 = new f51((Object) this, true, (byte) 10);
            if (e75Var2.c == null) {
                e75Var2.c = new dk9(e75Var2.b, f51Var2);
            }
            this.b0 = e75Var2;
        } else {
            this.a0 = null;
            this.b0 = null;
        }
        this.Z = new a75();
        this.w = getMessagesController().I3();
        this.x = getMessagesController().w();
        tz tzVar = new tz(this, (byte) 13);
        setBulletinDelegate(tzVar);
        o41.a(this.b, tzVar);
    }

    public final boolean A0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq6.A0(android.view.View):boolean");
    }

    public final an3 B0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        an3 an3Var = new an3(bundle);
        this.Q = an3Var;
        an3Var.N3 = new zd3(this, (byte) 25);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new bjf(an3Var));
        return this.Q;
    }

    public final void C0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            h75[] h75VarArr = this.R;
            if (i2 < h75VarArr.length) {
                h75 h75Var = h75VarArr[i2];
                if (v0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h75Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void D0(boolean z, float f) {
        for (int i = 0; i < this.R.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(v0(i) - f));
            h75 h75Var = this.R[i];
            h75Var.N = max;
            h75Var.M = z;
            h75Var.invalidate();
        }
        this.M.invalidate();
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            t0();
            r0();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.b5));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final boolean canBeginSlide() {
        e k0 = k0();
        if (k0 != null && k0.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        super.createView(context);
        ar6 ar6Var = new ar6(context, this.resourceProvider);
        this.M = ar6Var;
        ar6Var.setClipChildren(false);
        this.M.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        this.M.setMaxWidth(nm.M(344.0f));
        h75[] h75VarArr = new h75[6];
        this.R = h75VarArr;
        h75VarArr[0] = h75.c(context, this.resourceProvider, g75.r, 2131748313);
        this.R[1] = h75.c(context, this.resourceProvider, g75.h, 2131747798);
        this.R[2] = h75.c(context, this.resourceProvider, g75.f, 2131748312);
        this.R[3] = h75.c(context, this.resourceProvider, g75.s, 2131745018);
        this.R[4] = h75.c(context, this.resourceProvider, g75.n, 2131748314);
        h75[] h75VarArr2 = this.R;
        ule uleVar = this.resourceProvider;
        int i = this.currentAccount;
        h75 h75Var = new h75(context);
        h75Var.a.setText(fj6.M0(2131748311, null));
        h75Var.b.setVisibility(8);
        k2d b2 = mk7.w1(i).b2(Long.valueOf(t9f.h(i).e()));
        sd0 sd0Var = new sd0(0, b2);
        cg0 cg0Var = new cg0(context);
        cg0Var.g(b2, sd0Var);
        cg0Var.setRoundRadius(nm.M(11.0f));
        h75Var.c = cg0Var;
        h75Var.addView(cg0Var, euh.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        h75Var.x = yle.u0(yle.Ll, uleVar);
        h75Var.s = yle.u0(yle.Jl, uleVar);
        h75Var.w = yle.u0(yle.Kl, uleVar);
        h75Var.a();
        h75VarArr2[5] = h75Var;
        this.R[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yq6 yq6Var = this.b;
                switch (b) {
                    case 0:
                        return yq6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = yq6Var.a;
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null || !yq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((bjf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof xu7) {
                                    xu7 xu7Var = (xu7) eVar;
                                    xu7Var.presentFragment(new yv7(new v87(xu7Var, (byte) 2)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yq6Var.presentFragment(new yv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K = h16.K(yq6Var, view);
                        K.b(2131232114, fj6.M0(2131747884, null), new tq6(yq6Var, (byte) 5), false);
                        K.b(2131232098, fj6.M0(2131742849, null), new tq6(yq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -nm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K2 = h16.K(yq6Var, view);
                        K2.b(2131231783, fj6.M0(2131749132, null), new tq6(yq6Var, (byte) 3), false);
                        K2.b(2131232068, fj6.M0(2131748964, null), new tq6(yq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -nm.M(4.0f));
                        ShapeDrawable Z2 = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        yq6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yq6 yq6Var = this.b;
                switch (b) {
                    case 0:
                        return yq6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = yq6Var.a;
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null || !yq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((bjf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof xu7) {
                                    xu7 xu7Var = (xu7) eVar;
                                    xu7Var.presentFragment(new yv7(new v87(xu7Var, (byte) 2)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yq6Var.presentFragment(new yv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K = h16.K(yq6Var, view);
                        K.b(2131232114, fj6.M0(2131747884, null), new tq6(yq6Var, (byte) 5), false);
                        K.b(2131232098, fj6.M0(2131742849, null), new tq6(yq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -nm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K2 = h16.K(yq6Var, view);
                        K2.b(2131231783, fj6.M0(2131749132, null), new tq6(yq6Var, (byte) 3), false);
                        K2.b(2131232068, fj6.M0(2131748964, null), new tq6(yq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -nm.M(4.0f));
                        ShapeDrawable Z2 = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        yq6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yq6 yq6Var = this.b;
                switch (b) {
                    case 0:
                        return yq6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = yq6Var.a;
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null || !yq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((bjf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof xu7) {
                                    xu7 xu7Var = (xu7) eVar;
                                    xu7Var.presentFragment(new yv7(new v87(xu7Var, (byte) 2)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yq6Var.presentFragment(new yv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K = h16.K(yq6Var, view);
                        K.b(2131232114, fj6.M0(2131747884, null), new tq6(yq6Var, (byte) 5), false);
                        K.b(2131232098, fj6.M0(2131742849, null), new tq6(yq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -nm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K2 = h16.K(yq6Var, view);
                        K2.b(2131231783, fj6.M0(2131749132, null), new tq6(yq6Var, (byte) 3), false);
                        K2.b(2131232068, fj6.M0(2131748964, null), new tq6(yq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -nm.M(4.0f));
                        ShapeDrawable Z2 = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        yq6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yq6 yq6Var = this.b;
                switch (b) {
                    case 0:
                        return yq6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = yq6Var.a;
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null || !yq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((bjf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof xu7) {
                                    xu7 xu7Var = (xu7) eVar;
                                    xu7Var.presentFragment(new yv7(new v87(xu7Var, (byte) 2)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yq6Var.presentFragment(new yv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K = h16.K(yq6Var, view);
                        K.b(2131232114, fj6.M0(2131747884, null), new tq6(yq6Var, (byte) 5), false);
                        K.b(2131232098, fj6.M0(2131742849, null), new tq6(yq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -nm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K2 = h16.K(yq6Var, view);
                        K2.b(2131231783, fj6.M0(2131749132, null), new tq6(yq6Var, (byte) 3), false);
                        K2.b(2131232068, fj6.M0(2131748964, null), new tq6(yq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -nm.M(4.0f));
                        ShapeDrawable Z2 = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        yq6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yq6 yq6Var = this.b;
                switch (b) {
                    case 0:
                        return yq6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = yq6Var.a;
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null || !yq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((bjf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof xu7) {
                                    xu7 xu7Var = (xu7) eVar;
                                    xu7Var.presentFragment(new yv7(new v87(xu7Var, (byte) 2)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yq6Var.presentFragment(new yv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K = h16.K(yq6Var, view);
                        K.b(2131232114, fj6.M0(2131747884, null), new tq6(yq6Var, (byte) 5), false);
                        K.b(2131232098, fj6.M0(2131742849, null), new tq6(yq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -nm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (yq6Var.getParentActivity() == null || yq6Var.getParentActivity() == null) {
                            return false;
                        }
                        h16 K2 = h16.K(yq6Var, view);
                        K2.b(2131231783, fj6.M0(2131749132, null), new tq6(yq6Var, (byte) 3), false);
                        K2.b(2131232068, fj6.M0(2131748964, null), new tq6(yq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -nm.M(4.0f));
                        ShapeDrawable Z2 = yle.Z(nm.M(28.0f), yq6Var.getThemedColor(yle.X5));
                        Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        yq6Var.z0(view);
                        return true;
                }
            }
        });
        this.M.T.add(this.R[0]);
        this.M.T.add(this.R[1]);
        this.M.T.add(this.R[2]);
        this.M.T.add(this.R[4]);
        this.M.T.add(this.R[5]);
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = f0[i2];
            h75 h75Var2 = this.R[i3];
            h75Var2.setOnClickListener(new v0(this, i3, (byte) 11));
            this.M.addView(this.R[i3]);
            this.M.j(h75Var2, true, false);
        }
        s0(false);
        C0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(yle.X5);
        a75 a75Var = this.Z;
        a75Var.a(themedColor);
        tjf tjfVar = new tjf(this.b);
        v65 v65Var = this.a0;
        if (v65Var == null) {
            v65Var = a75Var;
        }
        v65 v65Var2 = this.b0;
        if (v65Var2 == null) {
            v65Var2 = a75Var;
        }
        kn0 kn0Var = new kn0(v65Var, v65Var2, a75Var);
        tx5 tx5Var = this.b;
        kn0Var.h = tjfVar;
        kn0Var.i = tx5Var;
        kn0Var.k = true;
        in0 c = kn0Var.c(this.M, awg.g(this.resourceProvider), false);
        this.N = c;
        c.s(nm.M(28.0f));
        this.N.r(nm.M(7.666f));
        this.M.setBackground(this.N);
        kn0 kn0Var2 = new kn0(a75Var, a75Var, a75Var);
        tx5 tx5Var2 = this.b;
        kn0Var2.h = tjfVar;
        kn0Var2.i = tx5Var2;
        this.O = new View(context);
        rn0 rn0Var = new rn0(kn0Var2.c(this.O, null, false));
        rn0Var.b(nm.M(60.0f), true);
        this.O.setBackground(rn0Var);
        this.b.addView(this.O, euh.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new z20((byte) 1));
        this.L.addView(this.M, euh.e(-1, 72, 81));
        this.L.setClipToPadding(false);
        this.b.addView(this.L, euh.e(-1, -2, 80));
        w25 w25Var = new w25(context, (byte) 1);
        this.K = w25Var;
        this.b.addView(w25Var, euh.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        w25 w25Var2 = this.K;
        ((ApplicationLoaderImpl) aVar).getClass();
        h9f h9fVar = new h9f(parentActivity, w25Var2);
        this.J = h9fVar;
        h9fVar.updateAppUpdateViews(this.currentAccount, false);
        u0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h75 h75Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != ex7.P4 && i != 2) {
            if (i == ex7.a5) {
                h9f h9fVar = this.J;
                if (h9fVar != null) {
                    h9fVar.updateFileProgress(null);
                    this.J.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == ex7.a2) {
                String str = (String) objArr[0];
                ibd ibdVar = apa.f1;
                if (ibdVar != null && ibdVar.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ex7.b2) {
                String str2 = (String) objArr[0];
                ibd ibdVar2 = apa.f1;
                if (ibdVar2 != null && ibdVar2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ex7.Z1) {
                h9f h9fVar2 = this.J;
                if (h9fVar2 != null) {
                    h9fVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == ex7.Z4) {
                h9f h9fVar3 = this.J;
                if (h9fVar3 != null && (launchActivity = LaunchActivity.N1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.h0.size() != 1) {
                        z = false;
                    }
                    h9fVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == ex7.C4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    bjf bjfVar = (bjf) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && bjfVar != null) {
                        bjfVar.a.clearViews();
                    }
                }
                return;
            } else if (i == ex7.l0) {
                h75[] h75VarArr = this.R;
                if (h75VarArr != null && (h75Var = h75VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    k2d b2 = mk7.w1(i5).b2(Long.valueOf(t9f.h(i5).e()));
                    h75Var.c.g(b2, new sd0(0, b2));
                    return;
                }
                return;
            } else if (i == ex7.Y5) {
                o0();
                return;
            } else if (i != ex7.W3 && i != ex7.o5 && i != ex7.X5) {
                return;
            } else {
                p0();
                return;
            }
        }
        View view = this.fragmentView;
        u0((view == null || !view.isAttachedToWindow()) ? false : false);
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e k0 = k0();
        if (k0 != null) {
            return k0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override
    public final zw3 getEdgeToEdgeSupportMode() {
        return zw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    @Override
    public final e i0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new xu7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        } else if (i == 2) {
            if (this.x) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("needFinishFragment", false);
                bundle2.putBoolean("hasMainTabs", true);
                return new ab1(bundle2);
            }
            return new ula(eu2.m("hasMainTabs", true));
        } else if (i == z) {
            an3 an3Var = new an3(eu2.m("hasMainTabs", true));
            this.Q = an3Var;
            an3Var.N3 = new zd3(this, (byte) 25);
            return an3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", t9f.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    public final void l0() {
        e75 e75Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (e75Var = this.a0) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            n0();
            u65 f = d65.f();
            if (!f.a) {
                e75Var = null;
            } else if (!f.b || i < 33) {
                e75Var = this.b0;
            }
            if (e75Var != null) {
                e75Var.o(measuredWidth, measuredHeight);
                e75Var.c.a();
            }
        }
    }

    public final void m0() {
        float f;
        int themedColor = getThemedColor(yle.U6);
        int themedColor2 = getThemedColor(yle.X5);
        cjf cjfVar = this.c;
        if (cjfVar != null) {
            f = cjfVar.p(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.Z.a(so2.f(f, themedColor, themedColor2));
        vq6 vq6Var = this.O;
        if (vq6Var != null) {
            vq6Var.invalidate();
        }
        in0 in0Var = this.N;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        l0();
        vq6 vq6Var2 = this.O;
        if (vq6Var2 != null) {
            vq6Var2.invalidate();
        }
        ar6 ar6Var = this.M;
        if (ar6Var != null) {
            ar6Var.invalidate();
        }
        h75[] h75VarArr = this.R;
        if (h75VarArr != null) {
            for (h75 h75Var : h75VarArr) {
                h75Var.g();
            }
        }
    }

    public final void n0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.a0 != null && this.b != null) {
            w25 w25Var = this.K;
            if (w25Var != null && w25Var.a()) {
                i = nm.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.S) - i) - nm.M(8.0f)) - nm.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((bjf) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.d0;
                        rectF.set(0.0f, height2 - nm.M(1.0f), view.getWidth(), nm.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.e0);
                    }
                }
            }
        }
    }

    public final void o0() {
        h75 h75Var;
        if (this.M != null && (h75Var = this.R[2]) != null) {
            if (this.w) {
                h75Var.e(null, true, false);
                return;
            }
            boolean w = jx2.w();
            if (w) {
                mk7.h1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (t9f.h(this.currentAccount).Y && !w && mk7.h1().getBoolean("askAboutContacts2", true)) {
                this.R[2].e("!", true, true);
            } else {
                this.R[2].e(null, true, true);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        boolean onBackPressed = super.onBackPressed(z);
        if (onBackPressed && this.c.getCurrentPosition() != (z2 = this.w)) {
            if (z) {
                this.c.E(z2 ? 1 : 0);
                return false;
            }
            return false;
        }
        return onBackPressed;
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        e k0 = k0();
        if (k0 != null) {
            k0.onBeginSlide();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        zia ziaVar = new zia(ex7.f(this.currentAccount), this);
        ziaVar.b(ex7.a2);
        ziaVar.b(ex7.Z1);
        ziaVar.b(ex7.b2);
        ziaVar.b(ex7.P4);
        ziaVar.b(2);
        ziaVar.b(ex7.l0);
        ziaVar.b(ex7.Y5);
        ziaVar.b(ex7.W3);
        ziaVar.b(ex7.o5);
        ziaVar.b(ex7.X5);
        ziaVar.d(ex7.Z4);
        ziaVar.d(ex7.a5);
        ziaVar.d(ex7.C4);
        this.V = ziaVar;
        p0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.W = true;
        setBulletinDelegate(null);
        o41.h(this.b);
        zia ziaVar = this.V;
        if (ziaVar != null) {
            ziaVar.a();
            this.V = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        an5 an5Var = this.X;
        if (an5Var != null) {
            an5Var.f(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        m0();
        o0();
        u0(true);
        p0();
        q0(false);
        if (!this.Y && t9f.c() >= 2) {
            if (this.X == null && cn5.r.c()) {
                nm.i3(new tq6(this, (byte) 9), 1500L);
            }
            this.Y = true;
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        e k0 = k0();
        if (k0 != null) {
            k0.onSlideProgress(z, f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0() {
        Object[] objArr;
        Object[] objArr2;
        int currentPosition;
        int i;
        cjf cjfVar;
        boolean I3 = getMessagesController().I3();
        boolean w = getMessagesController().w();
        if (I3 != this.w) {
            objArr = 1;
        } else {
            objArr = null;
        }
        if (w != this.x) {
            objArr2 = 1;
        } else {
            objArr2 = null;
        }
        if ((objArr == null && objArr2 == null) || this.W) {
            return;
        }
        if (objArr != null && this.fragmentView != null && (cjfVar = this.c) != null && (cjfVar.L || cjfVar.s())) {
            this.y = true;
            return;
        }
        this.w = I3;
        this.x = w;
        boolean[] zArr = this.H;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            bjf bjfVar = (bjf) sparseArray.get(0);
            bjf bjfVar2 = (bjf) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (bjfVar != null) {
                sparseArray.put(1, bjfVar);
            }
            if (bjfVar2 != null) {
                sparseArray.put(0, bjfVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            cjf cjfVar2 = this.c;
            if (cjfVar2 != null && this.fragmentView != null && ((currentPosition = cjfVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                cjf cjfVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                cjfVar3.setPosition(i);
            }
            boolean z = zArr[0];
            zArr[0] = zArr[1];
            zArr[1] = z;
            zArr[!this.w ? 1 : 0] = true;
        }
        if (objArr2 != null) {
            zArr[2] = true;
        }
        View view = this.fragmentView;
        if (view != null && this.M != null) {
            s0(view.isAttachedToWindow());
            o0();
            if (objArr != null) {
                C0(this.c.getCurrentPosition(), false);
            }
        }
        q0(false);
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e k0 = k0();
        if (k0 != null) {
            k0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0(boolean z) {
        cjf cjfVar;
        View view = this.fragmentView;
        boolean[] zArr = this.H;
        if (view != null && (cjfVar = this.c) != null) {
            if (!cjfVar.L && !cjfVar.s() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            j0(i);
                            zArr[i] = false;
                        } else if (z) {
                            nm.h3(new tq6(this, (byte) 8));
                        } else {
                            this.c.E(this.w ? 1 : 0);
                            C0(this.w ? 1 : 0, true);
                        }
                    }
                }
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                j0(i2);
                zArr[i2] = false;
            }
        }
    }

    public final void r0() {
        int i;
        cjf cjfVar = this.c;
        if (cjfVar != null && this.O != null) {
            float a = 1.0f - mvh.a(Math.abs(3.0f - cjfVar.getPositionAnimated()), 0.0f, 1.0f);
            float V1 = (1.0f - ((1.0f - nm.V1(0.0f, 1.0f, nm.T0(this.S))) * a)) * this.I.e;
            this.O.setAlpha(V1);
            this.O.setTranslationY(a * nm.M(48.0f));
            vq6 vq6Var = this.O;
            if (V1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            vq6Var.setVisibility(i);
        }
    }

    public final void s0(boolean z) {
        ar6 ar6Var = this.M;
        if (ar6Var != null) {
            ar6Var.j(this.R[1], this.w, z);
            this.M.j(this.R[2], !this.w, z);
            this.M.j(this.R[3], !this.x, z);
            this.M.j(this.R[4], this.x, z);
        }
    }

    public final void t0() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.K.a()) {
            i = nm.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.I.e;
        this.L.setTranslationY(nm.Y1(f, nm.M(40.0f) + i3, i3));
        ar6 ar6Var = this.M;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        ar6Var.setClickable(z);
        ar6 ar6Var2 = this.M;
        if (i4 <= 0) {
            z2 = false;
        }
        ar6Var2.setEnabled(z2);
        this.M.setAlpha(f);
        ar6 ar6Var3 = this.M;
        if (f <= 0.0f) {
            i2 = 8;
        }
        ar6Var3.setVisibility(i2);
    }

    public final void u0(boolean z) {
        if (this.M == null) {
            return;
        }
        int i = cn7.c0(this.currentAccount).O;
        if (i > 0) {
            this.R[0].e(fj6.E(i, ','), false, z);
            return;
        }
        this.R[0].e(null, false, z);
    }

    public final int v0(int i) {
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3 || i == 4) {
                    return 2;
                }
                return 3;
            }
            return !this.w ? 1 : 0;
        }
        return this.w ? 1 : 0;
    }

    public final void w0(int i, h16 h16Var) {
        if (this.currentAccount != i) {
            h16Var.v();
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        }
    }

    public final void x0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!t9f.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!t9f.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new kp6(num.intValue()));
        } else if (!t9f.n()) {
            showDialog(new kb6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void y0() {
        t9f userConfig = getUserConfig();
        if (userConfig.a0) {
            userConfig.a0 = false;
            userConfig.u(false);
        }
        ex7.f(this.currentAccount).k(ex7.X5, new Object[0]);
    }

    public final void z0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (t9f.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new wf6((byte) 6));
        h16 K = h16.K(this, view);
        if (t9f.c() < 4) {
            K.b(2131232059, fj6.M0(2131754477, null), new tq6(this, (byte) 2), false);
        }
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                int intValue = ((Integer) obj).intValue();
                if (this.currentAccount == intValue) {
                    z = 1;
                } else {
                    z = i;
                }
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(i);
                int i4 = yle.c6;
                Drawable W = yle.W(getThemedColor(i4), i, i);
                wme M = ane.M(i4);
                ule resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                ane.j(linearLayout, W, null, M, resourceProvider);
                k2d f = t9f.h(intValue).f();
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.p(f);
                mm3 mm3Var = new mm3(this, getParentActivity(), z);
                linearLayout.addView(mm3Var, euh.t(34, 34, 16, 12, 0, 0, 0));
                cg0 cg0Var = new cg0(getParentActivity());
                if (z != 0) {
                    cg0Var.setScaleX(0.833f);
                    cg0Var.setScaleY(0.833f);
                }
                cg0Var.setRoundRadius(nm.M(16.0f));
                cg0Var.getImageReceiver().d = intValue;
                cg0Var.g(f, sd0Var);
                mm3Var.addView(cg0Var, euh.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                ane.X(textView, yle.d5, getResourceProvider());
                textView.setText(faf.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, euh.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new yf(this, intValue, K, (byte) 9));
                K.r(linearLayout, euh.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -nm.M(4.0f));
        ShapeDrawable Z = yle.Z(nm.M(28.0f), getThemedColor(yle.X5));
        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), yle.q1(0.15f, -16777216));
        K.Z(Z);
        K.c0();
        cn5.r.a();
    }

    @Override
    public final void V(float f, int i) {
    }
}
