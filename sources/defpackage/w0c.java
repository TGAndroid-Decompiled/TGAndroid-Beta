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
public class w0c extends e implements it3, nv7 {
    public FrameLayout A0;
    public float A1;
    public FrameLayout B0;
    public n0c B1;
    public vm5 C0;
    public n0c C1;
    public AnimatorSet D0;
    public Object D1;
    public final int E;
    public uzb E0;
    public Bitmap E1;
    public final int F;
    public wzb F0;
    public boolean F1;
    public final int G;
    public wzb G0;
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
    public v0c K1;
    public final long L;
    public c6d[] L0;
    public long L1;
    public final long M;
    public c6d[] M0;
    public boolean M1;
    public final long N;
    public final FrameLayout[] N0;
    public boolean N1;
    public final float O;
    public final TextView[] O0;
    public boolean O1;
    public final String P;
    public final TextView[] P0;
    public db9 P1;
    public final int Q;
    public final FrameLayout[] Q0;
    public t7 Q1;
    public long R;
    public syb R0;
    public ValueAnimator R1;
    public pa5 S;
    public u0c S0;
    public ai8 S1;
    public final qxb T;
    public nb6 T0;
    public vzb T1;
    public final qxb U;
    public vl5 U0;
    public final hz4 U1;
    public final qxb V;
    public k01 V0;
    public boolean V1;
    public final qxb W;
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
    public final yzb a;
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
    public final byb g0;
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
    public nsc l0;
    public int l1;
    public ValueAnimator l2;
    public n4b m0;
    public int m1;
    public int n;
    public UndoView n0;
    public float n1;
    public FrameLayout o0;
    public float o1;
    public dg9 p0;
    public float p1;
    public t82 q0;
    public float q1;
    public Drawable r;
    public vt4 r0;
    public o0c r1;
    public int s;
    public ab7 s0;
    public ip2 s1;
    public boolean t0;
    public AnimatorSet t1;
    public a u0;
    public final PorterDuff.Mode u1;
    public m7 v0;
    public int v1;
    public final ayb w;
    public szb w0;
    public df0 w1;
    public boolean x;
    public s0c x0;
    public p6d x1;
    public final int y;
    public final m0c[] y0;
    public Bitmap y1;
    public m0c z0;
    public Bitmap z1;

    public w0c(byb bybVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        ayb i2;
        this.a = new yzb(this);
        this.d = true;
        this.n = 1;
        qxb qxbVar = new qxb(this, 0, false);
        this.T = qxbVar;
        qxb qxbVar2 = new qxb(this, 0, true);
        this.U = qxbVar2;
        qxb qxbVar3 = new qxb(this, 1, false);
        this.V = qxbVar3;
        qxb qxbVar4 = new qxb(this, 1, true);
        this.W = qxbVar4;
        this.Z = -1;
        this.a0 = new kzb(this, (byte) 0);
        this.y0 = new m0c[2];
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
        this.U1 = new hz4(getParentActivity(), new zz8(this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = i;
        this.h0 = z3;
        this.g0 = bybVar;
        this.j0 = z;
        this.i0 = z2;
        if (i == 1) {
            i2 = bybVar.i(!z2);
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
            i2 = bybVar.i(false);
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
            cyb.M = cyb.A0();
            cyb.O = true;
            cyb.P = true;
            cyb.q(bybVar, false, false);
        }
        rv7.e().k(rv7.z4, new Object[0]);
        qxbVar.v = true;
        qxbVar3.v = true;
        qxbVar2.v = true;
        qxbVar4.v = true;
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
        m0c m0cVar = this.z0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(m0cVar, View.SCALE_X, this.A1), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, this.A1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(m0cVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.z0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.z0, View.TRANSLATION_Y, 0.0f));
        }
        this.D0.setInterpolator(f73.g);
        this.D0.addListener(new b0c(this, (byte) 1));
        this.D0.start();
    }

