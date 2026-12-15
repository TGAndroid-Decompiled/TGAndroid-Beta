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
public final class zp6 extends ssc implements ov7, qb4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public skc G;
    public s15 H;
    public FrameLayout I;
    public bq6 J;
    public rm0 K;
    public wp6 L;
    public Integer M;
    public om3 N;
    public q55[] O;
    public int P;
    public int Q;
    public int R;
    public q9d S;
    public boolean T;
    public vm5 U;
    public boolean V;
    public final j55 W;
    public final n55 X;
    public final n55 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final on0 F = new on0(0, this, f73.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final up6 b0 = new up6(this, (byte) 0);

    public zp6() {
        if (Build.VERSION.SDK_INT >= 31) {
            n55 n55Var = new n55(null);
            w41 w41Var = new w41(this, false);
            if (n55Var.c == null) {
                n55Var.c = new gj9(n55Var.b, w41Var);
            }
            this.X = n55Var;
            n55 n55Var2 = new n55(null);
            w41 w41Var2 = new w41(this, true);
            if (n55Var2.c == null) {
                n55Var2.c = new gj9(n55Var2.b, w41Var2);
            }
            this.Y = n55Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new j55();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        dz dzVar = new dz(this, (byte) 12);
        setBulletinDelegate(dzVar);
        e41.a(this.b, dzVar);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.b5));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override
    public final e b0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new nt7();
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
            return new ala(zu2.j("hasMainTabs", true));
        } else if (i == z) {
            om3 om3Var = new om3(zu2.j("hasMainTabs", true));
            this.N = om3Var;
            om3Var.K3 = new w64(this);
            return om3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", glc.h(this.currentAccount).e());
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
        bq6 bq6Var = new bq6(context, this.resourceProvider);
        this.J = bq6Var;
        bq6Var.setClipChildren(false);
        this.J.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.J.setMaxWidth(bm.M(344.0f));
        q55[] q55VarArr = new q55[6];
        this.O = q55VarArr;
        q55VarArr[0] = q55.c(context, this.resourceProvider, p55.r, 2131748425);
        this.O[1] = q55.c(context, this.resourceProvider, p55.h, 2131747908);
        this.O[2] = q55.c(context, this.resourceProvider, p55.f, 2131748424);
        this.O[3] = q55.c(context, this.resourceProvider, p55.s, 2131745129);
        this.O[4] = q55.c(context, this.resourceProvider, p55.n, 2131748426);
        q55[] q55VarArr2 = this.O;
        ayb aybVar = this.resourceProvider;
        int i = this.currentAccount;
        q55 q55Var = new q55(context);
        q55Var.a.setText(ii6.M0(2131748423, null));
        q55Var.b.setVisibility(8);
        TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(glc.h(i).e()));
        ad0 ad0Var = new ad0(0, X1);
        mf0 mf0Var = new mf0(context);
        mf0Var.g(X1, ad0Var);
        mf0Var.setRoundRadius(bm.M(11.0f));
        q55Var.c = mf0Var;
        q55Var.addView(mf0Var, j3f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        q55Var.x = eyb.u0(eyb.Ll, aybVar);
        q55Var.s = eyb.u0(eyb.Jl, aybVar);
        q55Var.w = eyb.u0(eyb.Kl, aybVar);
        q55Var.a();
        q55VarArr2[5] = q55Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final zp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                zp6 zp6Var = this.b;
                switch (b) {
                    case 0:
                        return zp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = zp6Var.a;
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null || !zp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof nt7) {
                                    nt7 nt7Var = (nt7) eVar;
                                    nt7Var.presentFragment(new mu7(new yl4(nt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                zp6Var.presentFragment(new mu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K = t06.K(zp6Var, view);
                        K.b(2131232109, ii6.M0(2131747994, null), new up6(zp6Var, (byte) 5), false);
                        K.b(2131232093, ii6.M0(2131742993, null), new up6(zp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K2 = t06.K(zp6Var, view);
                        K2.b(2131231778, ii6.M0(2131749211, null), new up6(zp6Var, (byte) 3), false);
                        K2.b(2131232063, ii6.M0(2131749043, null), new up6(zp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        zp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final zp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                zp6 zp6Var = this.b;
                switch (b) {
                    case 0:
                        return zp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = zp6Var.a;
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null || !zp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof nt7) {
                                    nt7 nt7Var = (nt7) eVar;
                                    nt7Var.presentFragment(new mu7(new yl4(nt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                zp6Var.presentFragment(new mu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K = t06.K(zp6Var, view);
                        K.b(2131232109, ii6.M0(2131747994, null), new up6(zp6Var, (byte) 5), false);
                        K.b(2131232093, ii6.M0(2131742993, null), new up6(zp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K2 = t06.K(zp6Var, view);
                        K2.b(2131231778, ii6.M0(2131749211, null), new up6(zp6Var, (byte) 3), false);
                        K2.b(2131232063, ii6.M0(2131749043, null), new up6(zp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        zp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final zp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                zp6 zp6Var = this.b;
                switch (b) {
                    case 0:
                        return zp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = zp6Var.a;
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null || !zp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof nt7) {
                                    nt7 nt7Var = (nt7) eVar;
                                    nt7Var.presentFragment(new mu7(new yl4(nt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                zp6Var.presentFragment(new mu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K = t06.K(zp6Var, view);
                        K.b(2131232109, ii6.M0(2131747994, null), new up6(zp6Var, (byte) 5), false);
                        K.b(2131232093, ii6.M0(2131742993, null), new up6(zp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K2 = t06.K(zp6Var, view);
                        K2.b(2131231778, ii6.M0(2131749211, null), new up6(zp6Var, (byte) 3), false);
                        K2.b(2131232063, ii6.M0(2131749043, null), new up6(zp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        zp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final zp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                zp6 zp6Var = this.b;
                switch (b) {
                    case 0:
                        return zp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = zp6Var.a;
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null || !zp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof nt7) {
                                    nt7 nt7Var = (nt7) eVar;
                                    nt7Var.presentFragment(new mu7(new yl4(nt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                zp6Var.presentFragment(new mu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K = t06.K(zp6Var, view);
                        K.b(2131232109, ii6.M0(2131747994, null), new up6(zp6Var, (byte) 5), false);
                        K.b(2131232093, ii6.M0(2131742993, null), new up6(zp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K2 = t06.K(zp6Var, view);
                        K2.b(2131231778, ii6.M0(2131749211, null), new up6(zp6Var, (byte) 3), false);
                        K2.b(2131232063, ii6.M0(2131749043, null), new up6(zp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        zp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final zp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                zp6 zp6Var = this.b;
                switch (b) {
                    case 0:
                        return zp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = zp6Var.a;
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null || !zp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qsc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof nt7) {
                                    nt7 nt7Var = (nt7) eVar;
                                    nt7Var.presentFragment(new mu7(new yl4(nt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                zp6Var.presentFragment(new mu7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K = t06.K(zp6Var, view);
                        K.b(2131232109, ii6.M0(2131747994, null), new up6(zp6Var, (byte) 5), false);
                        K.b(2131232093, ii6.M0(2131742993, null), new up6(zp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (zp6Var.getParentActivity() == null || zp6Var.getParentActivity() == null) {
                            return false;
                        }
                        t06 K2 = t06.K(zp6Var, view);
                        K2.b(2131231778, ii6.M0(2131749211, null), new up6(zp6Var, (byte) 3), false);
                        K2.b(2131232063, ii6.M0(2131749043, null), new up6(zp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = eyb.Y(bm.M(28.0f), zp6Var.getThemedColor(eyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        zp6Var.s0(view);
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
            q55 q55Var2 = this.O[i3];
            q55Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(q55Var2, true, false);
        }
        l0(false);
        v0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(eyb.X5);
        j55 j55Var = this.W;
        j55Var.a(themedColor);
        itc itcVar = new itc(this.b);
        e55 e55Var = this.X;
        if (e55Var == null) {
            e55Var = j55Var;
        }
        e55 e55Var2 = this.Y;
        if (e55Var2 == null) {
            e55Var2 = j55Var;
        }
        tm0 tm0Var = new tm0(e55Var, e55Var2, j55Var);
        t86 t86Var = this.b;
        tm0Var.h = itcVar;
        tm0Var.i = t86Var;
        tm0Var.k = true;
        rm0 c = tm0Var.c(this.J, s4e.g(this.resourceProvider), false);
        this.K = c;
        c.s(bm.M(28.0f));
        this.K.r(bm.M(7.666f));
        this.J.setBackground(this.K);
        tm0 tm0Var2 = new tm0(j55Var, j55Var, j55Var);
        t86 t86Var2 = this.b;
        tm0Var2.h = itcVar;
        tm0Var2.i = t86Var2;
        this.L = new View(context);
        an0 an0Var = new an0(tm0Var2.c(this.L, null, false));
        an0Var.b(bm.M(60.0f), true);
        this.L.setBackground(an0Var);
        this.b.addView(this.L, j3f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new f20((byte) 1));
        this.I.addView(this.J, j3f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, j3f.e(-1, -2, 80));
        s15 s15Var = new s15(context, (byte) 1);
        this.H = s15Var;
        this.b.addView(s15Var, j3f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        s15 s15Var2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        skc skcVar = new skc(parentActivity, s15Var2);
        this.G = skcVar;
        skcVar.updateAppUpdateViews(this.currentAccount, false);
        n0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q55 q55Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != sv7.L4 && i != 2) {
            if (i == sv7.W4) {
                skc skcVar = this.G;
                if (skcVar != null) {
                    skcVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == sv7.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = hoa.f1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == sv7.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = hoa.f1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == sv7.Z1) {
                skc skcVar2 = this.G;
                if (skcVar2 != null) {
                    skcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == sv7.V4) {
                skc skcVar3 = this.G;
                if (skcVar3 != null && (launchActivity = LaunchActivity.I1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    skcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == sv7.y4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    qsc qscVar = (qsc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && qscVar != null) {
                        qscVar.a.clearViews();
                    }
                }
                return;
            } else if (i == sv7.l0) {
                q55[] q55VarArr = this.O;
                if (q55VarArr != null && (q55Var = q55VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = mj7.s1(i5).X1(Long.valueOf(glc.h(i5).e()));
                    q55Var.c.g(X1, new ad0(0, X1));
                    return;
                }
                return;
            } else if (i == sv7.U5) {
                h0();
                return;
            } else if (i != sv7.T3 && i != sv7.k5 && i != sv7.T5) {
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
        n55 n55Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (n55Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            g0();
            d55 f = m45.f();
            if (!f.a) {
                n55Var = null;
            } else if (!f.b || i < 33) {
                n55Var = this.Y;
            }
            if (n55Var != null) {
                n55Var.m(measuredWidth, measuredHeight);
                n55Var.c.a();
            }
        }
    }

    public final void f0() {
        float f;
        int themedColor = getThemedColor(eyb.U6);
        int themedColor2 = getThemedColor(eyb.X5);
        rsc rscVar = this.c;
        if (rscVar != null) {
            f = rscVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(hp2.f(f, themedColor, themedColor2));
        wp6 wp6Var = this.L;
        if (wp6Var != null) {
            wp6Var.invalidate();
        }
        rm0 rm0Var = this.K;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        e0();
        wp6 wp6Var2 = this.L;
        if (wp6Var2 != null) {
            wp6Var2.invalidate();
        }
        bq6 bq6Var = this.J;
        if (bq6Var != null) {
            bq6Var.invalidate();
        }
        q55[] q55VarArr = this.O;
        if (q55VarArr != null) {
            for (q55 q55Var : q55VarArr) {
                q55Var.g();
            }
        }
    }

    public final void g0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            s15 s15Var = this.H;
            if (s15Var != null && s15Var.a()) {
                i = bm.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - bm.M(8.0f)) - bm.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((qsc) sparseArray.valueAt(i2)).a;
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
    public final kw3 getEdgeToEdgeSupportMode() {
        return kw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        q55 q55Var;
        if (this.J != null && (q55Var = this.O[2]) != null) {
            if (this.w) {
                q55Var.e(null, true, false);
                return;
            }
            boolean w = by2.w();
            if (w) {
                mj7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (glc.h(this.currentAccount).V && !w && mj7.f1().getBoolean("askAboutContacts2", true)) {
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
        rsc rscVar;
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
        if (objArr != null && this.fragmentView != null && (rscVar = this.c) != null && (rscVar.I || rscVar.r())) {
            this.y = true;
            return;
        }
        this.w = F3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            qsc qscVar = (qsc) sparseArray.get(0);
            qsc qscVar2 = (qsc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (qscVar != null) {
                sparseArray.put(1, qscVar);
            }
            if (qscVar2 != null) {
                sparseArray.put(0, qscVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            rsc rscVar2 = this.c;
            if (rscVar2 != null && this.fragmentView != null && ((currentPosition = rscVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                rsc rscVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                rscVar3.setPosition(i);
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
        rsc rscVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (rscVar = this.c) != null) {
            if (!rscVar.I && !rscVar.r() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            c0(i);
                            zArr[i] = false;
                        } else if (z) {
                            bm.f3(new up6(this, (byte) 8));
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
        rsc rscVar = this.c;
        if (rscVar != null && this.L != null) {
            float a = 1.0f - o4f.a(Math.abs(3.0f - rscVar.getPositionAnimated()), 0.0f, 1.0f);
            float U1 = (1.0f - ((1.0f - bm.U1(0.0f, 1.0f, bm.S0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(U1);
            this.L.setTranslationY(a * bm.M(48.0f));
            wp6 wp6Var = this.L;
            if (U1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            wp6Var.setVisibility(i);
        }
    }

    public final void l0(boolean z) {
        bq6 bq6Var = this.J;
        if (bq6Var != null) {
            bq6Var.j(this.O[1], this.w, z);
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
        bq6 bq6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        bq6Var.setClickable(z);
        bq6 bq6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        bq6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        bq6 bq6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        bq6Var3.setVisibility(i2);
    }

    public final void n0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = am7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(ii6.E(i, ','), false, z);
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
        q9d q9dVar = new q9d(sv7.f(this.currentAccount), this);
        q9dVar.b(sv7.a2);
        q9dVar.b(sv7.Z1);
        q9dVar.b(sv7.b2);
        q9dVar.b(sv7.L4);
        q9dVar.b(2);
        q9dVar.b(sv7.l0);
        q9dVar.b(sv7.U5);
        q9dVar.b(sv7.T3);
        q9dVar.b(sv7.k5);
        q9dVar.b(sv7.T5);
        q9dVar.c(sv7.V4);
        q9dVar.c(sv7.W4);
        q9dVar.c(sv7.y4);
        this.S = q9dVar;
        i0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        e41.h(this.b);
        q9d q9dVar = this.S;
        if (q9dVar != null) {
            q9dVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        vm5 vm5Var = this.U;
        if (vm5Var != null) {
            vm5Var.f(true);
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
        if (this.U == null && xm5.r.c()) {
            bm.g3(new up6(this, (byte) 9), 1500L);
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
            cg4.g(e, true);
        }
    }

    public final void p0(int i, t06 t06Var) {
        if (this.currentAccount != i) {
            t06Var.v();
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
            if (!glc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!glc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new lo6(num.intValue()));
        } else if (!glc.n()) {
            showDialog(new cb6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void r0() {
        glc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        sv7.f(this.currentAccount).k(sv7.T5, new Object[0]);
    }

    public final void s0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (glc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new uf6((byte) 2));
        t06 K = t06.K(this, view);
        if (glc.c() < 4) {
            K.b(2131232054, ii6.M0(2131754477, null), new up6(this, (byte) 2), false);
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
                int i4 = eyb.c6;
                Drawable V = eyb.V(getThemedColor(i4), i, i);
                czb M = gzb.M(i4);
                ayb resourceProvider = getResourceProvider();
                linearLayout.setBackground(V);
                gzb.j(linearLayout, V, null, M, resourceProvider);
                TLRPC.User f = glc.h(intValue).f();
                ad0 ad0Var = new ad0((ayb) null);
                ad0Var.q(f);
                am3 am3Var = new am3(this, getParentActivity(), z);
                linearLayout.addView(am3Var, j3f.t(34, 34, 16, 12, 0, 0, 0));
                mf0 mf0Var = new mf0(getParentActivity());
                if (z != 0) {
                    mf0Var.setScaleX(0.833f);
                    mf0Var.setScaleY(0.833f);
                }
                mf0Var.setRoundRadius(bm.M(16.0f));
                mf0Var.getImageReceiver().d = intValue;
                mf0Var.g(f, ad0Var);
                am3Var.addView(mf0Var, j3f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                gzb.X(textView, eyb.d5, getResourceProvider());
                textView.setText(tlc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, j3f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue(this, intValue, K, (byte) 9));
                K.r(linearLayout, j3f.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -bm.M(4.0f));
        ShapeDrawable Y = eyb.Y(bm.M(28.0f), getThemedColor(eyb.X5));
        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), eyb.p1(0.15f, -16777216));
        K.Z(Y);
        K.c0();
        xm5.r.a();
    }

    public final boolean t0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp6.t0(android.view.View):boolean");
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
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
        om3Var.K3 = new w64(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new qsc(om3Var));
        return this.N;
    }

    public final void v0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            q55[] q55VarArr = this.O;
            if (i2 < q55VarArr.length) {
                q55 q55Var = q55VarArr[i2];
                if (o0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q55Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void w0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(o0(i) - f));
            q55 q55Var = this.O[i];
            q55Var.K = max;
            q55Var.J = z;
            q55Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void E(float f, int i) {
    }
}
