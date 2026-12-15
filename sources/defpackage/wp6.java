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
public final class wp6 extends isc implements kv7, nb4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public jkc G;
    public p15 H;
    public FrameLayout I;
    public yp6 J;
    public rm0 K;
    public tp6 L;
    public Integer M;
    public nm3 N;
    public n55[] O;
    public int P;
    public int Q;
    public int R;
    public f9d S;
    public boolean T;
    public sm5 U;
    public boolean V;
    public final g55 W;
    public final k55 X;
    public final k55 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final on0 F = new on0(0, this, f73.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final rp6 b0 = new rp6(this, (byte) 0);

    public wp6() {
        if (Build.VERSION.SDK_INT >= 31) {
            k55 k55Var = new k55(null);
            w41 w41Var = new w41(this, false);
            if (k55Var.c == null) {
                k55Var.c = new cj9(k55Var.b, w41Var);
            }
            this.X = k55Var;
            k55 k55Var2 = new k55(null);
            w41 w41Var2 = new w41(this, true);
            if (k55Var2.c == null) {
                k55Var2.c = new cj9(k55Var2.b, w41Var2);
            }
            this.Y = k55Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new g55();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        dz dzVar = new dz(this, (byte) 12);
        setBulletinDelegate(dzVar);
        e41.a(this.b, dzVar);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.b5));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override
    public final e b0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new jt7();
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
            return new wka(zu2.j("hasMainTabs", true));
        } else if (i == z) {
            nm3 nm3Var = new nm3(zu2.j("hasMainTabs", true));
            this.N = nm3Var;
            nm3Var.K3 = new t64(this);
            return nm3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", wkc.h(this.currentAccount).e());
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
        yp6 yp6Var = new yp6(context, this.resourceProvider);
        this.J = yp6Var;
        yp6Var.setClipChildren(false);
        this.J.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.J.setMaxWidth(bm.M(344.0f));
        n55[] n55VarArr = new n55[6];
        this.O = n55VarArr;
        n55VarArr[0] = n55.c(context, this.resourceProvider, m55.r, 2131748425);
        this.O[1] = n55.c(context, this.resourceProvider, m55.h, 2131747908);
        this.O[2] = n55.c(context, this.resourceProvider, m55.f, 2131748424);
        this.O[3] = n55.c(context, this.resourceProvider, m55.s, 2131745129);
        this.O[4] = n55.c(context, this.resourceProvider, m55.n, 2131748426);
        n55[] n55VarArr2 = this.O;
        rxb rxbVar = this.resourceProvider;
        int i = this.currentAccount;
        n55 n55Var = new n55(context);
        n55Var.a.setText(fi6.M0(2131748423, null));
        n55Var.b.setVisibility(8);
        TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(wkc.h(i).e()));
        ad0 ad0Var = new ad0(0, X1);
        mf0 mf0Var = new mf0(context);
        mf0Var.g(X1, ad0Var);
        mf0Var.setRoundRadius(bm.M(11.0f));
        n55Var.c = mf0Var;
        n55Var.addView(mf0Var, x2f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        n55Var.x = vxb.u0(vxb.Ll, rxbVar);
        n55Var.s = vxb.u0(vxb.Jl, rxbVar);
        n55Var.w = vxb.u0(vxb.Kl, rxbVar);
        n55Var.a();
        n55VarArr2[5] = n55Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final wp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                wp6 wp6Var = this.b;
                switch (b) {
                    case 0:
                        return wp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = wp6Var.a;
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null || !wp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((gsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof jt7) {
                                    jt7 jt7Var = (jt7) eVar;
                                    jt7Var.presentFragment(new iu7(new vl4(jt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                wp6Var.presentFragment(new iu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K = q06.K(wp6Var, view);
                        K.b(2131232109, fi6.M0(2131747994, null), new rp6(wp6Var, (byte) 5), false);
                        K.b(2131232093, fi6.M0(2131742993, null), new rp6(wp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K2 = q06.K(wp6Var, view);
                        K2.b(2131231778, fi6.M0(2131749211, null), new rp6(wp6Var, (byte) 3), false);
                        K2.b(2131232063, fi6.M0(2131749043, null), new rp6(wp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        wp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final wp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                wp6 wp6Var = this.b;
                switch (b) {
                    case 0:
                        return wp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = wp6Var.a;
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null || !wp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((gsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof jt7) {
                                    jt7 jt7Var = (jt7) eVar;
                                    jt7Var.presentFragment(new iu7(new vl4(jt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                wp6Var.presentFragment(new iu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K = q06.K(wp6Var, view);
                        K.b(2131232109, fi6.M0(2131747994, null), new rp6(wp6Var, (byte) 5), false);
                        K.b(2131232093, fi6.M0(2131742993, null), new rp6(wp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K2 = q06.K(wp6Var, view);
                        K2.b(2131231778, fi6.M0(2131749211, null), new rp6(wp6Var, (byte) 3), false);
                        K2.b(2131232063, fi6.M0(2131749043, null), new rp6(wp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        wp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final wp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                wp6 wp6Var = this.b;
                switch (b) {
                    case 0:
                        return wp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = wp6Var.a;
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null || !wp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((gsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof jt7) {
                                    jt7 jt7Var = (jt7) eVar;
                                    jt7Var.presentFragment(new iu7(new vl4(jt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                wp6Var.presentFragment(new iu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K = q06.K(wp6Var, view);
                        K.b(2131232109, fi6.M0(2131747994, null), new rp6(wp6Var, (byte) 5), false);
                        K.b(2131232093, fi6.M0(2131742993, null), new rp6(wp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K2 = q06.K(wp6Var, view);
                        K2.b(2131231778, fi6.M0(2131749211, null), new rp6(wp6Var, (byte) 3), false);
                        K2.b(2131232063, fi6.M0(2131749043, null), new rp6(wp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        wp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final wp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                wp6 wp6Var = this.b;
                switch (b) {
                    case 0:
                        return wp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = wp6Var.a;
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null || !wp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((gsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof jt7) {
                                    jt7 jt7Var = (jt7) eVar;
                                    jt7Var.presentFragment(new iu7(new vl4(jt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                wp6Var.presentFragment(new iu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K = q06.K(wp6Var, view);
                        K.b(2131232109, fi6.M0(2131747994, null), new rp6(wp6Var, (byte) 5), false);
                        K.b(2131232093, fi6.M0(2131742993, null), new rp6(wp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K2 = q06.K(wp6Var, view);
                        K2.b(2131231778, fi6.M0(2131749211, null), new rp6(wp6Var, (byte) 3), false);
                        K2.b(2131232063, fi6.M0(2131749043, null), new rp6(wp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        wp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final wp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                wp6 wp6Var = this.b;
                switch (b) {
                    case 0:
                        return wp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = wp6Var.a;
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null || !wp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((gsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof jt7) {
                                    jt7 jt7Var = (jt7) eVar;
                                    jt7Var.presentFragment(new iu7(new vl4(jt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                wp6Var.presentFragment(new iu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K = q06.K(wp6Var, view);
                        K.b(2131232109, fi6.M0(2131747994, null), new rp6(wp6Var, (byte) 5), false);
                        K.b(2131232093, fi6.M0(2131742993, null), new rp6(wp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (wp6Var.getParentActivity() == null || wp6Var.getParentActivity() == null) {
                            return false;
                        }
                        q06 K2 = q06.K(wp6Var, view);
                        K2.b(2131231778, fi6.M0(2131749211, null), new rp6(wp6Var, (byte) 3), false);
                        K2.b(2131232063, fi6.M0(2131749043, null), new rp6(wp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = vxb.Y(bm.M(28.0f), wp6Var.getThemedColor(vxb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        wp6Var.s0(view);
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
            n55 n55Var2 = this.O[i3];
            n55Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(n55Var2, true, false);
        }
        l0(false);
        v0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(vxb.X5);
        g55 g55Var = this.W;
        g55Var.a(themedColor);
        ysc yscVar = new ysc(this.b);
        b55 b55Var = this.X;
        if (b55Var == null) {
            b55Var = g55Var;
        }
        b55 b55Var2 = this.Y;
        if (b55Var2 == null) {
            b55Var2 = g55Var;
        }
        tm0 tm0Var = new tm0(b55Var, b55Var2, g55Var);
        q86 q86Var = this.b;
        tm0Var.h = yscVar;
        tm0Var.i = q86Var;
        tm0Var.k = true;
        rm0 c = tm0Var.c(this.J, g4e.g(this.resourceProvider), false);
        this.K = c;
        c.s(bm.M(28.0f));
        this.K.r(bm.M(7.666f));
        this.J.setBackground(this.K);
        tm0 tm0Var2 = new tm0(g55Var, g55Var, g55Var);
        q86 q86Var2 = this.b;
        tm0Var2.h = yscVar;
        tm0Var2.i = q86Var2;
        this.L = new View(context);
        an0 an0Var = new an0(tm0Var2.c(this.L, null, false));
        an0Var.b(bm.M(60.0f), true);
        this.L.setBackground(an0Var);
        this.b.addView(this.L, x2f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new f20((byte) 1));
        this.I.addView(this.J, x2f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, x2f.e(-1, -2, 80));
        p15 p15Var = new p15(context, (byte) 1);
        this.H = p15Var;
        this.b.addView(p15Var, x2f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        p15 p15Var2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        jkc jkcVar = new jkc(parentActivity, p15Var2);
        this.G = jkcVar;
        jkcVar.updateAppUpdateViews(this.currentAccount, false);
        n0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n55 n55Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != ov7.L4 && i != 2) {
            if (i == ov7.W4) {
                jkc jkcVar = this.G;
                if (jkcVar != null) {
                    jkcVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == ov7.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = doa.f1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ov7.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = doa.f1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ov7.Z1) {
                jkc jkcVar2 = this.G;
                if (jkcVar2 != null) {
                    jkcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == ov7.V4) {
                jkc jkcVar3 = this.G;
                if (jkcVar3 != null && (launchActivity = LaunchActivity.I1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    jkcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == ov7.y4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    gsc gscVar = (gsc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && gscVar != null) {
                        gscVar.a.clearViews();
                    }
                }
                return;
            } else if (i == ov7.l0) {
                n55[] n55VarArr = this.O;
                if (n55VarArr != null && (n55Var = n55VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = ij7.s1(i5).X1(Long.valueOf(wkc.h(i5).e()));
                    n55Var.c.g(X1, new ad0(0, X1));
                    return;
                }
                return;
            } else if (i == ov7.U5) {
                h0();
                return;
            } else if (i != ov7.T3 && i != ov7.k5 && i != ov7.T5) {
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
        k55 k55Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (k55Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            g0();
            a55 f = j45.f();
            if (!f.a) {
                k55Var = null;
            } else if (!f.b || i < 33) {
                k55Var = this.Y;
            }
            if (k55Var != null) {
                k55Var.m(measuredWidth, measuredHeight);
                k55Var.c.a();
            }
        }
    }

    public final void f0() {
        float f;
        int themedColor = getThemedColor(vxb.U6);
        int themedColor2 = getThemedColor(vxb.X5);
        hsc hscVar = this.c;
        if (hscVar != null) {
            f = hscVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(hp2.f(f, themedColor, themedColor2));
        tp6 tp6Var = this.L;
        if (tp6Var != null) {
            tp6Var.invalidate();
        }
        rm0 rm0Var = this.K;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        e0();
        tp6 tp6Var2 = this.L;
        if (tp6Var2 != null) {
            tp6Var2.invalidate();
        }
        yp6 yp6Var = this.J;
        if (yp6Var != null) {
            yp6Var.invalidate();
        }
        n55[] n55VarArr = this.O;
        if (n55VarArr != null) {
            for (n55 n55Var : n55VarArr) {
                n55Var.g();
            }
        }
    }

    public final void g0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            p15 p15Var = this.H;
            if (p15Var != null && p15Var.a()) {
                i = bm.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - bm.M(8.0f)) - bm.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((gsc) sparseArray.valueAt(i2)).a;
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
    public final hw3 getEdgeToEdgeSupportMode() {
        return hw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        n55 n55Var;
        if (this.J != null && (n55Var = this.O[2]) != null) {
            if (this.w) {
                n55Var.e(null, true, false);
                return;
            }
            boolean w = by2.w();
            if (w) {
                ij7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (wkc.h(this.currentAccount).V && !w && ij7.f1().getBoolean("askAboutContacts2", true)) {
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
        hsc hscVar;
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
        if (objArr != null && this.fragmentView != null && (hscVar = this.c) != null && (hscVar.I || hscVar.r())) {
            this.y = true;
            return;
        }
        this.w = F3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            gsc gscVar = (gsc) sparseArray.get(0);
            gsc gscVar2 = (gsc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (gscVar != null) {
                sparseArray.put(1, gscVar);
            }
            if (gscVar2 != null) {
                sparseArray.put(0, gscVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            hsc hscVar2 = this.c;
            if (hscVar2 != null && this.fragmentView != null && ((currentPosition = hscVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                hsc hscVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                hscVar3.setPosition(i);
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
        hsc hscVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (hscVar = this.c) != null) {
            if (!hscVar.I && !hscVar.r() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            c0(i);
                            zArr[i] = false;
                        } else if (z) {
                            bm.f3(new rp6(this, (byte) 8));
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
        hsc hscVar = this.c;
        if (hscVar != null && this.L != null) {
            float a = 1.0f - c4f.a(Math.abs(3.0f - hscVar.getPositionAnimated()), 0.0f, 1.0f);
            float U1 = (1.0f - ((1.0f - bm.U1(0.0f, 1.0f, bm.S0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(U1);
            this.L.setTranslationY(a * bm.M(48.0f));
            tp6 tp6Var = this.L;
            if (U1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            tp6Var.setVisibility(i);
        }
    }

    public final void l0(boolean z) {
        yp6 yp6Var = this.J;
        if (yp6Var != null) {
            yp6Var.j(this.O[1], this.w, z);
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
        yp6 yp6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        yp6Var.setClickable(z);
        yp6 yp6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        yp6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        yp6 yp6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        yp6Var3.setVisibility(i2);
    }

    public final void n0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = wl7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(fi6.E(i, ','), false, z);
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
        f9d f9dVar = new f9d(ov7.f(this.currentAccount), this);
        f9dVar.b(ov7.a2);
        f9dVar.b(ov7.Z1);
        f9dVar.b(ov7.b2);
        f9dVar.b(ov7.L4);
        f9dVar.b(2);
        f9dVar.b(ov7.l0);
        f9dVar.b(ov7.U5);
        f9dVar.b(ov7.T3);
        f9dVar.b(ov7.k5);
        f9dVar.b(ov7.T5);
        f9dVar.c(ov7.V4);
        f9dVar.c(ov7.W4);
        f9dVar.c(ov7.y4);
        this.S = f9dVar;
        i0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        e41.h(this.b);
        f9d f9dVar = this.S;
        if (f9dVar != null) {
            f9dVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        sm5 sm5Var = this.U;
        if (sm5Var != null) {
            sm5Var.f(true);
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
        if (this.U == null && um5.r.c()) {
            bm.g3(new rp6(this, (byte) 9), 1500L);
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
            zf4.g(e, true);
        }
    }

    public final void p0(int i, q06 q06Var) {
        if (this.currentAccount != i) {
            q06Var.v();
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
            if (!wkc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!wkc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new io6(num.intValue()));
        } else if (!wkc.n()) {
            showDialog(new za6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void r0() {
        wkc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        ov7.f(this.currentAccount).k(ov7.T5, new Object[0]);
    }

    public final void s0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (wkc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new rf6((byte) 2));
        q06 K = q06.K(this, view);
        if (wkc.c() < 4) {
            K.b(2131232054, fi6.M0(2131754477, null), new rp6(this, (byte) 2), false);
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
                int i4 = vxb.c6;
                Drawable V = vxb.V(getThemedColor(i4), i, i);
                tyb M = xyb.M(i4);
                rxb resourceProvider = getResourceProvider();
                linearLayout.setBackground(V);
                xyb.j(linearLayout, V, null, M, resourceProvider);
                TLRPC.User f = wkc.h(intValue).f();
                ad0 ad0Var = new ad0((rxb) null);
                ad0Var.q(f);
                zl3 zl3Var = new zl3(this, getParentActivity(), z);
                linearLayout.addView(zl3Var, x2f.t(34, 34, 16, 12, 0, 0, 0));
                mf0 mf0Var = new mf0(getParentActivity());
                if (z != 0) {
                    mf0Var.setScaleX(0.833f);
                    mf0Var.setScaleY(0.833f);
                }
                mf0Var.setRoundRadius(bm.M(16.0f));
                mf0Var.getImageReceiver().d = intValue;
                mf0Var.g(f, ad0Var);
                zl3Var.addView(mf0Var, x2f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                xyb.X(textView, vxb.d5, getResourceProvider());
                textView.setText(klc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, x2f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue(this, intValue, K, (byte) 9));
                K.r(linearLayout, x2f.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -bm.M(4.0f));
        ShapeDrawable Y = vxb.Y(bm.M(28.0f), getThemedColor(vxb.X5));
        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
        K.Z(Y);
        K.c0();
        um5.r.a();
    }

    public final boolean t0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp6.t0(android.view.View):boolean");
    }

    public final nm3 u0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        nm3 nm3Var = new nm3(bundle);
        this.N = nm3Var;
        nm3Var.K3 = new t64(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new gsc(nm3Var));
        return this.N;
    }

    public final void v0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            n55[] n55VarArr = this.O;
            if (i2 < n55VarArr.length) {
                n55 n55Var = n55VarArr[i2];
                if (o0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n55Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            m0();
            k0();
        }
    }

    public final void w0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(o0(i) - f));
            n55 n55Var = this.O[i];
            n55Var.K = max;
            n55Var.J = z;
            n55Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void F(float f, int i) {
    }
}
