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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class yp6 extends qsc implements nv7, pb4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public qkc G;
    public r15 H;
    public FrameLayout I;
    public aq6 J;
    public rm0 K;
    public vp6 L;
    public Integer M;
    public om3 N;
    public p55[] O;
    public int P;
    public int Q;
    public int R;
    public o9d S;
    public boolean T;
    public um5 U;
    public boolean V;
    public final i55 W;
    public final m55 X;
    public final m55 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final on0 F = new on0(0, this, f73.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final tp6 b0 = new tp6(this, (byte) 0);

    public yp6() {
        if (Build.VERSION.SDK_INT >= 31) {
            m55 m55Var = new m55(null);
            w41 w41Var = new w41(this, false);
            if (m55Var.c == null) {
                m55Var.c = new fj9(m55Var.b, w41Var);
            }
            this.X = m55Var;
            m55 m55Var2 = new m55(null);
            w41 w41Var2 = new w41(this, true);
            if (m55Var2.c == null) {
                m55Var2.c = new fj9(m55Var2.b, w41Var2);
            }
            this.Y = m55Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new i55();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        dz dzVar = new dz(this, (byte) 12);
        setBulletinDelegate(dzVar);
        e41.a(this.b, dzVar);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.b5));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    @Override
    public final e b0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new mt7();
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
                return new wa1(bundle2);
            }
            return new zka(zu2.j("hasMainTabs", true));
        } else if (i == z) {
            om3 om3Var = new om3(zu2.j("hasMainTabs", true));
            this.N = om3Var;
            om3Var.K3 = new v64(this);
            return om3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", dlc.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    @Override
    public final boolean canBeginSlide() {
        e d0 = d0();
        if (d0 != null && d0.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        super.createView(context);
        aq6 aq6Var = new aq6(context, this.resourceProvider);
        this.J = aq6Var;
        aq6Var.setClipChildren(false);
        this.J.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.J.setMaxWidth(bm.M(344.0f));
        p55[] p55VarArr = new p55[6];
        this.O = p55VarArr;
        p55VarArr[0] = p55.c(context, this.resourceProvider, o55.r, 2131748425);
        this.O[1] = p55.c(context, this.resourceProvider, o55.h, 2131747908);
        this.O[2] = p55.c(context, this.resourceProvider, o55.f, 2131748424);
        this.O[3] = p55.c(context, this.resourceProvider, o55.s, 2131745129);
        this.O[4] = p55.c(context, this.resourceProvider, o55.n, 2131748426);
        p55[] p55VarArr2 = this.O;
        yxb yxbVar = this.resourceProvider;
        int i = this.currentAccount;
        p55 p55Var = new p55(context);
        p55Var.a.setText(hi6.M0(2131748423, null));
        p55Var.b.setVisibility(8);
        TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(dlc.h(i).e()));
        ad0 ad0Var = new ad0(0, X1);
        mf0 mf0Var = new mf0(context);
        mf0Var.g(X1, ad0Var);
        mf0Var.setRoundRadius(bm.M(11.0f));
        p55Var.c = mf0Var;
        p55Var.addView(mf0Var, h3f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        p55Var.x = cyb.u0(cyb.Ll, yxbVar);
        p55Var.s = cyb.u0(cyb.Jl, yxbVar);
        p55Var.w = cyb.u0(cyb.Kl, yxbVar);
        p55Var.a();
        p55VarArr2[5] = p55Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yp6 yp6Var = this.b;
                switch (b) {
                    case 0:
                        return yp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = yp6Var.a;
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null || !yp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((osc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof mt7) {
                                    mt7 mt7Var = (mt7) eVar;
                                    mt7Var.presentFragment(new lu7(new xl4(mt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yp6Var.presentFragment(new lu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K = s06.K(yp6Var, view);
                        K.b(2131232109, hi6.M0(2131747994, null), new tp6(yp6Var, (byte) 5), false);
                        K.b(2131232093, hi6.M0(2131742993, null), new tp6(yp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K2 = s06.K(yp6Var, view);
                        K2.b(2131231778, hi6.M0(2131749211, null), new tp6(yp6Var, (byte) 3), false);
                        K2.b(2131232063, hi6.M0(2131749043, null), new tp6(yp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        yp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yp6 yp6Var = this.b;
                switch (b) {
                    case 0:
                        return yp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = yp6Var.a;
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null || !yp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((osc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof mt7) {
                                    mt7 mt7Var = (mt7) eVar;
                                    mt7Var.presentFragment(new lu7(new xl4(mt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yp6Var.presentFragment(new lu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K = s06.K(yp6Var, view);
                        K.b(2131232109, hi6.M0(2131747994, null), new tp6(yp6Var, (byte) 5), false);
                        K.b(2131232093, hi6.M0(2131742993, null), new tp6(yp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K2 = s06.K(yp6Var, view);
                        K2.b(2131231778, hi6.M0(2131749211, null), new tp6(yp6Var, (byte) 3), false);
                        K2.b(2131232063, hi6.M0(2131749043, null), new tp6(yp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        yp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yp6 yp6Var = this.b;
                switch (b) {
                    case 0:
                        return yp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = yp6Var.a;
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null || !yp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((osc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof mt7) {
                                    mt7 mt7Var = (mt7) eVar;
                                    mt7Var.presentFragment(new lu7(new xl4(mt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yp6Var.presentFragment(new lu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K = s06.K(yp6Var, view);
                        K.b(2131232109, hi6.M0(2131747994, null), new tp6(yp6Var, (byte) 5), false);
                        K.b(2131232093, hi6.M0(2131742993, null), new tp6(yp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K2 = s06.K(yp6Var, view);
                        K2.b(2131231778, hi6.M0(2131749211, null), new tp6(yp6Var, (byte) 3), false);
                        K2.b(2131232063, hi6.M0(2131749043, null), new tp6(yp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        yp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yp6 yp6Var = this.b;
                switch (b) {
                    case 0:
                        return yp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = yp6Var.a;
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null || !yp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((osc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof mt7) {
                                    mt7 mt7Var = (mt7) eVar;
                                    mt7Var.presentFragment(new lu7(new xl4(mt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yp6Var.presentFragment(new lu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K = s06.K(yp6Var, view);
                        K.b(2131232109, hi6.M0(2131747994, null), new tp6(yp6Var, (byte) 5), false);
                        K.b(2131232093, hi6.M0(2131742993, null), new tp6(yp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K2 = s06.K(yp6Var, view);
                        K2.b(2131231778, hi6.M0(2131749211, null), new tp6(yp6Var, (byte) 3), false);
                        K2.b(2131232063, hi6.M0(2131749043, null), new tp6(yp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        yp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final yp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                yp6 yp6Var = this.b;
                switch (b) {
                    case 0:
                        return yp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = yp6Var.a;
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null || !yp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((osc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof mt7) {
                                    mt7 mt7Var = (mt7) eVar;
                                    mt7Var.presentFragment(new lu7(new xl4(mt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                yp6Var.presentFragment(new lu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K = s06.K(yp6Var, view);
                        K.b(2131232109, hi6.M0(2131747994, null), new tp6(yp6Var, (byte) 5), false);
                        K.b(2131232093, hi6.M0(2131742993, null), new tp6(yp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (yp6Var.getParentActivity() == null || yp6Var.getParentActivity() == null) {
                            return false;
                        }
                        s06 K2 = s06.K(yp6Var, view);
                        K2.b(2131231778, hi6.M0(2131749211, null), new tp6(yp6Var, (byte) 3), false);
                        K2.b(2131232063, hi6.M0(2131749043, null), new tp6(yp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = cyb.Y(bm.M(28.0f), yp6Var.getThemedColor(cyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        yp6Var.s0(view);
                        return true;
                }
            }
        });
        this.J.Q.add(this.O[0]);
        this.J.Q.add(this.O[1]);
        this.J.Q.add(this.O[2]);
        this.J.Q.add(this.O[4]);
        this.J.Q.add(this.O[5]);
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = c0[i2];
            p55 p55Var2 = this.O[i3];
            p55Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(p55Var2, true, false);
        }
        l0(false);
        v0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(cyb.X5);
        i55 i55Var = this.W;
        i55Var.a(themedColor);
        gtc gtcVar = new gtc(this.b);
        d55 d55Var = this.X;
        if (d55Var == null) {
            d55Var = i55Var;
        }
        d55 d55Var2 = this.Y;
        if (d55Var2 == null) {
            d55Var2 = i55Var;
        }
        tm0 tm0Var = new tm0(d55Var, d55Var2, i55Var);
        s86 s86Var = this.b;
        tm0Var.h = gtcVar;
        tm0Var.i = s86Var;
        tm0Var.k = true;
        rm0 c = tm0Var.c(this.J, q4e.g(this.resourceProvider), false);
        this.K = c;
        c.s(bm.M(28.0f));
        this.K.r(bm.M(7.666f));
        this.J.setBackground(this.K);
        tm0 tm0Var2 = new tm0(i55Var, i55Var, i55Var);
        s86 s86Var2 = this.b;
        tm0Var2.h = gtcVar;
        tm0Var2.i = s86Var2;
        this.L = new View(context);
        an0 an0Var = new an0(tm0Var2.c(this.L, null, false));
        an0Var.b(bm.M(60.0f), true);
        this.L.setBackground(an0Var);
        this.b.addView(this.L, h3f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new f20((byte) 1));
        this.I.addView(this.J, h3f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, h3f.e(-1, -2, 80));
        r15 r15Var = new r15(context, (byte) 1);
        this.H = r15Var;
        this.b.addView(r15Var, h3f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        r15 r15Var2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        qkc qkcVar = new qkc(parentActivity, r15Var2);
        this.G = qkcVar;
        qkcVar.updateAppUpdateViews(this.currentAccount, false);
        n0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        p55 p55Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != rv7.L4 && i != 2) {
            if (i == rv7.W4) {
                qkc qkcVar = this.G;
                if (qkcVar != null) {
                    qkcVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == rv7.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = goa.f1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == rv7.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = goa.f1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == rv7.Z1) {
                qkc qkcVar2 = this.G;
                if (qkcVar2 != null) {
                    qkcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == rv7.V4) {
                qkc qkcVar3 = this.G;
                if (qkcVar3 != null && (launchActivity = LaunchActivity.I1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    qkcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == rv7.y4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    osc oscVar = (osc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && oscVar != null) {
                        oscVar.a.clearViews();
                    }
                }
                return;
            } else if (i == rv7.l0) {
                p55[] p55VarArr = this.O;
                if (p55VarArr != null && (p55Var = p55VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = lj7.s1(i5).X1(Long.valueOf(dlc.h(i5).e()));
                    p55Var.c.g(X1, new ad0(0, X1));
                    return;
                }
                return;
            } else if (i == rv7.U5) {
                h0();
                return;
            } else if (i != rv7.T3 && i != rv7.k5 && i != rv7.T5) {
                return;
            } else {
                i0();
                return;
            }
        }
        View view = this.fragmentView;
        n0((view == null || !view.isAttachedToWindow()) ? false : false);
    }

    public final void e0() {
        m55 m55Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (m55Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            g0();
            c55 f = l45.f();
            if (!f.a) {
                m55Var = null;
            } else if (!f.b || i < 33) {
                m55Var = this.Y;
            }
            if (m55Var != null) {
                m55Var.m(measuredWidth, measuredHeight);
                m55Var.c.a();
            }
        }
    }

    public final void f0() {
        float f;
        int themedColor = getThemedColor(cyb.U6);
        int themedColor2 = getThemedColor(cyb.X5);
        psc pscVar = this.c;
        if (pscVar != null) {
            f = pscVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(hp2.f(f, themedColor, themedColor2));
        vp6 vp6Var = this.L;
        if (vp6Var != null) {
            vp6Var.invalidate();
        }
        rm0 rm0Var = this.K;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        e0();
        vp6 vp6Var2 = this.L;
        if (vp6Var2 != null) {
            vp6Var2.invalidate();
        }
        aq6 aq6Var = this.J;
        if (aq6Var != null) {
            aq6Var.invalidate();
        }
        p55[] p55VarArr = this.O;
        if (p55VarArr != null) {
            for (p55 p55Var : p55VarArr) {
                p55Var.g();
            }
        }
    }

    public final void g0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            r15 r15Var = this.H;
            if (r15Var != null && r15Var.a()) {
                i = bm.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - bm.M(8.0f)) - bm.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((osc) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.a0;
                        rectF.set(0.0f, height2 - bm.M(1.0f), view.getWidth(), bm.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.b0);
                    }
                }
            }
        }
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e d0 = d0();
        if (d0 != null) {
            return d0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override
    public final jw3 getEdgeToEdgeSupportMode() {
        return jw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        p55 p55Var;
        if (this.J != null && (p55Var = this.O[2]) != null) {
            if (this.w) {
                p55Var.e(null, true, false);
                return;
            }
            boolean w = by2.w();
            if (w) {
                lj7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (dlc.h(this.currentAccount).V && !w && lj7.f1().getBoolean("askAboutContacts2", true)) {
                this.O[2].e("!", true, true);
            } else {
                this.O[2].e(null, true, true);
            }
        }
    }

    public final void i0() {
        Object[] objArr;
        Object[] objArr2;
        int currentPosition;
        int i;
        psc pscVar;
        boolean F3 = getMessagesController().F3();
        boolean w = getMessagesController().w();
        if (F3 != this.w) {
            objArr = 1;
        } else {
            objArr = null;
        }
        if (w != this.x) {
            objArr2 = 1;
        } else {
            objArr2 = null;
        }
        if ((objArr == null && objArr2 == null) || this.T) {
            return;
        }
        if (objArr != null && this.fragmentView != null && (pscVar = this.c) != null && (pscVar.I || pscVar.r())) {
            this.y = true;
            return;
        }
        this.w = F3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            osc oscVar = (osc) sparseArray.get(0);
            osc oscVar2 = (osc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (oscVar != null) {
                sparseArray.put(1, oscVar);
            }
            if (oscVar2 != null) {
                sparseArray.put(0, oscVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            psc pscVar2 = this.c;
            if (pscVar2 != null && this.fragmentView != null && ((currentPosition = pscVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                psc pscVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                pscVar3.setPosition(i);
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
        if (view != null && this.J != null) {
            l0(view.isAttachedToWindow());
            h0();
            if (objArr != null) {
                v0(this.c.getCurrentPosition(), false);
            }
        }
        j0(false);
    }

    public final void j0(boolean z) {
        psc pscVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (pscVar = this.c) != null) {
            if (!pscVar.I && !pscVar.r() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            c0(i);
                            zArr[i] = false;
                        } else if (z) {
                            bm.f3(new tp6(this, (byte) 8));
                        } else {
                            this.c.E(this.w ? 1 : 0);
                            v0(this.w ? 1 : 0, true);
                        }
                    }
                }
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                c0(i2);
                zArr[i2] = false;
            }
        }
    }

    public final void k0() {
        int i;
        psc pscVar = this.c;
        if (pscVar != null && this.L != null) {
            float a = 1.0f - m4f.a(Math.abs(3.0f - pscVar.getPositionAnimated()), 0.0f, 1.0f);
            float U1 = (1.0f - ((1.0f - bm.U1(0.0f, 1.0f, bm.S0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(U1);
            this.L.setTranslationY(a * bm.M(48.0f));
            vp6 vp6Var = this.L;
            if (U1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            vp6Var.setVisibility(i);
        }
    }

    public final void l0(boolean z) {
        aq6 aq6Var = this.J;
        if (aq6Var != null) {
            aq6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void m0() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.H.a()) {
            i = bm.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.F.e;
        this.I.setTranslationY(bm.X1(f, bm.M(40.0f) + i3, i3));
        aq6 aq6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        aq6Var.setClickable(z);
        aq6 aq6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        aq6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        aq6 aq6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        aq6Var3.setVisibility(i2);
    }

    public final void n0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = zl7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(hi6.E(i, ','), false, z);
            return;
        }
        this.O[0].e(null, false, z);
    }

    public final int o0(int i) {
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
        e d0 = d0();
        if (d0 != null) {
            d0.onBeginSlide();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        o9d o9dVar = new o9d(rv7.f(this.currentAccount), this);
        o9dVar.b(rv7.a2);
        o9dVar.b(rv7.Z1);
        o9dVar.b(rv7.b2);
        o9dVar.b(rv7.L4);
        o9dVar.b(2);
        o9dVar.b(rv7.l0);
        o9dVar.b(rv7.U5);
        o9dVar.b(rv7.T3);
        o9dVar.b(rv7.k5);
        o9dVar.b(rv7.T5);
        o9dVar.c(rv7.V4);
        o9dVar.c(rv7.W4);
        o9dVar.c(rv7.y4);
        this.S = o9dVar;
        i0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        e41.h(this.b);
        o9d o9dVar = this.S;
        if (o9dVar != null) {
            o9dVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        um5 um5Var = this.U;
        if (um5Var != null) {
            um5Var.f(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        f0();
        h0();
        n0(true);
        i0();
        j0(false);
        if (this.V) {
            return;
        }
        if (this.U == null && wm5.r.c()) {
            bm.g3(new tp6(this, (byte) 9), 1500L);
        }
        this.V = true;
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        e d0 = d0();
        if (d0 != null) {
            d0.onSlideProgress(z, f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void p0(int i, s06 s06Var) {
        if (this.currentAccount != i) {
            s06Var.v();
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e d0 = d0();
        if (d0 != null) {
            d0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!dlc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!dlc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new ko6(num.intValue()));
        } else if (!dlc.n()) {
            showDialog(new bb6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void r0() {
        dlc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        rv7.f(this.currentAccount).k(rv7.T5, new Object[0]);
    }

    public final void s0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (dlc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new tf6((byte) 2));
        s06 K = s06.K(this, view);
        if (dlc.c() < 4) {
            K.b(2131232054, hi6.M0(2131754477, null), new tp6(this, (byte) 2), false);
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
                int i4 = cyb.c6;
                Drawable V = cyb.V(getThemedColor(i4), i, i);
                azb M = ezb.M(i4);
                yxb resourceProvider = getResourceProvider();
                linearLayout.setBackground(V);
                ezb.j(linearLayout, V, null, M, resourceProvider);
                TLRPC.User f = dlc.h(intValue).f();
                ad0 ad0Var = new ad0((yxb) null);
                ad0Var.q(f);
                am3 am3Var = new am3(this, getParentActivity(), z);
                linearLayout.addView(am3Var, h3f.t(34, 34, 16, 12, 0, 0, 0));
                mf0 mf0Var = new mf0(getParentActivity());
                if (z != 0) {
                    mf0Var.setScaleX(0.833f);
                    mf0Var.setScaleY(0.833f);
                }
                mf0Var.setRoundRadius(bm.M(16.0f));
                mf0Var.getImageReceiver().d = intValue;
                mf0Var.g(f, ad0Var);
                am3Var.addView(mf0Var, h3f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                ezb.X(textView, cyb.d5, getResourceProvider());
                textView.setText(rlc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, h3f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue(this, intValue, K, (byte) 9));
                K.r(linearLayout, h3f.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -bm.M(4.0f));
        ShapeDrawable Y = cyb.Y(bm.M(28.0f), getThemedColor(cyb.X5));
        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), cyb.p1(0.15f, -16777216));
        K.Z(Y);
        K.c0();
        wm5.r.a();
    }

    public final boolean t0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp6.t0(android.view.View):boolean");
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (i == 0) {
            m0();
            k0();
        }
    }

    public final om3 u0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        om3 om3Var = new om3(bundle);
        this.N = om3Var;
        om3Var.K3 = new v64(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new osc(om3Var));
        return this.N;
    }

    public final void v0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            p55[] p55VarArr = this.O;
            if (i2 < p55VarArr.length) {
                p55 p55Var = p55VarArr[i2];
                if (o0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p55Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void w0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(o0(i) - f));
            p55 p55Var = this.O[i];
            p55Var.K = max;
            p55Var.J = z;
            p55Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void E(float f, int i) {
    }
}
