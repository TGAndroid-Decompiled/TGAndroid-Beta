package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class wz0 extends vy0 {
    public static final int N1 = 0;
    public int A1;
    public boolean B1;
    public boolean C1;
    public gn D1;
    public boolean E1;
    public boolean F1;
    public lw3 G1;
    public boolean H1;
    public boolean I1;
    public float J1;
    public int K1;
    public int L1;
    public int M1;
    public final Drawable h1;
    public final ys i1;
    public final dg9 j1;
    public final sz0 k1;
    public boolean l1;
    public int m1;
    public final e n1;
    public final boolean o1;
    public final qz0 p1;
    public float q1;
    public boolean r1;
    public float s1;
    public boolean t1;
    public boolean u1;
    public final RectF v1;
    public int w1;
    public int x1;
    public int y1;
    public int z1;

    public wz0(Context context, e eVar, vz0 vz0Var) {
        super(vz0Var.b, vz0Var.g, context, vz0Var.a);
        qz0 qz0Var;
        this.q1 = 0.4f;
        this.r1 = true;
        this.s1 = 1.0f;
        this.t1 = false;
        this.v1 = new RectF();
        this.M1 = 1;
        this.w1 = 0;
        this.x1 = 0;
        this.y1 = 0;
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = true;
        this.C1 = false;
        this.E1 = false;
        this.K1 = -1;
        boolean z = vz0Var.c;
        boolean z2 = vz0Var.d;
        boolean z3 = vz0Var.e;
        int i = vz0Var.f;
        this.n1 = eVar;
        this.o1 = z;
        this.h1 = context.getDrawable(2131231243).mutate();
        if (z2) {
            qz0 qz0Var2 = new qz0(this, context, z3, z);
            this.p1 = qz0Var2;
            qz0Var = qz0Var2;
        } else {
            qz0Var = new rz0(this, context, z3, z);
        }
        dg9 C0 = C0(context);
        this.j1 = C0;
        ys ysVar = new ys((byte) 1);
        this.i1 = ysVar;
        if (z3) {
            ysVar.k1(true);
        }
        C0.setLayoutManager(ysVar);
        qz0 qz0Var3 = this.p1;
        if (qz0Var3 != null) {
            qz0Var3.setBottomSheetContainerView(this.c);
            this.p1.setTargetListView(C0);
        }
        if (z) {
            C0.setHasFixedSize(true);
            C0.setAdapter(B0(C0));
            this.N = qz0Var;
            qz0Var.addView(C0, h3f.c(-2.0f, -1));
        } else {
            C0.setAdapter(new uz0(this, B0(C0), context));
            this.b = qz0Var;
            sz0 sz0Var = new sz0(this, context, qz0Var);
            this.k1 = sz0Var;
            ezb.h(cyb.b5, this.H0, sz0Var);
            ezb.l(sz0Var, 5, cyb.A6, this.H0);
            ezb.l(sz0Var, 3, cyb.t8, this.H0);
            sz0Var.setBackButtonImage(2131231246);
            ezb.l(sz0Var, 1, cyb.s8, this.H0);
            sz0Var.setCastShadows(true);
            sz0Var.setTitle(E0());
            sz0Var.setActionBarMenuOnItemClick(new u8(this, (byte) 12));
            qz0Var.addView(C0);
            qz0Var.addView(sz0Var, h3f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            C0.k(new y(qz0Var, (byte) 9));
        }
        if (i == 2) {
            O0();
        }
        K0(qz0Var);
        Q0();
    }

    @Override
    public boolean A() {
        return false;
    }

    public final void A0() {
        sc scVar = this.Y;
        if (scVar != null && this.b != null && this.q0 != null && P0() && !this.o1) {
            Rect bounds = this.q0.getBounds();
            if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
                scVar.c(((this.b.getMeasuredHeight() - bounds.top) - bm.M(30.0f)) - ((int) this.b.getTranslationY()));
            } else {
                scVar.c(0);
            }
        }
    }

    public cg9 B0(dg9 dg9Var) {
        return new wy0(this, (byte) 7);
    }

    public dg9 C0(Context context) {
        return new cv(this, context, this.H0, (byte) 2);
    }

    public int D0() {
        return bm.M(56.0f);
    }

    public CharSequence E0() {
        return hi6.M0(2131743787, null);
    }

    public final boolean F0() {
        if (hp2.h(cyb.u0(cyb.b5, this.H0)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void L0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.M1;
        Drawable drawable = this.h1;
        sz0 sz0Var = this.k1;
        if (i == 1) {
            boolean z = this.r1;
            float f = this.s1;
            if (z) {
                if (f != 1.0f) {
                    this.s1 = f + 0.10666667f;
                    frameLayout.invalidate();
                }
            } else if (f != 0.0f) {
                this.s1 = f - 0.10666667f;
                frameLayout.invalidate();
            }
            this.s1 = Utilities.i(this.s1, 1.0f, 0.0f);
            if (sz0Var != null && sz0Var.getVisibility() == 0 && sz0Var.getAlpha() != 0.0f && this.s1 != 0.0f) {
                drawable.setBounds(this.s0, sz0Var.getBottom(), frameLayout.getMeasuredWidth() - this.s0, drawable.getIntrinsicHeight() + sz0Var.getBottom());
                drawable.setAlpha((int) (sz0Var.getAlpha() * 255.0f * this.s1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.l1 = true;
        } else if (i == 2 && ((int) (this.s1 * 255.0f)) != 0 && this.r1) {
            drawable.setBounds(this.s0, sz0Var.getBottom() + ((int) sz0Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.s0, drawable.getIntrinsicHeight() + sz0Var.getBottom() + ((int) sz0Var.getTranslationY()));
            drawable.setAlpha((int) (this.s1 * 255.0f));
            drawable.draw(canvas);
        }
        if (this.I1) {
            canvas.restore();
            this.I1 = false;
        }
    }

    public void M0(Canvas canvas, View view) {
        int i;
        float f;
        ImageView imageView;
        Paint paint;
        boolean z;
        float f2;
        int i2;
        this.I1 = false;
        if (!this.o1) {
            boolean z2 = this.F1;
            dg9 dg9Var = this.j1;
            if (z2) {
                int height = dg9Var.getHeight();
                for (int i3 = 0; i3 < dg9Var.getChildCount(); i3++) {
                    View childAt = dg9Var.getChildAt(i3);
                    int T = RecyclerView.T(childAt);
                    if (T != -1 && T != dg9Var.getAdapter().b() - 1) {
                        int top = childAt.getTop();
                        if (this.E1) {
                            i2 = (int) childAt.getTranslationY();
                        } else {
                            i2 = 0;
                        }
                        height = Math.min(height, top + i2);
                    }
                }
                i = height - bm.M(16.0f);
            } else {
                eh9 M = dg9Var.M(0);
                int i4 = -bm.M(16.0f);
                if (M != null) {
                    View view2 = M.a;
                    i4 = view2.getBottom() - bm.M(16.0f);
                    if (this.E1) {
                        i = ((int) view2.getTranslationY()) + i4;
                    }
                }
                i = i4;
            }
            int i5 = (i - ((this.x1 + this.y1) + this.z1)) + this.A1;
            if (this.t1 && this.u1) {
                if (this.M1 == 2) {
                    f2 = 8.0f;
                } else {
                    f2 = 16.0f;
                }
                i5 -= bm.M(f2);
            }
            float f3 = i5;
            this.J1 = f3;
            J0(f3);
            int i6 = this.M1;
            float f4 = 1.0f;
            sz0 sz0Var = this.k1;
            if (i6 == 1) {
                float M2 = 1.0f - ((bm.M(16.0f) + i5) / D0());
                if (M2 < 0.0f) {
                    M2 = 0.0f;
                }
                if (M2 != 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                bm.W3(sz0Var, z, 1.0f, true, this.l1);
            } else if (i6 == 2) {
                float max = Math.max(((bm.M(8.0f) + (i5 - this.A1)) + this.y1) - bm.m, 0.0f);
                gn gnVar = this.D1;
                if (max == 0.0f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = gnVar.e(false, f);
                if (e != 0.0f && e != 1.0f) {
                    canvas.save();
                    canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                    this.I1 = true;
                }
                this.s1 = e;
                f4 = bm.U1(1.0f, 0.5f, e);
                sz0Var.e.setAlpha(e);
                G0(e);
                sz0Var.e.setScaleX(e);
                sz0Var.e.setPivotY(imageView.getMeasuredHeight() / 2.0f);
                sz0Var.e.setScaleY(e);
                vva titleTextView = sz0Var.getTitleTextView();
                titleTextView.setTranslationX(bm.U1(bm.M(21.0f) - titleTextView.getLeft(), 0.0f, e) + 0.0f);
                if (this.H1) {
                    titleTextView.setTranslationX(((sz0Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
                }
                sz0Var.setTranslationY(max);
                i5 -= bm.X1(e, 0, bm.M(13.0f) + (((this.w1 - this.x1) - this.y1) - this.z1));
                sz0Var.getBackground().setBounds(0, bm.X1(e, sz0Var.getHeight(), 0), sz0Var.getWidth(), sz0Var.getHeight());
                int i7 = (e > 0.5f ? 1 : (e == 0.5f ? 0 : -1));
                boolean z3 = this.C1;
                if (i7 > 0) {
                    if (z3) {
                        this.C1 = false;
                        sz0Var.setTag(1);
                    }
                } else if (!z3) {
                    this.C1 = true;
                    sz0Var.setTag(null);
                }
            }
            if (P0()) {
                boolean z4 = this instanceof jp0;
                Drawable drawable = this.q0;
                if (!z4) {
                    drawable.setBounds(0, i5, view.getMeasuredWidth(), view.getMeasuredHeight());
                } else {
                    drawable.setBounds(-bm.M(6.0f), i5, bm.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                A0();
                this.q0.draw(canvas);
                if (this.t1 && f4 > 0.0f) {
                    int M3 = bm.M(36.0f);
                    int M4 = bm.M(20.0f) + i5;
                    RectF rectF = this.v1;
                    rectF.set((view.getMeasuredWidth() - M3) / 2.0f, M4, (view.getMeasuredWidth() + M3) / 2.0f, bm.M(4.0f) + M4);
                    cyb.q0.setColor(cyb.u0(cyb.rj, this.H0));
                    cyb.q0.setAlpha((int) (paint.getAlpha() * f4));
                    canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), cyb.q0);
                }
            }
            H0(canvas, i5);
        }
    }

    public final void N0() {
        dg9 dg9Var = this.j1;
        if (dg9Var != null && this.i1 != null && dg9Var.getChildCount() > 0) {
            View view = null;
            int i = -1;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < dg9Var.getChildCount(); i3++) {
                View childAt = dg9Var.getChildAt(i3);
                int T = RecyclerView.T(childAt);
                if (T >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                    view = childAt;
                    i = T;
                }
            }
            if (view != null) {
                this.K1 = i;
                this.L1 = this.b.getTop() + view.getTop();
                this.e1 = System.currentTimeMillis() + 80;
            }
        }
    }

    public final void O0() {
        if (this.o1) {
            return;
        }
        this.M1 = 2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        this.x1 = currentActionBarHeight;
        this.w1 = currentActionBarHeight + bm.m;
        this.y1 = bm.M(16.0f);
        this.z1 = bm.M(-20.0f);
        this.D1 = new gn(this.b, 0L, 350L, f73.h);
        this.k1.e.setPivotX(0.0f);
        this.j1.setClipToPadding(true);
    }

    public boolean P0() {
        return true;
    }

    public final void Q0() {
        if (this.f1 != null) {
            LaunchActivity.I1.H(true, true, true);
            return;
        }
        sz0 sz0Var = this.k1;
        if (sz0Var != null && sz0Var.getTag() != null) {
            bm.o3(this, F0());
            return;
        }
        e eVar = this.n1;
        if (eVar != null) {
            bm.o3(this, eVar.isLightStatusBar());
        }
    }

    public void R0() {
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
    }

    public final void S0() {
        sz0 sz0Var = this.k1;
        if (sz0Var != null && !TextUtils.equals(E0(), sz0Var.getTitle())) {
            sz0Var.R(E0(), false, 350L, f73.h);
        }
    }

    @Override
    public void b0() {
        J0(this.J1);
        A0();
    }

    @Override
    public final boolean f() {
        sz0 sz0Var = this.k1;
        if (sz0Var != null && sz0Var.getTag() != null) {
            return F0();
        }
        e eVar = this.n1;
        if (eVar != null) {
            return eVar.isLightStatusBar();
        }
        return F0();
    }

    public final void y0() {
        dg9 dg9Var = this.j1;
        if (dg9Var != null && dg9Var.getLayoutManager() != null && this.K1 >= 0) {
            int top = (this.L1 - this.b.getTop()) - dg9Var.getPaddingTop();
            if (dg9Var.getLayoutManager() instanceof nb6) {
                ((nb6) dg9Var.getLayoutManager()).g1(this.K1, top);
            }
            this.K1 = -1;
        }
    }

    public boolean z0(View view, float f, float f2) {
        return true;
    }

    public void G0(float f) {
    }

    public void J0(float f) {
    }

    public void K0(mwa mwaVar) {
    }

    public void H0(Canvas canvas, int i) {
    }

    public void I0(int i, int i2) {
    }

    public wz0(org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.yxb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz0.<init>(org.telegram.ui.ActionBar.e, boolean, boolean, yxb):void");
    }

    public wz0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.yxb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, yxb):void");
    }

    public wz0(int r2, defpackage.yxb r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz0.<init>(int, yxb, android.content.Context, boolean):void");
    }

    public wz0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, int r6, defpackage.yxb r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, int, yxb):void");
    }

    public wz0(defpackage.yxb r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz0.<init>(yxb, android.content.Context, boolean):void");
    }

    public wz0(org.telegram.ui.ActionBar.e r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz0.<init>(org.telegram.ui.ActionBar.e, boolean):void");
    }
}