    public final void P0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0c.P0(boolean):void");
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
        cyb.o();
        rv7.e().n(this, rv7.E4);
        ayb aybVar = this.w;
        if (b == 1) {
            if (this.i0) {
                aybVar.c = this.y;
                aybVar.d = this.E;
                aybVar.e = this.F;
                aybVar.f = this.G;
                aybVar.g = this.H;
                aybVar.h = this.I;
                aybVar.i = this.J;
                aybVar.j = this.K;
                aybVar.k = this.L;
                aybVar.l = this.M;
                aybVar.m = this.N;
                aybVar.n = this.Q;
                aybVar.o = this.P;
                aybVar.p = this.O;
            }
            cyb.x1(this.g0, false, true, false, false, false);
        } else {
            if (aybVar != null) {
                cyb.x1(this.g0, false, this.j0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).V(false, false);
            if (this.j0) {
                byb bybVar = this.g0;
                if (bybVar.b != null && cyb.H.get(bybVar.k()) == null) {
                    new File(bybVar.b).delete();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0c.S0(boolean):boolean");
    }

    public final void T0() {
        int themedColor;
        c72 c72Var = this.e;
        int i = 0;
        if (c72Var != null) {
            c72Var.I(getThemedColor(cyb.A8));
            this.e.O(getThemedColor(cyb.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(cyb.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        uzb uzbVar = this.E0;
        if (uzbVar != null) {
            uzbVar.invalidate();
        }
        if (this.r1 != null) {
            fr5 fr5Var = this.parentLayout;
            if (fr5Var != null && fr5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().H(getThemedColor(cyb.b5));
                if (this.b == 2 && this.L1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(cyb.b5));
            }
        }
        if (this.L0 != null) {
            int i2 = 0;
            while (true) {
                c6d[] c6dVarArr = this.L0;
                if (i2 >= c6dVarArr.length) {
                    break;
                }
                c6d c6dVar = c6dVarArr[i2];
                if (c6dVar != null) {
                    c6dVar.invalidate();
                }
                i2++;
            }
        }
        if (this.M0 != null) {
            while (true) {
                c6d[] c6dVarArr2 = this.M0;
                if (i >= c6dVarArr2.length) {
                    break;
                }
                c6d c6dVar2 = c6dVarArr2[i];
                if (c6dVar2 != null) {
                    c6dVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.g2;
        if (textView != null) {
            ezb.X(textView, cyb.A6, this.a);
        }
        p pVar = this.X;
        if (pVar != null) {
            pVar.invalidate();
        }
        vt4 vt4Var = this.r0;
        if (vt4Var != null) {
            vt4Var.updateColors();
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
        arrayList.add(new gzb(this.l0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.m8));
        arrayList.add(new gzb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.w8));
        arrayList.add(new gzb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.x8));
        arrayList.add(new gzb(this.u0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.A8));
        arrayList.add(new gzb(this.u0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.y8));
        p pVar = this.X;
        if (pVar != null) {
            t7 t7Var = pVar.J;
            EditTextBoldCursor[] editTextBoldCursorArr = pVar.F;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new gzb(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.F6));
                arrayList.add(new gzb(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.e6));
                arrayList.add(new gzb(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.f6));
            }
            arrayList.add(new gzb(pVar.G, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.C5));
            if (t7Var != null) {
                b20 b20Var2 = new b20(pVar, (byte) 5);
                arrayList.add(new gzb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, cyb.A6));
                arrayList.add(new gzb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, cyb.y8));
                arrayList.add(new gzb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, cyb.z8));
                arrayList.add(new gzb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var2, cyb.A8));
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
            qxb qxbVar = this.T;
            qxb qxbVar2 = this.V;
            arrayList.add(new gzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{qxbVar, qxbVar2}, (fzb) null, cyb.ob));
            arrayList.add(new gzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{qxbVar, qxbVar2}, (fzb) null, cyb.pb));
            arrayList.add(new gzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, new Drawable[]{qxbVar, qxbVar2}, (fzb) null, cyb.qb));
            arrayList.add(new gzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Hd));
            arrayList.add(new gzb(this.w0, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((gzb) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    public final boolean W0(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0c.W0(int):boolean");
    }

    public boolean X0() {
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && fr5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void Y0() {
        float f;
        ai8 ai8Var = this.S1;
        if (ai8Var != null) {
            ai8Var.invalidate();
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
                c6d[] c6dVarArr = this.L0;
                if (i3 >= c6dVarArr.length) {
                    break;
                }
                c6d c6dVar = c6dVarArr[i3];
                if (c6dVar != null) {
                    if (this.O1) {
                        f = this.p1 * this.q1;
                    } else {
                        f = 0.0f;
                    }
                    c6dVar.setDimAmount(f);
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
        n0c n0cVar = this.B1;
        if (n0cVar != null) {
            n0cVar.invalidate();
        }
        n0c n0cVar2 = this.C1;
        if (n0cVar2 != null) {
            n0cVar2.invalidate();
        }
        uzb uzbVar = this.E0;
        if (uzbVar != null) {
            uzbVar.invalidate();
        }
    }

    public final void Z0(ii1 ii1Var) {
        if (getParentActivity() == null) {
            return;
        }
        bb6 bb6Var = new bb6(23, this.currentAccount, this.a, getParentActivity(), this);
        bb6Var.m1(ii1Var);
        bb6Var.l1(this.X1, true);
        bb6Var.n1(this.L1);
        if (!X0()) {
            bb6Var.H2 = new kzb(this, (byte) 1);
        }
        showDialog(bb6Var);
    }

    public final void a1() {
        ayb i;
        byb bybVar = cyb.M;
        if (bybVar == null) {
            return;
        }
        int i2 = bybVar.a0;
        if (i2 >= 0) {
            i = (ayb) bybVar.b0.get(i2);
        } else {
            i = bybVar.i(false);
        }
        if (this.w != null) {
            c1();
            cyb.x1(this.g0, true, false, false, false, false);
            if (cyb.M != null) {
                cyb.O = false;
                cyb.P = false;
                cyb.M = null;
            }
            cyb.q(this.g0, true, this.h0);
            ((ActionBarLayout) this.parentLayout).V(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).V(false, false);
            File file = new File(this.g0.b);
            byb bybVar2 = this.g0;
            cyb.r(file, bybVar2.a, bybVar2.G, false);
            lj7.s1(this.g0.F).J4(this.g0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.g0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            rv7.e().k(rv7.u4, bybVar, i, Boolean.valueOf(this.j0));
        }
        cyb.L1(eVar);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.c5));
        hashSet.add(Integer.valueOf(cyb.b5));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.Yb));
        hashSet.add(Integer.valueOf(cyb.Zd));
        hashSet.add(Integer.valueOf(cyb.dc));
        hashSet.add(Integer.valueOf(cyb.Yd));
        hashSet.add(Integer.valueOf(cyb.Qb));
        hashSet.add(Integer.valueOf(cyb.Ld));
        hashSet.add(Integer.valueOf(cyb.Ob));
        hashSet.add(Integer.valueOf(cyb.Jd));
        hashSet.add(Integer.valueOf(cyb.Lb));
        hashSet.add(Integer.valueOf(cyb.Fd));
        hashSet.add(Integer.valueOf(cyb.dd));
        hashSet.add(Integer.valueOf(cyb.xb));
        hashSet.add(Integer.valueOf(cyb.wb));
        hashSet.add(Integer.valueOf(cyb.vb));
        hashSet.add(Integer.valueOf(cyb.ub));
        hashSet.add(Integer.valueOf(cyb.Qc));
        hashSet.add(Integer.valueOf(cyb.Pc));
        hashSet.add(Integer.valueOf(cyb.nb));
        hashSet.add(Integer.valueOf(cyb.mb));
        hashSet.add(Integer.valueOf(cyb.lb));
        hashSet.add(Integer.valueOf(cyb.na));
        hashSet.add(Integer.valueOf(cyb.Oc));
        hashSet.add(Integer.valueOf(cyb.la));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.Ej));
        hashSet.add(Integer.valueOf(cyb.Cj));
        hashSet.add(Integer.valueOf(cyb.De));
        hashSet.add(Integer.valueOf(cyb.Ee));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.v8));
    }

    public final void b1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        ayb aybVar = this.w;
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
                        if (aybVar != null && (str = aybVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.Y0 = tL_wallPaper2;
                            h1(false);
                            p1();
                        } else if (aybVar == null) {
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
            u0c u0cVar = this.S0;
            if (u0cVar != null) {
                u0cVar.f();
            }
            zl7.a0(this.currentAccount).t1(1, tL_wallPapers.wallpapers);
        }
        if (this.Y0 == null && aybVar != null && !TextUtils.isEmpty(aybVar.o)) {
            TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = aybVar.o;
            getwallpaper.wallpaper = tL_inputWallPaperSlug;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(getwallpaper, new qzb(this, (byte) 0)), this.classGuid);
        }
    }

