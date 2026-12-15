package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Scroller;
import android.widget.TextView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.p;
public class y0c extends e implements jt3, ov7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public p0c B1;
    public wm5 C0;
    public p0c C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public wzb E0;
    public Bitmap E1;
    public final int F;
    public yzb F0;
    public boolean F1;
    public final int G;
    public yzb G0;
    public boolean G1;
    public final int H;
    public ImageView H0;
    public boolean H1;
    public final int I;
    public ImageView I0;
    public String I1;
    public final boolean J;
    public AnimatorSet J0;
    public int J1;
    public final long K;
    public AnimatorSet K0;
    public x0c K1;
    public final long L;
    public e6d[] L0;
    public long L1;
    public final long M;
    public e6d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public eb9 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public t7 Q1;
    public long R;
    public uyb R0;
    public ValueAnimator R1;
    public qa5 S;
    public w0c S0;
    public bi8 S1;
    public final sxb T;
    public ob6 T0;
    public xzb T1;
    public final sxb U;
    public wl5 U0;
    public final iz4 U1;
    public final sxb V;
    public k01 V0;
    public boolean V1;
    public final sxb W;
    public ArrayList W0;
    public boolean W1;
    public p X;
    public final HashMap X0;
    public TL_stories.TL_premium_boostsStatus X1;
    public int Y;
    public TLRPC.TL_wallPaper Y0;
    public float Y1;
    public int Z;
    public TLRPC.TL_wallPaper Z0;
    public float Z1;
    public final a0c a;
    public final Runnable a0;
    public TLRPC.TL_wallPaper a1;
    public float a2;
    public final byte b;
    public boolean b0;
    public int b1;
    public float b2;
    public Scroller c;
    public n91 c0;
    public int c1;
    public boolean c2;
    public final boolean d;
    public FrameLayout d0;
    public int d1;
    public int d2;
    public c72 e;
    public TextView e0;
    public int e1;
    public ValueAnimator e2;
    public t7 f;
    public TextView f0;
    public int f1;
    public boolean f2;
    public final dyb g0;
    public int g1;
    public TextView g2;
    public TextView h;
    public final boolean h0;
    public int h1;
    public WeakReference h2;
    public final boolean i0;
    public int i1;
    public BitmapDrawable i2;
    public final boolean j0;
    public int j1;
    public si1 j2;
    public ArrayList k0;
    public int k1;
    public float k2;
    public psc l0;
    public int l1;
    public ValueAnimator l2;
    public o4b m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public eg9 p0;
    public float p1;
    public t82 q0;
    public float q1;
    public Drawable r;
    public wt4 r0;
    public q0c r1;
    public int s;
    public bb7 s0;
    public ip2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public m7 v0;
    public int v1;
    public final cyb w;
    public uzb w0;
    public df0 w1;
    public boolean x;
    public u0c x0;
    public r6d x1;
    public final int y;
    public final o0c[] y0;
    public Bitmap y1;
    public o0c z0;
    public Bitmap z1;

    public y0c(dyb dybVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        cyb i2;
        this.a = new a0c(this);
        this.d = true;
        this.n = 1;
        sxb sxbVar = new sxb(this, 0, false);
        this.T = sxbVar;
        sxb sxbVar2 = new sxb(this, 0, true);
        this.U = sxbVar2;
        sxb sxbVar3 = new sxb(this, 1, false);
        this.V = sxbVar3;
        sxb sxbVar4 = new sxb(this, 1, true);
        this.W = sxbVar4;
        this.Z = -1;
        this.a0 = new mzb(this, (byte) 0);
        this.y0 = new o0c[2];
        this.N0 = new FrameLayout[2];
        this.O0 = new TextView[2];
        this.P0 = new TextView[2];
        this.Q0 = new FrameLayout[2];
        this.X0 = new HashMap();
        this.n1 = 0.5f;
        this.p1 = 0.0f;
        this.u1 = PorterDuff.Mode.SRC_IN;
        this.A1 = 1.0f;
        this.I1 = "640_360";
        this.J1 = 1920;
        this.M1 = true;
        this.U1 = new iz4(getParentActivity(), new a09(this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = dybVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = dybVar.i(!z2);
            this.w = i2;
            if (i2 != null) {
                this.d = false;
                this.y = i2.c;
                this.E = i2.d;
                this.F = i2.e;
                this.G = i2.f;
                this.H = i2.g;
                this.I = i2.h;
                this.J = i2.i;
                this.K = i2.j;
                this.L = i2.k;
                this.M = i2.l;
                this.N = i2.m;
                this.O = i2.p;
                this.P = i2.o;
                this.Q = i2.n;
            }
        } else {
            if (i == 0) {
                this.d = false;
            }
            i2 = dybVar.i(false);
            this.w = i2;
            if (i2 != null) {
                this.Y0 = i2.s;
            }
        }
        if (i2 != null) {
            this.G1 = i2.q;
            if (!TextUtils.isEmpty(i2.o)) {
                this.n1 = i2.p;
            }
            eyb.M = eyb.A0();
            eyb.O = true;
            eyb.P = true;
            eyb.q(dybVar, false, false);
        }
        sv7.e().k(sv7.z4, new Object[0]);
        sxbVar.v = true;
        sxbVar3.v = true;
        sxbVar2.v = true;
        sxbVar4.v = true;
    }

    @Override
    public final void C(boolean z) {
        p1();
    }

    @Override
    public final void O(String str) {
        p1();
    }

    public final void O0() {
        AnimatorSet animatorSet = this.D0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.D0 = animatorSet2;
        boolean z = this.G1;
        o0c o0cVar = this.z0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(o0cVar, View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(o0cVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(f73.g);
        this.D0.addListener(new d0c(this, (byte) 1));
        this.D0.start();
    }

    public final void P0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0c.P0(boolean):void");
    }

    public final void Q0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (!z) {
                finishFragment();
                return;
            }
            return;
        }
        eyb.o();
        sv7.e().n(this, sv7.E4);
        cyb cybVar = this.w;
        if (b == 1) {
            if (this.i0) {
                cybVar.c = this.y;
                cybVar.d = this.E;
                cybVar.e = this.F;
                cybVar.f = this.G;
                cybVar.g = this.H;
                cybVar.h = this.I;
                cybVar.i = this.J;
                cybVar.j = this.K;
                cybVar.k = this.L;
                cybVar.l = this.M;
                cybVar.m = this.N;
                cybVar.n = this.Q;
                cybVar.o = this.P;
                cybVar.p = this.O;
            }
            eyb.x1(this.g0, false, true, false, false, false);
        } else {
            if (cybVar != null) {
                eyb.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).V(false, false);
            if (this.j0) {
                dyb dybVar = this.g0;
                if (dybVar.b != null && eyb.H.get(dybVar.k()) == null) {
                    new File(dybVar.b).delete();
                }
            }
        }
        if (!z) {
            finishFragment();
        }
    }

    public final BitmapDrawable R0(Drawable drawable) {
        WeakReference weakReference = this.h2;
        if (weakReference != null && weakReference.get() == drawable) {
            return this.i2;
        }
        WeakReference weakReference2 = this.h2;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.h2 = null;
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
            this.h2 = new WeakReference(drawable);
            int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
            drawable.setBounds(0, 0, intrinsicWidth, 24);
            ColorFilter colorFilter = drawable.getColorFilter();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.3f);
            bm.o2(colorMatrix, 0.94f);
            drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            drawable.draw(new Canvas(createBitmap));
            drawable.setColorFilter(colorFilter);
            Utilities.blurBitmap(createBitmap, 3);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(getParentActivity().getResources(), createBitmap);
            this.i2 = bitmapDrawable;
            bitmapDrawable.setFilterBitmap(true);
            return this.i2;
        }
        this.i2 = null;
        return null;
    }

    public final boolean S0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0c.S0(boolean):boolean");
    }

    public final void T0() {
        int themedColor;
        c72 c72Var = this.e;
        int i = 0;
        if (c72Var != null) {
            c72Var.I(getThemedColor(eyb.A8));
            this.e.O(getThemedColor(eyb.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(eyb.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        wzb wzbVar = this.E0;
        if (wzbVar != null) {
            wzbVar.invalidate();
        }
        if (this.r1 != null) {
            gr5 gr5Var = this.parentLayout;
            if (gr5Var != null && gr5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().H(getThemedColor(eyb.b5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(eyb.b5));
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                e6d[] e6dVarArr = this.L0;
                if (i2 >= e6dVarArr.length) {
                    break;
                }
                e6d e6dVar = e6dVarArr[i2];
                if (e6dVar != null) {
                    e6dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                e6d[] e6dVarArr2 = this.M0;
                if (i >= e6dVarArr2.length) {
                    break;
                }
                e6d e6dVar2 = e6dVarArr2[i];
                if (e6dVar2 != null) {
                    e6dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            gzb.X(textView, eyb.A6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        wt4 wt4Var = this.r0;
        if (wt4Var != null) {
            wt4Var.updateColors();
        }
    }

    public final int U0() {
        if (bf2.U(this.currentAccount, -this.L1)) {
            return getMessagesController().n4.p2.f();
        }
        return getMessagesController().n4.h2.f();
    }

    public final ArrayList V0() {
        b20 b20Var = new b20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.m8));
        arrayList.add(new izb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.w8));
        arrayList.add(new izb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.x8));
        arrayList.add(new izb(this.u0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, eyb.A8));
        arrayList.add(new izb(this.u0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, eyb.y8));
        p pVar = this.X;
        if (pVar != null) {
            t7 t7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new izb(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.F6));
                arrayList.add(new izb(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.e6));
                arrayList.add(new izb(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.f6));
            }
            arrayList.add(new izb(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.C5));
            if (t7Var != null) {
                b20 b20Var2 = new b20(pVar, (byte) 5);
                arrayList.add(new izb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, eyb.A6));
                arrayList.add(new izb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, eyb.y8));
                arrayList.add(new izb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, eyb.z8));
                arrayList.add(new izb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, eyb.A8));
            }
        }
        FrameLayout[] frameLayoutArr = this.N0;
        if (frameLayoutArr != null) {
            for (int i2 = 0; i2 < frameLayoutArr.length; i2++) {
            }
            for (int i3 = 0; i3 < this.Q0.length; i3++) {
            }
            for (int i4 = 0; i4 < this.P0.length; i4++) {
            }
            for (int i5 = 0; i5 < this.O0.length; i5++) {
            }
            sxb sxbVar = this.T;
            sxb sxbVar2 = this.V;
            arrayList.add(new izb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{sxbVar, sxbVar2}, (hzb) null, eyb.ob));
            arrayList.add(new izb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{sxbVar, sxbVar2}, (hzb) null, eyb.pb));
            arrayList.add(new izb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{sxbVar, sxbVar2}, (hzb) null, eyb.qb));
            arrayList.add(new izb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Hd));
            arrayList.add(new izb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((izb) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    public final boolean W0(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0c.W0(int):boolean");
    }

    public boolean X0() {
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && gr5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void Y0() {
        float f;
        bi8 bi8Var = this.S1;
        if (bi8Var != null) {
            bi8Var.invalidate();
        }
        FrameLayout frameLayout = this.A0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.A0.getChildAt(i).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.B0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                this.B0.getChildAt(i2).invalidate();
            }
        }
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                e6d[] e6dVarArr = this.L0;
                if (i3 >= e6dVarArr.length) {
                    break;
                }
                e6d e6dVar = e6dVarArr[i3];
                if (e6dVar != null) {
                    if (this.O1) {
                        f = this.p1 * this.q1;
                    } else {
                        f = 0.0f;
                    }
                    e6dVar.setDimAmount(f);
                    this.L0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.p0 != null) {
            for (int i4 = 0; i4 < this.p0.getChildCount(); i4++) {
                View childAt = this.p0.getChildAt(i4);
                if (childAt instanceof lm1) {
                    j1((lm1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.w0 != null) {
            for (int i5 = 0; i5 < this.w0.getChildCount(); i5++) {
                View childAt2 = this.w0.getChildAt(i5);
                if (childAt2 instanceof lm1) {
                    j1((lm1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        p0c p0cVar = this.B1;
        if (p0cVar != null) {
            p0cVar.invalidate();
        }
        p0c p0cVar2 = this.C1;
        if (p0cVar2 != null) {
            p0cVar2.invalidate();
        }
        wzb wzbVar = this.E0;
        if (wzbVar != null) {
            wzbVar.invalidate();
        }
    }

    public final void Z0(ii1 ii1Var) {
        if (getParentActivity() == null) {
            return;
        }
        cb6 cb6Var = new cb6(23, this.currentAccount, this.a, getParentActivity(), this);
        cb6Var.m1(ii1Var);
        cb6Var.l1(this.X1, true);
        cb6Var.n1(this.L1);
        if (!X0()) {
            cb6Var.H2 = new mzb(this, (byte) 1);
        }
        showDialog(cb6Var);
    }

    public final void a1() {
        cyb i;
        dyb dybVar = eyb.M;
        if (dybVar == null) {
            return;
        }
        int i2 = dybVar.a0;
        if (i2 >= 0) {
            i = (cyb) dybVar.b0.get(i2);
        } else {
            i = dybVar.i(false);
        }
        if (this.w != null) {
            c1();
            eyb.x1(this.g0, true, false, false, false, false);
            if (eyb.M != null) {
                eyb.O = false;
                eyb.P = false;
                eyb.M = null;
            }
            eyb.q(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).V(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).V(false, false);
            File file = new File(this.g0.b);
            dyb dybVar2 = this.g0;
            eyb.r(file, dybVar2.a, dybVar2.G, false);
            mj7.s1(this.g0.F).J4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            sv7.e().k(sv7.u4, dybVar, i, Boolean.valueOf(this.j0));
        }
        eyb.L1(eVar);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.c5));
        hashSet.add(Integer.valueOf(eyb.b5));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.Yb));
        hashSet.add(Integer.valueOf(eyb.Zd));
        hashSet.add(Integer.valueOf(eyb.dc));
        hashSet.add(Integer.valueOf(eyb.Yd));
        hashSet.add(Integer.valueOf(eyb.Qb));
        hashSet.add(Integer.valueOf(eyb.Ld));
        hashSet.add(Integer.valueOf(eyb.Ob));
        hashSet.add(Integer.valueOf(eyb.Jd));
        hashSet.add(Integer.valueOf(eyb.Lb));
        hashSet.add(Integer.valueOf(eyb.Fd));
        hashSet.add(Integer.valueOf(eyb.dd));
        hashSet.add(Integer.valueOf(eyb.xb));
        hashSet.add(Integer.valueOf(eyb.wb));
        hashSet.add(Integer.valueOf(eyb.vb));
        hashSet.add(Integer.valueOf(eyb.ub));
        hashSet.add(Integer.valueOf(eyb.Qc));
        hashSet.add(Integer.valueOf(eyb.Pc));
        hashSet.add(Integer.valueOf(eyb.nb));
        hashSet.add(Integer.valueOf(eyb.mb));
        hashSet.add(Integer.valueOf(eyb.lb));
        hashSet.add(Integer.valueOf(eyb.na));
        hashSet.add(Integer.valueOf(eyb.Oc));
        hashSet.add(Integer.valueOf(eyb.la));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.Ej));
        hashSet.add(Integer.valueOf(eyb.Cj));
        hashSet.add(Integer.valueOf(eyb.De));
        hashSet.add(Integer.valueOf(eyb.Ee));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.v8));
    }

    public final void b1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        cyb cybVar = this.w;
        if (z) {
            TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
            this.W0.clear();
            HashMap hashMap = this.X0;
            hashMap.clear();
            int size = tL_wallPapers.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (tL_wallPapers.wallpapers.get(i) instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) tL_wallPapers.wallpapers.get(i);
                    if (tL_wallPaper2.pattern) {
                        TLRPC.Document document = tL_wallPaper2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.W0.add(tL_wallPaper2);
                            hashMap.put(Long.valueOf(tL_wallPaper2.document.id), tL_wallPaper2);
                        }
                        if (cybVar != null && (str = cybVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            h1(false);
                            p1();
                        } else if (cybVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper3 = this.Y0;
                            if (tL_wallPaper3 != null) {
                                String str2 = tL_wallPaper3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(tL_wallPaper2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (tL_wallPaper = this.Y0) != null) {
                this.W0.add(0, tL_wallPaper);
            }
            w0c w0cVar = this.S0;
            if (w0cVar != null) {
                w0cVar.f();
            }
            am7.a0(this.currentAccount).t1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 == null && cybVar != null && !TextUtils.isEmpty(cybVar.o)) {
            TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = cybVar.o;
            getwallpaper.wallpaper = tL_inputWallPaperSlug;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new szb(this, (byte) 0)), this.classGuid);
        }
    }

    public final void c1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        cyb cybVar = this.w;
        if (cybVar != null && !TextUtils.isEmpty(cybVar.o) && (tL_wallPaper = this.Y0) != null && tL_wallPaper.document != null) {
            try {
                xf4.H(this.currentAccount);
                n6d.e(zo5.c(cybVar.o), new dib(xf4.L(this.Y0.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0c.createView(android.content.Context):android.view.View");
    }

    public final void d1() {
        e1(2, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        if (i == sv7.s3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                n1(true);
            }
        } else if (i == sv7.n4) {
            eg9 eg9Var = this.p0;
            if (eg9Var != null) {
                int childCount = eg9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof ki3) {
                        ((ki3) childAt).i0(0, true);
                    }
                }
            }
        } else if (i == sv7.o4) {
            uzb uzbVar = this.w0;
            if (uzbVar != null) {
                uzbVar.m1();
            }
        } else if (i == sv7.E4) {
            if (this.v0 != null) {
                h1(true);
            }
        } else if (i == sv7.k4) {
            Object obj = this.D1;
            if (obj instanceof c7d) {
                c7d c7dVar = (c7d) obj;
                if (c7dVar.a == null) {
                    c7dVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == sv7.j4) {
                ArrayList arrayList = (ArrayList) objArr[0];
                this.W0.clear();
                HashMap hashMap = this.X0;
                hashMap.clear();
                int size = arrayList.size();
                boolean z = false;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList.get(i4);
                    if ((wallPaper instanceof TLRPC.TL_wallPaper) && wallPaper.pattern) {
                        TLRPC.Document document = wallPaper.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.W0.add(wallPaper);
                            hashMap.put(Long.valueOf(wallPaper.document.id), wallPaper);
                        }
                        cyb cybVar = this.w;
                        if (cybVar != null && (str = cybVar.o) != null && str.equals(wallPaper.slug)) {
                            this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                            h1(false);
                            p1();
                        } else if (cybVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper2 = this.Y0;
                            if (tL_wallPaper2 != null) {
                                String str2 = tL_wallPaper2.slug;
                                if (str2 != null) {
                                    if (!str2.equals(wallPaper.slug)) {
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                }
                if (!z && (tL_wallPaper = this.Y0) != null) {
                    this.W0.add(0, tL_wallPaper);
                }
                w0c w0cVar = this.S0;
                if (w0cVar != null) {
                    w0cVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
                    if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                        j = qy6.r(j, wallPaper2.id);
                    }
                }
                TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
                getwallpapers.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new szb(this, (byte) 1)), this.classGuid);
            } else if (i == sv7.z5 && this.L1 != 0) {
                finishFragment();
            }
        }
    }

    public final void e1(int i, boolean z) {
        cyb cybVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.t1 == null && (cybVar = this.w) != null) {
            if (z && i == 2 && (eyb.b1() || cybVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ii6.M0(2131752525, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (eyb.b1() && (!eyb.b1() || eyb.I.j0.d == 0)) {
                    deVar.U = ii6.M0(2131752504, null);
                    alertDialog$Builder.j(ii6.M0(2131752527, null), new ozb(this, (byte) 7));
                    alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                } else {
                    deVar.U = ii6.M0(2131752524, null);
                    alertDialog$Builder.j(ii6.M0(2131745757, null), new ozb(this, (byte) 5));
                    alertDialog$Builder.g(ii6.M0(2131751730, null), new ozb(this, (byte) 6));
                }
                showDialog(deVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(ii6.M0(2131751973, null));
                        if (cybVar.f != 0) {
                            if (cybVar.h != 0) {
                                i8 = 4;
                            } else if (cybVar.g != 0) {
                                i8 = 3;
                            } else {
                                i8 = 2;
                            }
                        } else {
                            i8 = 1;
                        }
                        p pVar = this.X;
                        W0(3);
                        pVar.f(2, 4, i8, true);
                        this.X.e(cybVar.h, 3);
                        this.X.e(cybVar.g, 2);
                        this.X.e(cybVar.f, 1);
                        p pVar2 = this.X;
                        int i10 = cybVar.e;
                        if (i10 == 0) {
                            i10 = cybVar.c;
                        }
                        pVar2.e(i10, 0);
                        this.M0[1].b(0, cybVar.e);
                        this.M0[1].b(1, cybVar.f);
                        this.M0[1].b(2, cybVar.g);
                        this.M0[1].b(3, cybVar.h);
                        if (cybVar.g != 0) {
                            u0c u0cVar = this.x0;
                            if (i9 == 1) {
                                u0cVar.i(0);
                            } else {
                                u0cVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.x0.s(0);
                        }
                        this.w0.B0(0, bm.M(60.0f), null);
                        k1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(ii6.M0(2131751975, null));
                    int themedColor = getThemedColor(eyb.ye);
                    int i11 = eyb.ze;
                    if (eyb.d1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = eyb.Ae;
                    if (eyb.d1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = eyb.Be;
                    if (eyb.d1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = cybVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = cybVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = cybVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) cybVar.j;
                    if (i14 == 0 && i4 == 0) {
                        i7 = 1;
                    } else if (i16 == 0 && i6 == 0) {
                        if (i15 == 0 && i5 == 0) {
                            i7 = 2;
                        } else {
                            i7 = 3;
                        }
                    } else {
                        i7 = 4;
                    }
                    p pVar3 = this.X;
                    W0(2);
                    pVar3.f(2, 4, i7, false);
                    p pVar4 = this.X;
                    if (i16 == 0) {
                        i16 = i6;
                    }
                    pVar4.e(i16, 3);
                    p pVar5 = this.X;
                    if (i15 == 0) {
                        i15 = i5;
                    }
                    pVar5.e(i15, 2);
                    p pVar6 = this.X;
                    if (i14 == 0) {
                        i14 = i4;
                    }
                    pVar6.e(i14, 1);
                    p pVar7 = this.X;
                    if (i17 != 0) {
                        themedColor = i17;
                    }
                    pVar7.e(themedColor, 0);
                    i2 = i9;
                    if (i2 != 1 && cybVar.g != 0) {
                        this.x0.g(0);
                    } else {
                        this.x0.i(0);
                    }
                    this.w0.B0(0, bm.M(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(ii6.M0(2131751974, null));
                if (cybVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                p pVar8 = this.X;
                W0(1);
                pVar8.f(1, 2, i3, false);
                this.X.e(cybVar.c, 0);
                int i18 = cybVar.d;
                if (i18 != 0) {
                    this.X.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && cybVar.g != 0)) {
                    this.x0.s(0);
                }
            }
            if (i != 1 && i != 3) {
                this.X.setMinBrightness(0.0f);
                this.X.setMaxBrightness(1.0f);
                return;
            }
            if (i2 == 2 && this.N0[1].getVisibility() == 0) {
                l1(0, true, true);
            }
            if (i == 1) {
                boolean o = this.g0.o();
                p pVar9 = this.X;
                if (o) {
                    pVar9.setMinBrightness(0.2f);
                    return;
                }
                pVar9.setMinBrightness(0.05f);
                this.X.setMaxBrightness(0.8f);
                return;
            }
            this.X.setMinBrightness(0.0f);
            this.X.setMaxBrightness(1.0f);
        }
    }

    public final void f1(int i) {
        TLRPC.TL_wallPaper tL_wallPaper;
        if (i >= 0 && i < this.W0.size()) {
            tL_wallPaper = (TLRPC.TL_wallPaper) this.W0.get(i);
        } else {
            tL_wallPaper = this.a1;
        }
        TLRPC.TL_wallPaper tL_wallPaper2 = tL_wallPaper;
        if (tL_wallPaper2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.e2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.e2.cancel();
        }
        o0c[] o0cVarArr = this.y0;
        o0c o0cVar = o0cVarArr[0];
        o0c o0cVar2 = o0cVarArr[1];
        o0cVarArr[0] = o0cVar2;
        o0cVarArr[1] = o0cVar;
        this.v0.removeView(o0cVar2);
        this.v0.addView(o0cVarArr[0], this.v0.indexOfChild(o0cVarArr[1]) + 1);
        o0c o0cVar3 = o0cVarArr[0];
        this.z0 = o0cVar3;
        o0cVar3.setBackground(o0cVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        s1(false);
        q1();
        o0cVarArr[1].setVisibility(0);
        o0cVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 15));
        this.e2.addListener(new d0c(this, (byte) 0));
        this.e2.setInterpolator(f73.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(tt5.b(tL_wallPaper2.document), this.I1, null, null, null, tL_wallPaper2.document.size, "jpg", tL_wallPaper2, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper2;
        this.G1 = this.L0[2].w;
        p1();
    }

    public final void g1(int i, int i2, boolean z) {
        yn7 yn7Var;
        if (i2 == 0) {
            this.b1 = i;
        } else if (i2 == 1) {
            this.d1 = i;
        } else if (i2 == 2) {
            this.e1 = i;
        } else if (i2 == 3) {
            this.f1 = i;
        }
        s1(z);
        if (this.L0 != null) {
            int i3 = 0;
            while (true) {
                e6d[] e6dVarArr = this.L0;
                if (i3 >= e6dVarArr.length) {
                    break;
                }
                e6d e6dVar = e6dVarArr[i3];
                if (e6dVar != null) {
                    e6dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && eyb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof yn7) {
                yn7Var = (yn7) background;
            } else {
                yn7Var = new yn7();
                yn7Var.t(this.z0);
                if (this.F1) {
                    yn7Var.p(false);
                }
            }
            yn7 yn7Var2 = yn7Var;
            yn7Var2.q(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(yn7Var2);
            this.l1 = yn7.g(this.b1, this.d1, this.e1, this.f1);
            this.m1 = 754974720;
        } else if (this.d1 != 0) {
            this.z0.setBackground(new GradientDrawable(hf0.c(this.j1), new int[]{this.b1, this.d1}));
            int W0 = bm.W0(bm.x0(this.b1, this.d1), false);
            this.m1 = W0;
            this.l1 = W0;
        } else {
            this.z0.setBackgroundColor(this.b1);
            int W02 = bm.W0(this.b1, false);
            this.m1 = W02;
            this.l1 = W02;
        }
        int i4 = eyb.Wc;
        boolean d1 = eyb.d1(i4);
        a0c a0cVar = this.a;
        if (d1 && !(this.z0.getBackground() instanceof yn7)) {
            if (eyb.q0() instanceof yn7) {
                getThemedColor(i4);
                a0cVar.l(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
            }
        } else {
            a0cVar.l(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            gzb.s(imageView, eyb.Tc, a0cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            gzb.s(imageView2, eyb.Tc, a0cVar, PorterDuff.Mode.MULTIPLY);
        }
        o0c o0cVar = this.z0;
        if (o0cVar != null) {
            o0cVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (eyb.I.o() && (this.z0.getBackground() instanceof yn7)) {
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((yn7) this.z0.getBackground()).h);
                }
            } else {
                this.z0.getImageReceiver().W(null);
                k01 k01Var2 = this.V0;
                if (k01Var2 != null) {
                    k01Var2.setTwoSided(false);
                }
            }
            k01 k01Var3 = this.V0;
            if (k01Var3 != null) {
                k01Var3.setProgress(this.n1);
            }
        }
        uzb uzbVar = this.w0;
        if (uzbVar != null) {
            uzbVar.m1();
        }
        FrameLayout frameLayout = this.A0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.A0.getChildAt(i5).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.B0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                this.B0.getChildAt(i6).invalidate();
            }
        }
    }

    @Override
    public final int getObserverTag() {
        return this.v1;
    }

    @Override
    public final ayb getResourceProvider() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.N1) {
            return V0();
        }
        return super.getThemeDescriptions();
    }

    public final void h1(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0c.h1(boolean):void");
    }

    public final void i1(long j) {
        boolean z;
        this.L1 = j;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        this.M1 = z;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b == 2) {
            if (this.c2 && motionEvent != null) {
                if (motionEvent.getY() > a.getCurrentActionBarHeight() + bm.m) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void j1(lm1 lm1Var) {
        float f;
        if (this.z0 == null) {
            return;
        }
        vha vhaVar = this.a.c.a[0];
        Bitmap bitmap = vhaVar.g;
        float f2 = 0.0f;
        if (bitmap != null && vhaVar.h == null) {
            float width = bitmap.getWidth();
            f = ((this.z0.getMeasuredWidth() - (Math.max(this.z0.getMeasuredWidth() / width, this.z0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.Z1 + 0.0f;
        } else {
            f = this.Z1 + 0.0f;
        }
        float y = lm1Var.getY() - ((-this.z0.K) + 0.0f);
        int measuredHeight = this.z0.getMeasuredHeight();
        if (this.O1) {
            f2 = this.p1 * this.q1;
        }
        lm1Var.R = true;
        lm1Var.Q = measuredHeight;
        lm1Var.O = y;
        lm1Var.P = f;
        lm1Var.n0 = f2;
        lm1Var.o0.setColor(hp2.o(-16777216, (int) (f2 * 255.0f)));
        lm1Var.invalidate();
    }

    public final void k1() {
        if (this.v0 != null && this.M0 != null && this.w.g != 0) {
            SharedPreferences e1 = mj7.e1();
            if (!e1.getBoolean("bganimationhint", false)) {
                if (this.C0 == null) {
                    wm5 wm5Var = new wm5(getParentActivity(), 8);
                    this.C0 = wm5Var;
                    wm5Var.setShowingDuration(5000L);
                    this.C0.setAlpha(0.0f);
                    this.C0.setVisibility(4);
                    this.C0.setText(ii6.M0(2131753737, null));
                    this.C0.setExtraTranslationY(bm.M(6.0f));
                    this.m0.addView(this.C0, j3f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                bm.g3(new apb(this, e1, (byte) 5), 500L);
            }
        }
    }

    public final void l1(int i, boolean z, boolean z2) {
        boolean z3;
        char c;
        char c2;
        FrameLayout frameLayout;
        float f;
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        FrameLayout frameLayout2;
        int i4;
        float f7;
        FrameLayout frameLayout3;
        float f8;
        float f9;
        float f10;
        int i5;
        int i6;
        int i7;
        char c3 = 0;
        if (z && i == 1 && this.Y0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        byte b = this.b;
        if (z) {
            if (i == 0) {
                if (b == 2) {
                    this.c1 = this.b1;
                    int i8 = this.d1;
                    this.g1 = i8;
                    int i9 = this.e1;
                    this.h1 = i9;
                    int i10 = this.f1;
                    this.i1 = i10;
                    this.k1 = this.Q;
                    if (i10 != 0) {
                        i7 = 4;
                    } else if (i9 != 0) {
                        i7 = 3;
                    } else if (i8 != 0) {
                        i7 = 2;
                    } else {
                        i7 = 1;
                    }
                    this.X.f(0, 4, i7, false);
                    this.X.e(this.f1, 3);
                    this.X.e(this.e1, 2);
                    this.X.e(this.d1, 1);
                    this.X.e(this.b1, 0);
                }
            } else {
                this.Z0 = this.Y0;
                this.o1 = this.n1;
                this.S0.f();
                ArrayList arrayList = this.W0;
                if (arrayList != null) {
                    TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
                    if (tL_wallPaper == null) {
                        i6 = 0;
                    } else {
                        int indexOf = arrayList.indexOf(tL_wallPaper);
                        if (b == 2) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        i6 = indexOf + i5;
                    }
                    this.T0.g1(i6, (this.R0.getMeasuredWidth() - bm.M(124.0f)) / 2);
                }
            }
        }
        if (b == 1 || b == 2) {
            e6d[] e6dVarArr = this.L0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            e6dVarArr[c].setVisibility(0);
        }
        if (i == 1) {
            k01 k01Var = this.V0;
            if (!k01Var.N) {
                float f11 = this.n1;
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    this.n1 = f12;
                    k01Var.setProgress(f12);
                }
            }
        }
        int i11 = 58;
        float f13 = 1.0f;
        FrameLayout[] frameLayoutArr = this.N0;
        if (z2) {
            this.t1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            if (i == 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    uzb uzbVar = this.w0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -bm.M(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(uzbVar, property, f8));
                    e6d e6dVar = this.L0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(e6dVar, property2, f9));
                    e6d e6dVar2 = this.L0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(e6dVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    bm.w1(this.X.F[1]);
                } else if (b == 2) {
                    uzb uzbVar2 = this.w0;
                    Property property3 = View.TRANSLATION_Y;
                    int i12 = -frameLayoutArr[i].getMeasuredHeight();
                    if (this.C1 == null) {
                        i11 = 0;
                    }
                    int M = bm.M(i11 + 72) + i12;
                    if (X0()) {
                        i4 = bm.n;
                    } else {
                        i4 = 0;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(uzbVar2, property3, M + i4));
                    e6d e6dVar3 = this.L0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(e6dVar3, property4, f7));
                    e6d e6dVar4 = this.L0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(e6dVar4, property4, f13));
                    if (frameLayoutArr[i3].getVisibility() == 0) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property4, 0.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property4, 0.0f, 1.0f));
                        frameLayoutArr[i].setTranslationY(0.0f);
                    } else {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property3, frameLayout3.getMeasuredHeight(), 0.0f));
                    }
                } else {
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], View.ALPHA, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], View.ALPHA, 0.0f));
                    }
                    bm.w1(this.X.F[1]);
                }
            } else {
                uzb uzbVar3 = this.w0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(uzbVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                e6d e6dVar5 = this.L0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(e6dVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, property6, 1.0f));
            }
            this.t1.playTogether(arrayList2);
            this.t1.addListener(new g0c(this, z, i3, i, z3));
            this.t1.setInterpolator(f73.g);
            this.t1.setDuration(200L);
            this.t1.start();
            return;
        }
        if (i == 0) {
            c2 = 1;
        } else {
            c2 = 0;
        }
        if (z) {
            frameLayoutArr[i].setVisibility(0);
            if (b == 1) {
                uzb uzbVar4 = this.w0;
                if (i == 1) {
                    f4 = -bm.M(21.0f);
                } else {
                    f4 = 0.0f;
                }
                uzbVar4.setTranslationY(f4);
                e6d e6dVar6 = this.L0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                e6dVar6.setAlpha(f5);
                e6d e6dVar7 = this.L0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                e6dVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                bm.w1(this.X.F[1]);
            } else if (b == 2) {
                uzb uzbVar5 = this.w0;
                if (i == 0) {
                    f = 343.0f;
                } else {
                    f = 316.0f;
                }
                int i13 = -bm.M(f);
                if (this.C1 == null) {
                    i11 = 0;
                }
                int M2 = bm.M(i11 + 72) + i13;
                if (X0()) {
                    i2 = bm.n;
                } else {
                    i2 = 0;
                }
                uzbVar5.setTranslationY(M2 + i2);
                e6d e6dVar8 = this.L0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                e6dVar8.setAlpha(f2);
                e6d e6dVar9 = this.L0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                e6dVar9.setAlpha(f3);
                if (frameLayoutArr[c2].getVisibility() == 0) {
                    frameLayoutArr[c2].setAlpha(0.0f);
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[i].setTranslationY(0.0f);
                } else {
                    frameLayoutArr[i].setTranslationY(0.0f);
                }
            } else {
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                bm.w1(this.X.F[1]);
            }
        } else {
            this.w0.setTranslationY(0.0f);
            frameLayoutArr[i].setTranslationY(frameLayout.getMeasuredHeight());
            this.L0[0].setAlpha(1.0f);
            this.L0[2].setAlpha(1.0f);
            this.z0.setAlpha(1.0f);
        }
        if (z) {
            if (frameLayoutArr[c2].getVisibility() == 0) {
                frameLayoutArr[c2].setAlpha(1.0f);
                frameLayoutArr[c2].setVisibility(4);
            }
        } else {
            frameLayoutArr[i].setVisibility(4);
        }
        if (b != 1 && b != 2) {
            if (i == 1) {
                frameLayoutArr[c2].setAlpha(0.0f);
                return;
            }
            return;
        }
        e6d[] e6dVarArr2 = this.L0;
        if (!z3) {
            c3 = 2;
        }
        e6dVarArr2[c3].setVisibility(4);
    }

    public final void m1() {
        Window window;
        if (this.j2 != null) {
            return;
        }
        if (X0()) {
            window = this.parentLayout.getBottomSheet().getWindow();
        } else {
            window = getParentActivity().getWindow();
        }
        FrameLayout frameLayout = (FrameLayout) window.getDecorView();
        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.Q1.setAlpha(0.0f);
        frameLayout.draw(canvas);
        this.Q1.setAlpha(1.0f);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        int[] iArr = new int[2];
        this.Q1.getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + bm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        si1 si1Var = new si1(this, getParentActivity(), canvas, (this.Q1.getMeasuredWidth() / 2.0f) + f, (this.Q1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.j2 = si1Var;
        si1Var.setOnTouchListener(new y52((byte) 24));
        this.k2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.l2 = ofFloat;
        ofFloat.addUpdateListener(new ti1(this, (byte) 3));
        this.l2.addListener(new d0c(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(ew3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        bm.f3(new mzb(this, (byte) 2));
    }

    public final void n1(boolean z) {
        int i = (this.L1 > 0L ? 1 : (this.L1 == 0L ? 0 : -1));
        if (i > 0) {
            this.B1.c(ii6.M0(2131754197, null));
        } else if (i < 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
            p0c p0cVar = this.B1;
            if (M0 != null) {
                p0cVar.c(ii6.a0(null, null, 2131754198, M0.title));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < U0()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                    ip2 ip2Var = this.s1;
                    if (ip2Var == null) {
                        ip2Var = new ip2(2131231985, 0);
                        this.s1 = ip2Var;
                        ip2Var.n = 1;
                    }
                    spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ii6.G(U0(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.B1.b(spannableStringBuilder, z);
                    return;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.X1;
                if (tL_premium_boostsStatus2 == null) {
                    if (this.L1 < 0 && !this.V1 && !this.W1 && tL_premium_boostsStatus2 == null) {
                        this.V1 = true;
                        getMessagesController().G0().a(this.L1, new pzb(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.B1.b(null, z);
                return;
            }
            p0cVar.c(ii6.a0(null, null, 2131754198, ii6.M0(2131754900, null).toLowerCase()));
        } else {
            this.B1.c(ii6.M0(2131754199, null));
        }
    }

    public final void o1() {
        if (this.H1 && this.y1 == null) {
            Bitmap bitmap = this.E1;
            if (bitmap != null) {
                this.z1 = bitmap;
                this.y1 = Utilities.e(bitmap);
            } else {
                ImageReceiver imageReceiver = this.z0.getImageReceiver();
                if (imageReceiver.E() || imageReceiver.n0 != null) {
                    this.z1 = imageReceiver.n();
                    this.y1 = Utilities.e(imageReceiver.n());
                }
            }
        }
        if (this.H1) {
            Bitmap bitmap2 = this.y1;
            if (bitmap2 != null) {
                this.z0.setImageBitmap(bitmap2);
                return;
            }
            return;
        }
        h1(false);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!S0(z)) {
            return false;
        }
        Q0(true);
        return super.onBackPressed(z);
    }

    @Override
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && gr5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().H(getThemedColor(eyb.b5));
            if (this.b == 2 && this.L1 != 0) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        sv7.f(this.currentAccount).b(this, sv7.s3);
        sv7.e().b(this, sv7.n4);
        sv7.e().b(this, sv7.o4);
        getNotificationCenter().b(this, sv7.z5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            sv7.e().b(this, sv7.E4);
        }
        if (b == 2 || b == 1) {
            eyb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = eyb.f0;
        } else {
            Point point = bm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / bm.p));
            sb.append("_");
            this.I1 = qs9.k(sb, (int) (max / bm.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            sv7.e().b(this, sv7.k4);
            sv7.e().b(this, sv7.j4);
            this.v1 = lt3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                am7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        sv7.f(this.currentAccount).n(this, sv7.s3);
        sv7.e().n(this, sv7.n4);
        sv7.e().n(this, sv7.o4);
        getNotificationCenter().n(this, sv7.z5);
        o4b o4bVar = this.m0;
        if (o4bVar != null && this.S != null) {
            o4bVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            bm.f3(new hxa((byte) 10));
        }
        int i = sv7.E4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.l(null, null, null);
            sv7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            sv7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            sv7.e().n(this, sv7.k4);
            sv7.e().n(this, sv7.j4);
        }
        super.onFragmentDestroy();
        R0(null);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.G1) {
            this.x1.b(false);
        }
        eyb.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.q0;
        if (t82Var != null) {
            t82Var.f();
        }
        u0c u0cVar = this.x0;
        if (u0cVar != null) {
            u0cVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        eyb.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            T0();
            try {
                psc pscVar = this.l0;
                if (pscVar != null) {
                    bm.z3(pscVar, getThemedColor(eyb.m8));
                }
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setOuterColor(getThemedColor(eyb.Ej));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.l(null, null, null);
            sv7.e().k(sv7.E4, new Object[0]);
        }
    }

    public final void p1() {
        long j;
        String str;
        File file;
        float f;
        FrameLayout frameLayout;
        float f2;
        int i;
        Object obj = this.Y0;
        if (obj == null) {
            obj = this.D1;
        }
        if (!(obj instanceof TLRPC.TL_wallPaper)) {
            if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                TLRPC.Photo photo = yu6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize x = xf4.x(photo.sizes, this.J1, true, null, false);
                    xf4.H(this.currentAccount);
                    file = xf4.L(x, null, true, true);
                    str = xf4.s(null, x);
                    i = x.size;
                } else {
                    file = st5.w(yu6Var.C);
                    str = file.getName();
                    i = yu6Var.G;
                }
                j = i;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
            } else {
                return;
            }
        } else {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = xf4.s(null, tL_wallPaper.document);
            if (!TextUtils.isEmpty(s)) {
                xf4.H(this.currentAccount);
                File L = xf4.L(tL_wallPaper.document, null, true, true);
                j = tL_wallPaper.document.size;
                str = s;
                file = L;
            } else {
                return;
            }
        }
        boolean exists = file.exists();
        int i2 = this.currentAccount;
        byte b = this.b;
        if (exists) {
            lt3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j != 0 && this.L1 == 0) {
                    this.u0.setSubtitle(bm.j0(j, false, false));
                } else {
                    this.u0.setSubtitle(null);
                }
            }
        } else {
            lt3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(ii6.M0(2131748496, null));
            }
            this.z0.invalidate();
        }
        float f3 = 0.5f;
        if (this.Y0 == null && (frameLayout = this.A0) != null) {
            if (exists) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            frameLayout.setAlpha(f2);
        }
        if (b == 0) {
            this.e0.setEnabled(exists);
            TextView textView = this.e0;
            if (exists) {
                f3 = 1.0f;
            }
            textView.setAlpha(f3);
        } else if (b == 2) {
            this.E0.setEnabled(exists);
            p0c p0cVar = this.B1;
            if (p0cVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                p0cVar.setAlpha(f);
            }
            p0c p0cVar2 = this.C1;
            if (p0cVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                p0cVar2.setAlpha(f3);
            }
        } else {
            this.f.setEnabled(exists);
            t7 t7Var = this.f;
            if (exists) {
                f3 = 1.0f;
            }
            t7Var.setAlpha(f3);
        }
    }

    public final void q1() {
        this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
        this.z0.invalidate();
        this.R0.m1();
        if (this.n1 >= 0.0f) {
            this.z0.getImageReceiver().W(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.z0.getImageReceiver().P(null);
            }
            if (this.z0.getBackground() instanceof yn7) {
                this.z0.getImageReceiver().W(((yn7) this.z0.getBackground()).h);
            }
        }
        this.a.l(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        Y0();
    }

    public final void r1() {
        char c;
        float f;
        boolean z;
        boolean z2;
        float f2;
        float f3 = 1.0f;
        float f4 = 0.0f;
        byte b = this.b;
        if (b != 1 && b != 2) {
            boolean isEnabled = this.L0[0].isEnabled();
            TLRPC.TL_wallPaper tL_wallPaper = this.Y0;
            if (tL_wallPaper != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEnabled == z) {
                return;
            }
            if (tL_wallPaper == null) {
                this.L0[0].a(false, true);
            }
            e6d e6dVar = this.L0[0];
            if (this.Y0 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            e6dVar.setEnabled(z2);
            if (this.Y0 != null) {
                this.L0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int M = (bm.M(9.0f) + ((FrameLayout.LayoutParams) this.L0[1].getLayoutParams()).width) / 2;
            e6d e6dVar2 = this.L0[0];
            Property property = View.ALPHA;
            if (this.Y0 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(e6dVar2, property, f3));
            e6d e6dVar3 = this.L0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.Y0 != null) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(e6dVar3, property2, f2));
            e6d e6dVar4 = this.L0[1];
            if (this.Y0 == null) {
                f4 = -M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(e6dVar4, property2, f4));
            animatorSet.setInterpolator(f73.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new f0c(this));
            animatorSet.start();
            return;
        }
        if (this.Y0 == null && (this.D1 instanceof b7d)) {
            this.L0[2].a(false, true);
        }
        e6d[] e6dVarArr = this.L0;
        if (this.Y0 != null) {
            c = 2;
        } else {
            c = 0;
        }
        e6dVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        e6d e6dVar5 = this.L0[2];
        Property property3 = View.ALPHA;
        if (this.Y0 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(e6dVar5, property3, f);
        e6d e6dVar6 = this.L0[0];
        if (this.Y0 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(e6dVar6, property3, f3));
        animatorSet2.addListener(new e0c(this));
        animatorSet2.setInterpolator(f73.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    public final void s1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0c.s1(boolean):void");
    }

    @Override
    public final void setResourceProvider(ayb aybVar) {
        this.a.a = aybVar;
    }

    public final void t1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof ia8) {
                ((ia8) childAt).w(true);
            }
        }
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }

    public y0c(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new a0c(this);
        this.d = true;
        this.n = 1;
        sxb sxbVar = new sxb(this, 0, false);
        this.T = sxbVar;
        sxb sxbVar2 = new sxb(this, 0, true);
        this.U = sxbVar2;
        sxb sxbVar3 = new sxb(this, 1, false);
        this.V = sxbVar3;
        sxb sxbVar4 = new sxb(this, 1, true);
        this.W = sxbVar4;
        this.Z = -1;
        this.a0 = new mzb(this, (byte) 0);
        this.y0 = new o0c[2];
        this.N0 = new FrameLayout[2];
        this.O0 = new TextView[2];
        this.P0 = new TextView[2];
        this.Q0 = new FrameLayout[2];
        this.X0 = new HashMap();
        this.n1 = 0.5f;
        this.p1 = 0.0f;
        this.u1 = PorterDuff.Mode.SRC_IN;
        this.A1 = 1.0f;
        this.I1 = "640_360";
        this.J1 = 1920;
        this.M1 = true;
        this.U1 = new iz4(getParentActivity(), new a09(this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof b7d) {
            b7d b7dVar = (b7d) obj;
            this.G1 = b7dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = b7dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = b7dVar.h;
                this.n1 = f;
                if (f < 0.0f && !eyb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        sxbVar.v = true;
        sxbVar3.v = true;
        sxbVar2.v = true;
        sxbVar4.v = true;
    }

    public y0c(dyb dybVar) {
        this(dybVar, false, 0, false, false);
    }
}