    public final void c1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        ayb aybVar = this.w;
        if (aybVar != null && !TextUtils.isEmpty(aybVar.o) && (tL_wallPaper = this.Y0) != null && tL_wallPaper.document != null) {
            try {
                wf4.H(this.currentAccount);
                l6d.e(yo5.c(aybVar.o), new aib(wf4.L(this.Y0.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                bg4.g(th, true);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0c.createView(android.content.Context):android.view.View");
    }

    public final void d1() {
        e1(2, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        if (i == rv7.s3) {
            if (this.L1 == ((Long) objArr[2]).longValue()) {
                this.X1 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                n1(true);
            }
        } else if (i == rv7.n4) {
            dg9 dg9Var = this.p0;
            if (dg9Var != null) {
                int childCount = dg9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.p0.getChildAt(i3);
                    if (childAt instanceof ki3) {
                        ((ki3) childAt).i0(0, true);
                    }
                }
            }
        } else if (i == rv7.o4) {
            szb szbVar = this.w0;
            if (szbVar != null) {
                szbVar.m1();
            }
        } else if (i == rv7.E4) {
            if (this.v0 != null) {
                h1(true);
            }
        } else if (i == rv7.k4) {
            Object obj = this.D1;
            if (obj instanceof a7d) {
                a7d a7dVar = (a7d) obj;
                if (a7dVar.a == null) {
                    a7dVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == rv7.j4) {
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
                        ayb aybVar = this.w;
                        if (aybVar != null && (str = aybVar.o) != null && str.equals(wallPaper.slug)) {
                            this.Y0 = (TLRPC.TL_wallPaper) wallPaper;
                            h1(false);
                            p1();
                        } else if (aybVar == null) {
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
                u0c u0cVar = this.S0;
                if (u0cVar != null) {
                    u0cVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
                    if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                        j = py6.r(j, wallPaper2.id);
                    }
                }
                TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
                getwallpapers.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new qzb(this, (byte) 1)), this.classGuid);
            } else if (i == rv7.z5 && this.L1 != 0) {
                finishFragment();
            }
        }
    }

    public final void e1(int i, boolean z) {
        ayb aybVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.t1 == null && (aybVar = this.w) != null) {
            if (z && i == 2 && (cyb.b1() || aybVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = hi6.M0(2131752525, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (cyb.b1() && (!cyb.b1() || cyb.I.j0.d == 0)) {
                    deVar.U = hi6.M0(2131752504, null);
                    alertDialog$Builder.j(hi6.M0(2131752527, null), new mzb(this, (byte) 7));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                } else {
                    deVar.U = hi6.M0(2131752524, null);
                    alertDialog$Builder.j(hi6.M0(2131745757, null), new mzb(this, (byte) 5));
                    alertDialog$Builder.g(hi6.M0(2131751730, null), new mzb(this, (byte) 6));
                }
                showDialog(deVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(hi6.M0(2131751973, null));
                        if (aybVar.f != 0) {
                            if (aybVar.h != 0) {
                                i8 = 4;
                            } else if (aybVar.g != 0) {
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
                        this.X.e(aybVar.h, 3);
                        this.X.e(aybVar.g, 2);
                        this.X.e(aybVar.f, 1);
                        p pVar2 = this.X;
                        int i10 = aybVar.e;
                        if (i10 == 0) {
                            i10 = aybVar.c;
                        }
                        pVar2.e(i10, 0);
                        this.M0[1].b(0, aybVar.e);
                        this.M0[1].b(1, aybVar.f);
                        this.M0[1].b(2, aybVar.g);
                        this.M0[1].b(3, aybVar.h);
                        if (aybVar.g != 0) {
                            s0c s0cVar = this.x0;
                            if (i9 == 1) {
                                s0cVar.i(0);
                            } else {
                                s0cVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.x0.s(0);
                        }
                        this.w0.B0(0, bm.M(60.0f), null);
                        k1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(hi6.M0(2131751975, null));
                    int themedColor = getThemedColor(cyb.ye);
                    int i11 = cyb.ze;
                    if (cyb.d1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = cyb.Ae;
                    if (cyb.d1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = cyb.Be;
                    if (cyb.d1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = aybVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = aybVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = aybVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) aybVar.j;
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
                    if (i2 != 1 && aybVar.g != 0) {
                        this.x0.g(0);
                    } else {
                        this.x0.i(0);
                    }
                    this.w0.B0(0, bm.M(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(hi6.M0(2131751974, null));
                if (aybVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                p pVar8 = this.X;
                W0(1);
                pVar8.f(1, 2, i3, false);
                this.X.e(aybVar.c, 0);
                int i18 = aybVar.d;
                if (i18 != 0) {
                    this.X.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && aybVar.g != 0)) {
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
        m0c[] m0cVarArr = this.y0;
        m0c m0cVar = m0cVarArr[0];
        m0c m0cVar2 = m0cVarArr[1];
        m0cVarArr[0] = m0cVar2;
        m0cVarArr[1] = m0cVar;
        this.v0.removeView(m0cVar2);
        this.v0.addView(m0cVarArr[0], this.v0.indexOfChild(m0cVarArr[1]) + 1);
        m0c m0cVar3 = m0cVarArr[0];
        this.z0 = m0cVar3;
        m0cVar3.setBackground(m0cVarArr[1].getBackground());
        this.z0.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
        s1(false);
        q1();
        m0cVarArr[1].setVisibility(0);
        m0cVarArr[1].setAlpha(1.0f);
        this.z0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.e2 = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 15));
        this.e2.addListener(new b0c(this, (byte) 0));
        this.e2.setInterpolator(f73.f);
        this.e2.setDuration(300L);
        this.e2.start();
        this.z0.getImageReceiver().t1 = (short) 300;
        this.z0.getImageReceiver().Z(st5.b(tL_wallPaper2.document), this.I1, null, null, null, tL_wallPaper2.document.size, "jpg", tL_wallPaper2, 1);
        this.z0.f();
        this.Y0 = tL_wallPaper2;
        this.G1 = this.L0[2].w;
        p1();
    }

    public final void g1(int i, int i2, boolean z) {
        xn7 xn7Var;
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
                c6d[] c6dVarArr = this.L0;
                if (i3 >= c6dVarArr.length) {
                    break;
                }
                c6d c6dVar = c6dVarArr[i3];
                if (c6dVar != null) {
                    c6dVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.e1 != 0) {
            if (this.V0 != null && cyb.I.o()) {
                this.V0.setTwoSided(true);
            }
            Drawable background = this.z0.getBackground();
            if (background instanceof xn7) {
                xn7Var = (xn7) background;
            } else {
                xn7Var = new xn7();
                xn7Var.t(this.z0);
                if (this.F1) {
                    xn7Var.p(false);
                }
            }
            xn7 xn7Var2 = xn7Var;
            xn7Var2.q(true, this.b1, this.d1, this.e1, this.f1);
            this.z0.setBackground(xn7Var2);
            this.l1 = xn7.g(this.b1, this.d1, this.e1, this.f1);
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
        int i4 = cyb.Wc;
        boolean d1 = cyb.d1(i4);
        yzb yzbVar = this.a;
        if (d1 && !(this.z0.getBackground() instanceof xn7)) {
            if (cyb.q0() instanceof xn7) {
                getThemedColor(i4);
                yzbVar.l(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
            }
        } else {
            yzbVar.l(this.z0.getBackground(), this.z0.getBackground(), Float.valueOf(this.n1));
        }
        ImageView imageView = this.H0;
        if (imageView != null) {
            ezb.s(imageView, cyb.Tc, yzbVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.I0;
        if (imageView2 != null) {
            ezb.s(imageView2, cyb.Tc, yzbVar, PorterDuff.Mode.MULTIPLY);
        }
        m0c m0cVar = this.z0;
        if (m0cVar != null) {
            m0cVar.getImageReceiver().p1 = new PorterDuffColorFilter(this.l1, this.u1);
            this.z0.getImageReceiver().setAlpha(Math.abs(this.n1));
            this.z0.invalidate();
            if (cyb.I.o() && (this.z0.getBackground() instanceof xn7)) {
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setTwoSided(true);
                }
                if (this.n1 < 0.0f) {
                    this.z0.getImageReceiver().W(((xn7) this.z0.getBackground()).h);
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
        szb szbVar = this.w0;
        if (szbVar != null) {
            szbVar.m1();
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
    public final yxb getResourceProvider() {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0c.h1(boolean):void");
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
        uha uhaVar = this.a.c.a[0];
        Bitmap bitmap = uhaVar.g;
        float f2 = 0.0f;
        if (bitmap != null && uhaVar.h == null) {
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
            SharedPreferences e1 = lj7.e1();
            if (!e1.getBoolean("bganimationhint", false)) {
                if (this.C0 == null) {
                    vm5 vm5Var = new vm5(getParentActivity(), 8);
                    this.C0 = vm5Var;
                    vm5Var.setShowingDuration(5000L);
                    this.C0.setAlpha(0.0f);
                    this.C0.setVisibility(4);
                    this.C0.setText(hi6.M0(2131753737, null));
                    this.C0.setExtraTranslationY(bm.M(6.0f));
                    this.m0.addView(this.C0, h3f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                bm.g3(new gsb(this, e1, (byte) 4), 500L);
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
            c6d[] c6dVarArr = this.L0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            c6dVarArr[c].setVisibility(0);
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
                    szb szbVar = this.w0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -bm.M(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(szbVar, property, f8));
                    c6d c6dVar = this.L0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(c6dVar, property2, f9));
                    c6d c6dVar2 = this.L0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(c6dVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    bm.w1(this.X.F[1]);
                } else if (b == 2) {
                    szb szbVar2 = this.w0;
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
                    arrayList2.add(ObjectAnimator.ofFloat(szbVar2, property3, M + i4));
                    c6d c6dVar3 = this.L0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(c6dVar3, property4, f7));
                    c6d c6dVar4 = this.L0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(c6dVar4, property4, f13));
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
                szb szbVar3 = this.w0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(szbVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                c6d c6dVar5 = this.L0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(c6dVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.L0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.z0, property6, 1.0f));
            }
            this.t1.playTogether(arrayList2);
            this.t1.addListener(new e0c(this, z, i3, i, z3));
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
                szb szbVar4 = this.w0;
                if (i == 1) {
                    f4 = -bm.M(21.0f);
                } else {
                    f4 = 0.0f;
                }
                szbVar4.setTranslationY(f4);
                c6d c6dVar6 = this.L0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                c6dVar6.setAlpha(f5);
                c6d c6dVar7 = this.L0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                c6dVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                bm.w1(this.X.F[1]);
            } else if (b == 2) {
                szb szbVar5 = this.w0;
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
                szbVar5.setTranslationY(M2 + i2);
                c6d c6dVar8 = this.L0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                c6dVar8.setAlpha(f2);
                c6d c6dVar9 = this.L0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                c6dVar9.setAlpha(f3);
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
        c6d[] c6dVarArr2 = this.L0;
        if (!z3) {
            c3 = 2;
        }
        c6dVarArr2[c3].setVisibility(4);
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
        this.l2.addListener(new b0c(this, (byte) 4));
        this.l2.setDuration(400L);
        this.l2.setInterpolator(dw3.e);
        this.l2.start();
        frameLayout.addView(this.j2, new ViewGroup.LayoutParams(-1, -1));
        bm.f3(new kzb(this, (byte) 2));
    }

    public final void n1(boolean z) {
        int i = (this.L1 > 0L ? 1 : (this.L1 == 0L ? 0 : -1));
        if (i > 0) {
            this.B1.c(hi6.M0(2131754197, null));
        } else if (i < 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.L1));
            n0c n0cVar = this.B1;
            if (M0 != null) {
                n0cVar.c(hi6.a0(null, null, 2131754198, M0.title));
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
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) hi6.G(U0(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.B1.b(spannableStringBuilder, z);
                    return;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.X1;
                if (tL_premium_boostsStatus2 == null) {
                    if (this.L1 < 0 && !this.V1 && !this.W1 && tL_premium_boostsStatus2 == null) {
                        this.V1 = true;
                        getMessagesController().G0().a(this.L1, new nzb(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.B1.b(null, z);
                return;
            }
            n0cVar.c(hi6.a0(null, null, 2131754198, hi6.M0(2131754900, null).toLowerCase()));
        } else {
            this.B1.c(hi6.M0(2131754199, null));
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
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && fr5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().H(getThemedColor(cyb.b5));
            if (this.b == 2 && this.L1 != 0) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.s3);
        rv7.e().b(this, rv7.n4);
        rv7.e().b(this, rv7.o4);
        getNotificationCenter().b(this, rv7.z5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            rv7.e().b(this, rv7.E4);
        }
        if (b == 2 || b == 1) {
            cyb.N = true;
        }
        if (b == 0 && this.w == null) {
            this.G1 = cyb.f0;
        } else {
            Point point = bm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / bm.p));
            sb.append("_");
            this.I1 = ps9.k(sb, (int) (max / bm.p), "_f");
            this.J1 = Math.max(point.x, point.y);
            rv7.e().b(this, rv7.k4);
            rv7.e().b(this, rv7.j4);
            this.v1 = kt3.q(this.currentAccount).k();
            if (this.W0 == null) {
                this.W0 = new ArrayList();
                zl7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        rv7.f(this.currentAccount).n(this, rv7.s3);
        rv7.e().n(this, rv7.n4);
        rv7.e().n(this, rv7.o4);
        getNotificationCenter().n(this, rv7.z5);
        n4b n4bVar = this.m0;
        if (n4bVar != null && this.S != null) {
            n4bVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.S);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.r1 == null) {
            bm.f3(new gxa((byte) 10));
        }
        int i = rv7.E4;
        if (b == 2) {
            Bitmap bitmap = this.y1;
            if (bitmap != null) {
                bitmap.recycle();
                this.y1 = null;
            }
            this.a.l(null, null, null);
            rv7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            rv7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            rv7.e().n(this, rv7.k4);
            rv7.e().n(this, rv7.j4);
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
        cyb.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.q0;
        if (t82Var != null) {
            t82Var.f();
        }
        s0c s0cVar = this.x0;
        if (s0cVar != null) {
            s0cVar.f();
        }
        if (this.G1) {
            this.x1.b(true);
        }
        cyb.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            T0();
            try {
                nsc nscVar = this.l0;
                if (nscVar != null) {
                    bm.z3(nscVar, getThemedColor(cyb.m8));
                }
                k01 k01Var = this.V0;
                if (k01Var != null) {
                    k01Var.setOuterColor(getThemedColor(cyb.Ej));
                    this.V0.invalidate();
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.l(null, null, null);
            rv7.e().k(rv7.E4, new Object[0]);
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
            if (obj instanceof xu6) {
                xu6 xu6Var = (xu6) obj;
                TLRPC.Photo photo = xu6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize x = wf4.x(photo.sizes, this.J1, true, null, false);
                    wf4.H(this.currentAccount);
                    file = wf4.L(x, null, true, true);
                    str = wf4.s(null, x);
                    i = x.size;
                } else {
                    file = rt5.w(xu6Var.C);
                    str = file.getName();
                    i = xu6Var.G;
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
            String s = wf4.s(null, tL_wallPaper.document);
            if (!TextUtils.isEmpty(s)) {
                wf4.H(this.currentAccount);
                File L = wf4.L(tL_wallPaper.document, null, true, true);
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
            kt3.q(i2).v(this);
            this.z0.invalidate();
            if (b == 2) {
                if (j != 0 && this.L1 == 0) {
                    this.u0.setSubtitle(bm.j0(j, false, false));
                } else {
                    this.u0.setSubtitle(null);
                }
            }
        } else {
            kt3.q(i2).a(str, null, this);
            if (b == 2 && this.L1 == 0) {
                this.u0.setSubtitle(hi6.M0(2131748496, null));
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
            n0c n0cVar = this.B1;
            if (n0cVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                n0cVar.setAlpha(f);
            }
            n0c n0cVar2 = this.C1;
            if (n0cVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                n0cVar2.setAlpha(f3);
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
            if (this.z0.getBackground() instanceof xn7) {
                this.z0.getImageReceiver().W(((xn7) this.z0.getBackground()).h);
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
            c6d c6dVar = this.L0[0];
            if (this.Y0 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            c6dVar.setEnabled(z2);
            if (this.Y0 != null) {
                this.L0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int M = (bm.M(9.0f) + ((FrameLayout.LayoutParams) this.L0[1].getLayoutParams()).width) / 2;
            c6d c6dVar2 = this.L0[0];
            Property property = View.ALPHA;
            if (this.Y0 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(c6dVar2, property, f3));
            c6d c6dVar3 = this.L0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.Y0 != null) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(c6dVar3, property2, f2));
            c6d c6dVar4 = this.L0[1];
            if (this.Y0 == null) {
                f4 = -M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(c6dVar4, property2, f4));
            animatorSet.setInterpolator(f73.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new d0c(this));
            animatorSet.start();
            return;
        }
        if (this.Y0 == null && (this.D1 instanceof z6d)) {
            this.L0[2].a(false, true);
        }
        c6d[] c6dVarArr = this.L0;
        if (this.Y0 != null) {
            c = 2;
        } else {
            c = 0;
        }
        c6dVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        c6d c6dVar5 = this.L0[2];
        Property property3 = View.ALPHA;
        if (this.Y0 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c6dVar5, property3, f);
        c6d c6dVar6 = this.L0[0];
        if (this.Y0 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(c6dVar6, property3, f3));
        animatorSet2.addListener(new c0c(this));
        animatorSet2.setInterpolator(f73.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    public final void s1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w0c.s1(boolean):void");
    }

    @Override
    public final void setResourceProvider(yxb yxbVar) {
        this.a.a = yxbVar;
    }

    public final void t1() {
        int childCount = this.R0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.R0.getChildAt(i);
            if (childAt instanceof ha8) {
                ((ha8) childAt).w(true);
            }
        }
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }

    public w0c(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new yzb(this);
        this.d = true;
        this.n = 1;
        qxb qxbVar = new qxb(this, 0, false);
        this.T = qxbVar;
        qxb qxbVar2 = new qxb(this, 0, true);
        this.U = qxbVar2;
        qxb qxbVar3 = new qxb(this, 1, false);
        this.V = qxbVar3;
        qxb qxbVar4 = new qxb(this, 1, true);
        this.W = qxbVar4;
        this.Z = -1;
        this.a0 = new kzb(this, (byte) 0);
        this.y0 = new m0c[2];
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
        this.U1 = new hz4(getParentActivity(), new zz8(this, (byte) 19));
        this.V1 = false;
        this.W1 = false;
        this.b = (byte) 2;
        this.D1 = obj;
        this.E1 = bitmap;
        this.F1 = z;
        if (obj instanceof z6d) {
            z6d z6dVar = (z6d) obj;
            this.G1 = z6dVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = z6dVar.g;
            this.Y0 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = z6dVar.h;
                this.n1 = f;
                if (f < 0.0f && !cyb.I.o()) {
                    this.n1 *= -1.0f;
                }
            }
        }
        qxbVar.v = true;
        qxbVar3.v = true;
        qxbVar2.v = true;
        qxbVar4.v = true;
    }

    public w0c(byb bybVar) {
        this(bybVar, false, 0, false, false);
    }
}
