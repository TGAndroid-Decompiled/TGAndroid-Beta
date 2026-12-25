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
import org.telegram.tlgen.TLMethod_account_getWallPaper;
import org.telegram.tlgen.TLMethod_account_getWallPapers;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.q;
public class y9c extends e implements ex3, r28 {
    public u9c A0;
    public hid A1;
    public final o9c[] B0;
    public Bitmap B1;
    public o9c C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public p9c E1;
    public ts5 F0;
    public p9c F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public v8c H0;
    public Bitmap H1;
    public final int I;
    public x8c I0;
    public boolean I1;
    public final int J;
    public x8c J0;
    public boolean J1;
    public final int K;
    public ImageView K0;
    public boolean K1;
    public final int L;
    public ImageView L0;
    public String L1;
    public final boolean M;
    public AnimatorSet M0;
    public int M1;
    public final long N;
    public AnimatorSet N0;
    public x9c N1;
    public final long O;
    public thd[] O0;
    public long O1;
    public final long P;
    public thd[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public vi9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public t7 T1;
    public long U;
    public t7c U0;
    public ValueAnimator U1;
    public mg5 V;
    public w9c V0;
    public hp8 V1;
    public final r6c W;
    public bi6 W0;
    public w8c W1;
    public final r6c X;
    public tr5 X0;
    public final n45 X1;
    public final r6c Y;
    public y11 Y0;
    public boolean Y1;
    public final r6c Z;
    public ArrayList Z0;
    public boolean Z1;
    public final z8c a;
    public q a0;
    public final HashMap a1;
    public TL_stories.TL_premium_boostsStatus a2;
    public final byte b;
    public int b0;
    public TLRPC.TL_wallPaper b1;
    public float b2;
    public Scroller c;
    public int c0;
    public TLRPC.TL_wallPaper c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public TLRPC.TL_wallPaper d1;
    public float d2;
    public a92 e;
    public boolean e0;
    public int e1;
    public float e2;
    public t7 f;
    public cb1 f0;
    public int f1;
    public boolean f2;
    public FrameLayout g0;
    public int g1;
    public int g2;
    public TextView h;
    public TextView h0;
    public int h1;
    public ValueAnimator h2;
    public TextView i0;
    public int i1;
    public boolean i2;
    public final c7c j0;
    public int j1;
    public TextView j2;
    public final boolean k0;
    public int k1;
    public WeakReference k2;
    public final boolean l0;
    public int l1;
    public BitmapDrawable l2;
    public final boolean m0;
    public int m1;
    public ik1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public y3d o0;
    public int o1;
    public ValueAnimator o2;
    public b9c p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public un9 s0;
    public float s1;
    public ra2 t0;
    public float t1;
    public uy4 u0;
    public q9c u1;
    public qh7 v0;
    public nr2 v1;
    public final b7c w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public m7 y0;
    public int y1;
    public t8c z0;
    public og0 z1;

    public y9c(c7c c7cVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        b7c i2;
        this.a = new z8c(this);
        this.d = true;
        this.n = 1;
        r6c r6cVar = new r6c(this, 0, false);
        this.W = r6cVar;
        r6c r6cVar2 = new r6c(this, 0, true);
        this.X = r6cVar2;
        r6c r6cVar3 = new r6c(this, 1, false);
        this.Y = r6cVar3;
        r6c r6cVar4 = new r6c(this, 1, true);
        this.Z = r6cVar4;
        this.c0 = -1;
        this.d0 = new l8c(this, (byte) 0);
        this.B0 = new o9c[2];
        this.Q0 = new FrameLayout[2];
        this.R0 = new TextView[2];
        this.S0 = new TextView[2];
        this.T0 = new FrameLayout[2];
        this.a1 = new HashMap();
        this.q1 = 0.5f;
        this.s1 = 0.0f;
        this.x1 = PorterDuff.Mode.SRC_IN;
        this.D1 = 1.0f;
        this.L1 = "640_360";
        this.M1 = 1920;
        this.P1 = true;
        this.X1 = new n45(getParentActivity(), new r29(this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = c7cVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = c7cVar.i(!z2);
            this.w = i2;
            if (i2 != null) {
                this.d = false;
                this.y = i2.c;
                this.H = i2.d;
                this.I = i2.e;
                this.J = i2.f;
                this.K = i2.g;
                this.L = i2.h;
                this.M = i2.i;
                this.N = i2.j;
                this.O = i2.k;
                this.P = i2.l;
                this.Q = i2.m;
                this.R = i2.p;
                this.S = i2.o;
                this.T = i2.n;
            }
        } else {
            if (i == 0) {
                this.d = false;
            }
            i2 = c7cVar.i(false);
            this.w = i2;
            if (i2 != null) {
                this.b1 = i2.s;
            }
        }
        if (i2 != null) {
            this.J1 = i2.q;
            if (!TextUtils.isEmpty(i2.o)) {
                this.q1 = i2.p;
            }
            d7c.M = d7c.B0();
            d7c.O = true;
            d7c.P = true;
            d7c.q(c7cVar, false, false);
        }
        v28.e().k(v28.D4, new Object[0]);
        r6cVar.v = true;
        r6cVar3.v = true;
        r6cVar2.v = true;
        r6cVar4.v = true;
    }

    public final void A1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof nh8) {
                ((nh8) childAt).w(true);
            }
        }
    }

    @Override
    public final void G(boolean z) {
        w1();
    }

    @Override
    public final void S(String str) {
        w1();
    }

    public final void V0() {
        AnimatorSet animatorSet = this.G0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G0 = animatorSet2;
        boolean z = this.J1;
        o9c o9cVar = this.C0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(o9cVar, View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(o9cVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(k93.g);
        this.G0.addListener(new d9c(this, (byte) 1));
        this.G0.start();
    }

    public final void W0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9c.W0(boolean):void");
    }

    public final void X0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (!z) {
                finishFragment();
                return;
            }
            return;
        }
        d7c.o();
        v28.e().n(this, v28.I4);
        b7c b7cVar = this.w;
        if (b == 1) {
            if (this.l0) {
                b7cVar.c = this.y;
                b7cVar.d = this.H;
                b7cVar.e = this.I;
                b7cVar.f = this.J;
                b7cVar.g = this.K;
                b7cVar.h = this.L;
                b7cVar.i = this.M;
                b7cVar.j = this.N;
                b7cVar.k = this.O;
                b7cVar.l = this.P;
                b7cVar.m = this.Q;
                b7cVar.n = this.T;
                b7cVar.o = this.S;
                b7cVar.p = this.R;
            }
            d7c.y1(this.j0, false, true, false, false, false);
        } else {
            if (b7cVar != null) {
                d7c.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                c7c c7cVar = this.j0;
                if (c7cVar.b != null && d7c.H.get(c7cVar.k()) == null) {
                    new File(c7cVar.b).delete();
                }
            }
        }
        if (!z) {
            finishFragment();
        }
    }

    public final BitmapDrawable Y0(Drawable drawable) {
        WeakReference weakReference = this.k2;
        if (weakReference != null && weakReference.get() == drawable) {
            return this.l2;
        }
        WeakReference weakReference2 = this.k2;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.k2 = null;
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
            this.k2 = new WeakReference(drawable);
            int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
            drawable.setBounds(0, 0, intrinsicWidth, 24);
            ColorFilter colorFilter = drawable.getColorFilter();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.3f);
            cn.p2(colorMatrix, 0.94f);
            drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            drawable.draw(new Canvas(createBitmap));
            drawable.setColorFilter(colorFilter);
            Utilities.blurBitmap(createBitmap, 3);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(getParentActivity().getResources(), createBitmap);
            this.l2 = bitmapDrawable;
            bitmapDrawable.setFilterBitmap(true);
            return this.l2;
        }
        this.l2 = null;
        return null;
    }

    public final boolean Z0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9c.Z0(boolean):boolean");
    }

    public final void a1() {
        int themedColor;
        a92 a92Var = this.e;
        int i = 0;
        if (a92Var != null) {
            a92Var.I(getThemedColor(d7c.A8));
            this.e.O(getThemedColor(d7c.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(d7c.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        v8c v8cVar = this.H0;
        if (v8cVar != null) {
            v8cVar.invalidate();
        }
        if (this.u1 != null) {
            dx5 dx5Var = this.parentLayout;
            if (dx5Var != null && dx5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().F(getThemedColor(d7c.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(d7c.b5));
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                thd[] thdVarArr = this.O0;
                if (i2 >= thdVarArr.length) {
                    break;
                }
                thd thdVar = thdVarArr[i2];
                if (thdVar != null) {
                    thdVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                thd[] thdVarArr2 = this.P0;
                if (i >= thdVarArr2.length) {
                    break;
                }
                thd thdVar2 = thdVarArr2[i];
                if (thdVar2 != null) {
                    thdVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            f8c.X(textView, d7c.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        uy4 uy4Var = this.u0;
        if (uy4Var != null) {
            uy4Var.updateColors();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.c5));
        hashSet.add(Integer.valueOf(d7c.b5));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.Yb));
        hashSet.add(Integer.valueOf(d7c.Zd));
        hashSet.add(Integer.valueOf(d7c.dc));
        hashSet.add(Integer.valueOf(d7c.Yd));
        hashSet.add(Integer.valueOf(d7c.Qb));
        hashSet.add(Integer.valueOf(d7c.Ld));
        hashSet.add(Integer.valueOf(d7c.Ob));
        hashSet.add(Integer.valueOf(d7c.Jd));
        hashSet.add(Integer.valueOf(d7c.Lb));
        hashSet.add(Integer.valueOf(d7c.Fd));
        hashSet.add(Integer.valueOf(d7c.dd));
        hashSet.add(Integer.valueOf(d7c.xb));
        hashSet.add(Integer.valueOf(d7c.wb));
        hashSet.add(Integer.valueOf(d7c.vb));
        hashSet.add(Integer.valueOf(d7c.ub));
        hashSet.add(Integer.valueOf(d7c.Qc));
        hashSet.add(Integer.valueOf(d7c.Pc));
        hashSet.add(Integer.valueOf(d7c.nb));
        hashSet.add(Integer.valueOf(d7c.mb));
        hashSet.add(Integer.valueOf(d7c.lb));
        hashSet.add(Integer.valueOf(d7c.na));
        hashSet.add(Integer.valueOf(d7c.Oc));
        hashSet.add(Integer.valueOf(d7c.la));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.Ej));
        hashSet.add(Integer.valueOf(d7c.Cj));
        hashSet.add(Integer.valueOf(d7c.De));
        hashSet.add(Integer.valueOf(d7c.Ee));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.v8));
    }

    public final int b1() {
        if (fh2.U(this.currentAccount, -this.O1)) {
            return getMessagesController().r4.v2.f();
        }
        return getMessagesController().r4.n2.f();
    }

    public final ArrayList c1() {
        m30 m30Var = new m30(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        arrayList.add(new h8c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.w8));
        arrayList.add(new h8c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x8));
        arrayList.add(new h8c(this.x0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.A8));
        arrayList.add(new h8c(this.x0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.y8));
        q qVar = this.a0;
        if (qVar != null) {
            t7 t7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new h8c(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.F6));
                arrayList.add(new h8c(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
                arrayList.add(new h8c(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
            }
            arrayList.add(new h8c(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.C5));
            if (t7Var != null) {
                m30 m30Var2 = new m30(qVar, (byte) 5);
                arrayList.add(new h8c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, d7c.A6));
                arrayList.add(new h8c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, d7c.y8));
                arrayList.add(new h8c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, d7c.z8));
                arrayList.add(new h8c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var2, d7c.A8));
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (frameLayoutArr != null) {
            for (int i2 = 0; i2 < frameLayoutArr.length; i2++) {
            }
            for (int i3 = 0; i3 < this.T0.length; i3++) {
            }
            for (int i4 = 0; i4 < this.S0.length; i4++) {
            }
            for (int i5 = 0; i5 < this.R0.length; i5++) {
            }
            r6c r6cVar = this.W;
            r6c r6cVar2 = this.Y;
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, new Drawable[]{r6cVar, r6cVar2}, (g8c) null, d7c.ob));
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, new Drawable[]{r6cVar, r6cVar2}, (g8c) null, d7c.pb));
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, new Drawable[]{r6cVar, r6cVar2}, (g8c) null, d7c.qb));
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hd));
            arrayList.add(new h8c(this.z0, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((h8c) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    @Override
    public final android.view.View createView(android.content.Context r52) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9c.createView(android.content.Context):android.view.View");
    }

    public final boolean d1(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9c.d1(int):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        if (i == v28.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (TL_stories.TL_premium_boostsStatus) objArr[0];
                u1(true);
            }
        } else if (i == v28.r4) {
            un9 un9Var = this.s0;
            if (un9Var != null) {
                int childCount = un9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof am3) {
                        ((am3) childAt).g0(0, true);
                    }
                }
            }
        } else if (i == v28.s4) {
            t8c t8cVar = this.z0;
            if (t8cVar != null) {
                t8cVar.n1();
            }
        } else if (i == v28.I4) {
            if (this.y0 != null) {
                o1(true);
            }
        } else if (i == v28.o4) {
            Object obj = this.G1;
            if (obj instanceof rid) {
                rid ridVar = (rid) obj;
                if (ridVar.a == null) {
                    ridVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == v28.n4) {
                ArrayList arrayList = (ArrayList) objArr[0];
                this.Z0.clear();
                HashMap hashMap = this.a1;
                hashMap.clear();
                int size = arrayList.size();
                boolean z = false;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList.get(i4);
                    if ((wallPaper instanceof TLRPC.TL_wallPaper) && wallPaper.pattern) {
                        TLRPC.Document document = wallPaper.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(wallPaper);
                            hashMap.put(Long.valueOf(wallPaper.document.id), wallPaper);
                        }
                        b7c b7cVar = this.w;
                        if (b7cVar != null && (str = b7cVar.o) != null && str.equals(wallPaper.slug)) {
                            this.b1 = (TLRPC.TL_wallPaper) wallPaper;
                            o1(false);
                            w1();
                        } else if (b7cVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper2 = this.b1;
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
                if (!z && (tL_wallPaper = this.b1) != null) {
                    this.Z0.add(0, tL_wallPaper);
                }
                w9c w9cVar = this.V0;
                if (w9cVar != null) {
                    w9cVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
                    if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                        j = i57.s(j, wallPaper2.id);
                    }
                }
                TLMethod_account_getWallPapers tLMethod_account_getWallPapers = new TLMethod_account_getWallPapers();
                tLMethod_account_getWallPapers.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getWallPapers, new r8c(this, (byte) 1)), this.classGuid);
            } else if (i == v28.D5 && this.O1 != 0) {
                finishFragment();
            }
        }
    }

    public boolean e1() {
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && dx5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void f1() {
        float f;
        hp8 hp8Var = this.V1;
        if (hp8Var != null) {
            hp8Var.invalidate();
        }
        FrameLayout frameLayout = this.D0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.D0.getChildAt(i).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.E0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                this.E0.getChildAt(i2).invalidate();
            }
        }
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                thd[] thdVarArr = this.O0;
                if (i3 >= thdVarArr.length) {
                    break;
                }
                thd thdVar = thdVarArr[i3];
                if (thdVar != null) {
                    if (this.R1) {
                        f = this.s1 * this.t1;
                    } else {
                        f = 0.0f;
                    }
                    thdVar.setDimAmount(f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof do1) {
                    q1((do1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof do1) {
                    q1((do1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        p9c p9cVar = this.E1;
        if (p9cVar != null) {
            p9cVar.invalidate();
        }
        p9c p9cVar2 = this.F1;
        if (p9cVar2 != null) {
            p9cVar2.invalidate();
        }
        v8c v8cVar = this.H0;
        if (v8cVar != null) {
            v8cVar.invalidate();
        }
    }

    public final void g1(yj1 yj1Var) {
        if (getParentActivity() == null) {
            return;
        }
        ph6 ph6Var = new ph6(23, this.currentAccount, this.a, getParentActivity(), this);
        ph6Var.n1(yj1Var);
        ph6Var.m1(this.a2, true);
        ph6Var.o1(this.O1);
        if (!e1()) {
            ph6Var.K2 = new l8c(this, (byte) 1);
        }
        showDialog(ph6Var);
    }

    @Override
    public final int getObserverTag() {
        return this.y1;
    }

    @Override
    public final z6c getResourceProvider() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.Q1) {
            return c1();
        }
        return super.getThemeDescriptions();
    }

    public final void h1() {
        b7c i;
        c7c c7cVar = d7c.M;
        if (c7cVar == null) {
            return;
        }
        int i2 = c7cVar.d0;
        if (i2 >= 0) {
            i = (b7c) c7cVar.e0.get(i2);
        } else {
            i = c7cVar.i(false);
        }
        if (this.w != null) {
            j1();
            d7c.y1(this.j0, true, false, false, false, false);
            if (d7c.M != null) {
                d7c.O = false;
                d7c.P = false;
                d7c.M = null;
            }
            d7c.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            c7c c7cVar2 = this.j0;
            d7c.r(file, c7cVar2.a, c7cVar2.J, false);
            cq7.w1(this.j0.I).O4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            v28.e().k(v28.y4, c7cVar, i, Boolean.valueOf(this.m0));
        }
        d7c.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof TL_account.TL_wallPapers;
        b7c b7cVar = this.w;
        if (z) {
            TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = tL_wallPapers.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (tL_wallPapers.wallpapers.get(i) instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) tL_wallPapers.wallpapers.get(i);
                    if (tL_wallPaper2.pattern) {
                        TLRPC.Document document = tL_wallPaper2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(tL_wallPaper2);
                            hashMap.put(Long.valueOf(tL_wallPaper2.document.id), tL_wallPaper2);
                        }
                        if (b7cVar != null && (str = b7cVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.b1 = tL_wallPaper2;
                            o1(false);
                            w1();
                        } else if (b7cVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper3 = this.b1;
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
            if (!z2 && (tL_wallPaper = this.b1) != null) {
                this.Z0.add(0, tL_wallPaper);
            }
            w9c w9cVar = this.V0;
            if (w9cVar != null) {
                w9cVar.f();
            }
            qs7.a0(this.currentAccount).t1(1, tL_wallPapers.wallpapers);
        }
        if (this.b1 == null && b7cVar != null && !TextUtils.isEmpty(b7cVar.o)) {
            TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = b7cVar.o;
            tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_account_getWallPaper, new r8c(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b == 2) {
            if (this.f2 && motionEvent != null) {
                if (motionEvent.getY() > a.getCurrentActionBarHeight() + cn.m) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void j1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        b7c b7cVar = this.w;
        if (b7cVar != null && !TextUtils.isEmpty(b7cVar.o) && (tL_wallPaper = this.b1) != null && tL_wallPaper.document != null) {
            try {
                mk4.I(this.currentAccount);
                did.e(wu5.c(b7cVar.o), new zqb(mk4.M(this.b1.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                rk4.g(th, true);
            }
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        b7c b7cVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.w1 == null && (b7cVar = this.w) != null) {
            if (z && i == 2 && (d7c.c1() || b7cVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = uo6.M0(2131752493, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                if (d7c.c1() && (!d7c.c1() || d7c.I.m0.d == 0)) {
                    efVar.X = uo6.M0(2131752472, null);
                    alertDialog$Builder.j(uo6.M0(2131752495, null), new n8c(this, (byte) 7));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                } else {
                    efVar.X = uo6.M0(2131752492, null);
                    alertDialog$Builder.j(uo6.M0(2131745679, null), new n8c(this, (byte) 5));
                    alertDialog$Builder.g(uo6.M0(2131751694, null), new n8c(this, (byte) 6));
                }
                showDialog(efVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(uo6.M0(2131751937, null));
                        if (b7cVar.f != 0) {
                            if (b7cVar.h != 0) {
                                i8 = 4;
                            } else if (b7cVar.g != 0) {
                                i8 = 3;
                            } else {
                                i8 = 2;
                            }
                        } else {
                            i8 = 1;
                        }
                        q qVar = this.a0;
                        d1(3);
                        qVar.f(2, 4, i8, true);
                        this.a0.e(b7cVar.h, 3);
                        this.a0.e(b7cVar.g, 2);
                        this.a0.e(b7cVar.f, 1);
                        q qVar2 = this.a0;
                        int i10 = b7cVar.e;
                        if (i10 == 0) {
                            i10 = b7cVar.c;
                        }
                        qVar2.e(i10, 0);
                        this.P0[1].b(0, b7cVar.e);
                        this.P0[1].b(1, b7cVar.f);
                        this.P0[1].b(2, b7cVar.g);
                        this.P0[1].b(3, b7cVar.h);
                        if (b7cVar.g != 0) {
                            u9c u9cVar = this.A0;
                            if (i9 == 1) {
                                u9cVar.i(0);
                            } else {
                                u9cVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.A0.s(0);
                        }
                        this.z0.C0(0, cn.M(60.0f), null);
                        r1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(uo6.M0(2131751939, null));
                    int themedColor = getThemedColor(d7c.ye);
                    int i11 = d7c.ze;
                    if (d7c.e1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = d7c.Ae;
                    if (d7c.e1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = d7c.Be;
                    if (d7c.e1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = b7cVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = b7cVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = b7cVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) b7cVar.j;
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
                    q qVar3 = this.a0;
                    d1(2);
                    qVar3.f(2, 4, i7, false);
                    q qVar4 = this.a0;
                    if (i16 == 0) {
                        i16 = i6;
                    }
                    qVar4.e(i16, 3);
                    q qVar5 = this.a0;
                    if (i15 == 0) {
                        i15 = i5;
                    }
                    qVar5.e(i15, 2);
                    q qVar6 = this.a0;
                    if (i14 == 0) {
                        i14 = i4;
                    }
                    qVar6.e(i14, 1);
                    q qVar7 = this.a0;
                    if (i17 != 0) {
                        themedColor = i17;
                    }
                    qVar7.e(themedColor, 0);
                    i2 = i9;
                    if (i2 != 1 && b7cVar.g != 0) {
                        this.A0.g(0);
                    } else {
                        this.A0.i(0);
                    }
                    this.z0.C0(0, cn.M(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(uo6.M0(2131751938, null));
                if (b7cVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                q qVar8 = this.a0;
                d1(1);
                qVar8.f(1, 2, i3, false);
                this.a0.e(b7cVar.c, 0);
                int i18 = b7cVar.d;
                if (i18 != 0) {
                    this.a0.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && b7cVar.g != 0)) {
                    this.A0.s(0);
                }
            }
            if (i != 1 && i != 3) {
                this.a0.setMinBrightness(0.0f);
                this.a0.setMaxBrightness(1.0f);
                return;
            }
            if (i2 == 2 && this.Q0[1].getVisibility() == 0) {
                s1(0, true, true);
            }
            if (i == 1) {
                boolean o = this.j0.o();
                q qVar9 = this.a0;
                if (o) {
                    qVar9.setMinBrightness(0.2f);
                    return;
                }
                qVar9.setMinBrightness(0.05f);
                this.a0.setMaxBrightness(0.8f);
                return;
            }
            this.a0.setMinBrightness(0.0f);
            this.a0.setMaxBrightness(1.0f);
        }
    }

    public final void m1(int i) {
        TLRPC.TL_wallPaper tL_wallPaper;
        if (i >= 0 && i < this.Z0.size()) {
            tL_wallPaper = (TLRPC.TL_wallPaper) this.Z0.get(i);
        } else {
            tL_wallPaper = this.d1;
        }
        TLRPC.TL_wallPaper tL_wallPaper2 = tL_wallPaper;
        if (tL_wallPaper2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        o9c[] o9cVarArr = this.B0;
        o9c o9cVar = o9cVarArr[0];
        o9c o9cVar2 = o9cVarArr[1];
        o9cVarArr[0] = o9cVar2;
        o9cVarArr[1] = o9cVar;
        this.y0.removeView(o9cVar2);
        this.y0.addView(o9cVarArr[0], this.y0.indexOfChild(o9cVarArr[1]) + 1);
        o9c o9cVar3 = o9cVarArr[0];
        this.C0 = o9cVar3;
        o9cVar3.setBackground(o9cVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        z1(false);
        x1();
        o9cVarArr[1].setVisibility(0);
        o9cVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new xg0(this, (byte) 14));
        this.h2.addListener(new d9c(this, (byte) 0));
        this.h2.setInterpolator(k93.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().Y(tz5.b(tL_wallPaper2.document), this.L1, null, null, null, tL_wallPaper2.document.size, "jpg", tL_wallPaper2, 1);
        this.C0.f();
        this.b1 = tL_wallPaper2;
        this.J1 = this.O0[2].w;
        w1();
    }

    public final void n1(int i, int i2, boolean z) {
        pu7 pu7Var;
        if (i2 == 0) {
            this.e1 = i;
        } else if (i2 == 1) {
            this.g1 = i;
        } else if (i2 == 2) {
            this.h1 = i;
        } else if (i2 == 3) {
            this.i1 = i;
        }
        z1(z);
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                thd[] thdVarArr = this.O0;
                if (i3 >= thdVarArr.length) {
                    break;
                }
                thd thdVar = thdVarArr[i3];
                if (thdVar != null) {
                    thdVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && d7c.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof pu7) {
                pu7Var = (pu7) background;
            } else {
                pu7Var = new pu7();
                pu7Var.t(this.C0);
                if (this.I1) {
                    pu7Var.p(false);
                }
            }
            pu7 pu7Var2 = pu7Var;
            pu7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(pu7Var2);
            this.o1 = pu7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(sg0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = cn.X0(cn.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = cn.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = d7c.Wc;
        boolean e1 = d7c.e1(i4);
        z8c z8cVar = this.a;
        if (e1 && !(this.C0.getBackground() instanceof pu7)) {
            if (d7c.r0() instanceof pu7) {
                getThemedColor(i4);
                z8cVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
            }
        } else {
            z8cVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            f8c.s(imageView, d7c.Tc, z8cVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            f8c.s(imageView2, d7c.Tc, z8cVar, PorterDuff.Mode.MULTIPLY);
        }
        o9c o9cVar = this.C0;
        if (o9cVar != null) {
            o9cVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (d7c.I.o() && (this.C0.getBackground() instanceof pu7)) {
                y11 y11Var = this.Y0;
                if (y11Var != null) {
                    y11Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().V(((pu7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().V(null);
                y11 y11Var2 = this.Y0;
                if (y11Var2 != null) {
                    y11Var2.setTwoSided(false);
                }
            }
            y11 y11Var3 = this.Y0;
            if (y11Var3 != null) {
                y11Var3.setProgress(this.q1);
            }
        }
        t8c t8cVar = this.z0;
        if (t8cVar != null) {
            t8cVar.n1();
        }
        FrameLayout frameLayout = this.D0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.D0.getChildAt(i5).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.E0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                this.E0.getChildAt(i6).invalidate();
            }
        }
    }

    public final void o1(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9c.o1(boolean):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!Z0(z)) {
            return false;
        }
        X0(true);
        return super.onBackPressed(z);
    }

    @Override
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && dx5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().F(getThemedColor(d7c.b5));
            if (this.b == 2 && this.O1 != 0) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.v3);
        v28.e().b(this, v28.r4);
        v28.e().b(this, v28.s4);
        getNotificationCenter().b(this, v28.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            v28.e().b(this, v28.I4);
        }
        if (b == 2 || b == 1) {
            d7c.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = d7c.f0;
        } else {
            Point point = cn.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / cn.p));
            sb.append("_");
            this.L1 = bxb.j(sb, (int) (max / cn.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            v28.e().b(this, v28.o4);
            v28.e().b(this, v28.n4);
            this.y1 = gx3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                qs7.a0(this.currentAccount).o0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        v28.f(this.currentAccount).n(this, v28.v3);
        v28.e().n(this, v28.r4);
        v28.e().n(this, v28.s4);
        getNotificationCenter().n(this, v28.D5);
        b9c b9cVar = this.p0;
        if (b9cVar != null && this.V != null) {
            b9cVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            cn.g3(new ebb((byte) 9));
        }
        int i = v28.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            v28.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            v28.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            v28.e().n(this, v28.o4);
            v28.e().n(this, v28.n4);
        }
        super.onFragmentDestroy();
        Y0(null);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.J1) {
            this.A1.b(false);
        }
        d7c.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.t0;
        if (ra2Var != null) {
            ra2Var.f();
        }
        u9c u9cVar = this.A0;
        if (u9cVar != null) {
            u9cVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        d7c.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                y3d y3dVar = this.o0;
                if (y3dVar != null) {
                    cn.A3(y3dVar, getThemedColor(d7c.m8));
                }
                y11 y11Var = this.Y0;
                if (y11Var != null) {
                    y11Var.setOuterColor(getThemedColor(d7c.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.k(null, null, null);
            v28.e().k(v28.I4, new Object[0]);
        }
    }

    public final void p1(long j) {
        boolean z;
        this.O1 = j;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        this.P1 = z;
    }

    public final void q1(do1 do1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        lqa lqaVar = this.a.c.a[0];
        Bitmap bitmap = lqaVar.g;
        float f2 = 0.0f;
        if (bitmap != null && lqaVar.h == null) {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        } else {
            f = this.c2 + 0.0f;
        }
        float y = do1Var.getY() - ((-this.C0.N) + 0.0f);
        int measuredHeight = this.C0.getMeasuredHeight();
        if (this.R1) {
            f2 = this.s1 * this.t1;
        }
        do1Var.e0(y, f, f2, measuredHeight);
    }

    public final void r1() {
        if (this.y0 != null && this.P0 != null && this.w.g != 0) {
            SharedPreferences g1 = cq7.g1();
            if (!g1.getBoolean("bganimationhint", false)) {
                if (this.F0 == null) {
                    ts5 ts5Var = new ts5(getParentActivity(), 8);
                    this.F0 = ts5Var;
                    ts5Var.setShowingDuration(5000L);
                    this.F0.setAlpha(0.0f);
                    this.F0.setVisibility(4);
                    this.F0.setText(uo6.M0(2131753705, null));
                    this.F0.setExtraTranslationY(cn.M(6.0f));
                    this.p0.addView(this.F0, eff.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                cn.h3(new epb(this, g1, (byte) 26), 500L);
            }
        }
    }

    public final void s1(int i, boolean z, boolean z2) {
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
        if (z && i == 1 && this.b1 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        byte b = this.b;
        if (z) {
            if (i == 0) {
                if (b == 2) {
                    this.f1 = this.e1;
                    int i8 = this.g1;
                    this.j1 = i8;
                    int i9 = this.h1;
                    this.k1 = i9;
                    int i10 = this.i1;
                    this.l1 = i10;
                    this.n1 = this.T;
                    if (i10 != 0) {
                        i7 = 4;
                    } else if (i9 != 0) {
                        i7 = 3;
                    } else if (i8 != 0) {
                        i7 = 2;
                    } else {
                        i7 = 1;
                    }
                    this.a0.f(0, 4, i7, false);
                    this.a0.e(this.i1, 3);
                    this.a0.e(this.h1, 2);
                    this.a0.e(this.g1, 1);
                    this.a0.e(this.e1, 0);
                }
            } else {
                this.c1 = this.b1;
                this.r1 = this.q1;
                this.V0.f();
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    TLRPC.TL_wallPaper tL_wallPaper = this.b1;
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
                    this.W0.g1(i6, (this.U0.getMeasuredWidth() - cn.M(124.0f)) / 2);
                }
            }
        }
        if (b == 1 || b == 2) {
            thd[] thdVarArr = this.O0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            thdVarArr[c].setVisibility(0);
        }
        if (i == 1) {
            y11 y11Var = this.Y0;
            if (!y11Var.Q) {
                float f11 = this.q1;
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    this.q1 = f12;
                    y11Var.setProgress(f12);
                }
            }
        }
        int i11 = 58;
        float f13 = 1.0f;
        FrameLayout[] frameLayoutArr = this.Q0;
        if (z2) {
            this.w1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            if (i == 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    t8c t8cVar = this.z0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -cn.M(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(t8cVar, property, f8));
                    thd thdVar = this.O0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(thdVar, property2, f9));
                    thd thdVar2 = this.O0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(thdVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    cn.x1(this.a0.I[1]);
                } else if (b == 2) {
                    t8c t8cVar2 = this.z0;
                    Property property3 = View.TRANSLATION_Y;
                    int i12 = -frameLayoutArr[i].getMeasuredHeight();
                    if (this.F1 == null) {
                        i11 = 0;
                    }
                    int M = cn.M(i11 + 72) + i12;
                    if (e1()) {
                        i4 = cn.n;
                    } else {
                        i4 = 0;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(t8cVar2, property3, M + i4));
                    thd thdVar3 = this.O0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(thdVar3, property4, f7));
                    thd thdVar4 = this.O0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(thdVar4, property4, f13));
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
                    cn.x1(this.a0.I[1]);
                }
            } else {
                t8c t8cVar3 = this.z0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(t8cVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                thd thdVar5 = this.O0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(thdVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.C0, property6, 1.0f));
            }
            this.w1.playTogether(arrayList2);
            this.w1.addListener(new g9c(this, z, i3, i, z3));
            this.w1.setInterpolator(k93.g);
            this.w1.setDuration(200L);
            this.w1.start();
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
                t8c t8cVar4 = this.z0;
                if (i == 1) {
                    f4 = -cn.M(21.0f);
                } else {
                    f4 = 0.0f;
                }
                t8cVar4.setTranslationY(f4);
                thd thdVar6 = this.O0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                thdVar6.setAlpha(f5);
                thd thdVar7 = this.O0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                thdVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                cn.x1(this.a0.I[1]);
            } else if (b == 2) {
                t8c t8cVar5 = this.z0;
                if (i == 0) {
                    f = 343.0f;
                } else {
                    f = 316.0f;
                }
                int i13 = -cn.M(f);
                if (this.F1 == null) {
                    i11 = 0;
                }
                int M2 = cn.M(i11 + 72) + i13;
                if (e1()) {
                    i2 = cn.n;
                } else {
                    i2 = 0;
                }
                t8cVar5.setTranslationY(M2 + i2);
                thd thdVar8 = this.O0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                thdVar8.setAlpha(f2);
                thd thdVar9 = this.O0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                thdVar9.setAlpha(f3);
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
                cn.x1(this.a0.I[1]);
            }
        } else {
            this.z0.setTranslationY(0.0f);
            frameLayoutArr[i].setTranslationY(frameLayout.getMeasuredHeight());
            this.O0[0].setAlpha(1.0f);
            this.O0[2].setAlpha(1.0f);
            this.C0.setAlpha(1.0f);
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
        thd[] thdVarArr2 = this.O0;
        if (!z3) {
            c3 = 2;
        }
        thdVarArr2[c3].setVisibility(4);
    }

    @Override
    public final void setResourceProvider(z6c z6cVar) {
        this.a.a = z6cVar;
    }

    public final void t1() {
        Window window;
        if (this.m2 != null) {
            return;
        }
        if (e1()) {
            window = this.parentLayout.getBottomSheet().getWindow();
        } else {
            window = getParentActivity().getWindow();
        }
        FrameLayout frameLayout = (FrameLayout) window.getDecorView();
        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.T1.setAlpha(0.0f);
        frameLayout.draw(canvas);
        this.T1.setAlpha(1.0f);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        int[] iArr = new int[2];
        this.T1.getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + cn.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ik1 ik1Var = new ik1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ik1Var;
        ik1Var.setOnTouchListener(new v72((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new jk1(this, (byte) 3));
        this.o2.addListener(new d9c(this, (byte) 4));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(xz3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        cn.g3(new l8c(this, (byte) 2));
    }

    public final void u1(boolean z) {
        int i = (this.O1 > 0L ? 1 : (this.O1 == 0L ? 0 : -1));
        if (i > 0) {
            this.E1.c(uo6.M0(2131754165, null));
        } else if (i < 0) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.O1));
            p9c p9cVar = this.E1;
            if (O0 != null) {
                p9cVar.c(uo6.a0(null, null, 2131754166, O0.title));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a2;
                if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < b1()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                    nr2 nr2Var = this.v1;
                    if (nr2Var == null) {
                        nr2Var = new nr2(2131231990, 0);
                        this.v1 = nr2Var;
                        nr2Var.n = 1;
                    }
                    spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.E1.b(spannableStringBuilder, z);
                    return;
                }
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.a2;
                if (tL_premium_boostsStatus2 == null) {
                    if (this.O1 < 0 && !this.Y1 && !this.Z1 && tL_premium_boostsStatus2 == null) {
                        this.Y1 = true;
                        getMessagesController().I0().a(this.O1, new o8c(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.E1.b(null, z);
                return;
            }
            p9cVar.c(uo6.a0(null, null, 2131754166, uo6.M0(2131754900, null).toLowerCase()));
        } else {
            this.E1.c(uo6.M0(2131754167, null));
        }
    }

    public final void v1() {
        if (this.K1 && this.B1 == null) {
            Bitmap bitmap = this.H1;
            if (bitmap != null) {
                this.C1 = bitmap;
                this.B1 = Utilities.e(bitmap);
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    this.C1 = imageReceiver.m();
                    this.B1 = Utilities.e(imageReceiver.m());
                }
            }
        }
        if (this.K1) {
            Bitmap bitmap2 = this.B1;
            if (bitmap2 != null) {
                this.C0.setImageBitmap(bitmap2);
                return;
            }
            return;
        }
        o1(false);
    }

    public final void w1() {
        long j;
        String str;
        File file;
        float f;
        FrameLayout frameLayout;
        float f2;
        int i;
        Object obj = this.b1;
        if (obj == null) {
            obj = this.G1;
        }
        if (!(obj instanceof TLRPC.TL_wallPaper)) {
            if (obj instanceof p17) {
                p17 p17Var = (p17) obj;
                TLRPC.Photo photo = p17Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize y = mk4.y(photo.sizes, this.M1, true, null, false);
                    mk4.I(this.currentAccount);
                    file = mk4.M(y, null, true, true);
                    str = mk4.t(null, y);
                    i = y.size;
                } else {
                    file = sz5.w(p17Var.C);
                    str = file.getName();
                    i = p17Var.G;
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
            String t = mk4.t(null, tL_wallPaper.document);
            if (!TextUtils.isEmpty(t)) {
                mk4.I(this.currentAccount);
                File M = mk4.M(tL_wallPaper.document, null, true, true);
                j = tL_wallPaper.document.size;
                str = t;
                file = M;
            } else {
                return;
            }
        }
        boolean exists = file.exists();
        int i2 = this.currentAccount;
        byte b = this.b;
        if (exists) {
            gx3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j != 0 && this.O1 == 0) {
                    this.x0.setSubtitle(cn.j0(j, false, false));
                } else {
                    this.x0.setSubtitle(null);
                }
            }
        } else {
            gx3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(uo6.M0(2131748417, null));
            }
            this.C0.invalidate();
        }
        float f3 = 0.5f;
        if (this.b1 == null && (frameLayout = this.D0) != null) {
            if (exists) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            frameLayout.setAlpha(f2);
        }
        if (b == 0) {
            this.h0.setEnabled(exists);
            TextView textView = this.h0;
            if (exists) {
                f3 = 1.0f;
            }
            textView.setAlpha(f3);
        } else if (b == 2) {
            this.H0.setEnabled(exists);
            p9c p9cVar = this.E1;
            if (p9cVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                p9cVar.setAlpha(f);
            }
            p9c p9cVar2 = this.F1;
            if (p9cVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                p9cVar2.setAlpha(f3);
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

    public final void x1() {
        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
        this.C0.invalidate();
        this.U0.n1();
        if (this.q1 >= 0.0f) {
            this.C0.getImageReceiver().V(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.C0.getImageReceiver().O(null);
            }
            if (this.C0.getBackground() instanceof pu7) {
                this.C0.getImageReceiver().V(((pu7) this.C0.getBackground()).h);
            }
        }
        this.a.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        f1();
    }

    public final void y1() {
        char c;
        float f;
        boolean z;
        boolean z2;
        float f2;
        float f3 = 1.0f;
        float f4 = 0.0f;
        byte b = this.b;
        if (b != 1 && b != 2) {
            boolean isEnabled = this.O0[0].isEnabled();
            TLRPC.TL_wallPaper tL_wallPaper = this.b1;
            if (tL_wallPaper != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEnabled == z) {
                return;
            }
            if (tL_wallPaper == null) {
                this.O0[0].a(false, true);
            }
            thd thdVar = this.O0[0];
            if (this.b1 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            thdVar.setEnabled(z2);
            if (this.b1 != null) {
                this.O0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int M = (cn.M(9.0f) + ((FrameLayout.LayoutParams) this.O0[1].getLayoutParams()).width) / 2;
            thd thdVar2 = this.O0[0];
            Property property = View.ALPHA;
            if (this.b1 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(thdVar2, property, f3));
            thd thdVar3 = this.O0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.b1 != null) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(thdVar3, property2, f2));
            thd thdVar4 = this.O0[1];
            if (this.b1 == null) {
                f4 = -M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(thdVar4, property2, f4));
            animatorSet.setInterpolator(k93.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new f9c(this));
            animatorSet.start();
            return;
        }
        if (this.b1 == null && (this.G1 instanceof qid)) {
            this.O0[2].a(false, true);
        }
        thd[] thdVarArr = this.O0;
        if (this.b1 != null) {
            c = 2;
        } else {
            c = 0;
        }
        thdVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        thd thdVar5 = this.O0[2];
        Property property3 = View.ALPHA;
        if (this.b1 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(thdVar5, property3, f);
        thd thdVar6 = this.O0[0];
        if (this.b1 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(thdVar6, property3, f3));
        animatorSet2.addListener(new e9c(this));
        animatorSet2.setInterpolator(k93.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    public final void z1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9c.z1(boolean):void");
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }

    public y9c(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new z8c(this);
        this.d = true;
        this.n = 1;
        r6c r6cVar = new r6c(this, 0, false);
        this.W = r6cVar;
        r6c r6cVar2 = new r6c(this, 0, true);
        this.X = r6cVar2;
        r6c r6cVar3 = new r6c(this, 1, false);
        this.Y = r6cVar3;
        r6c r6cVar4 = new r6c(this, 1, true);
        this.Z = r6cVar4;
        this.c0 = -1;
        this.d0 = new l8c(this, (byte) 0);
        this.B0 = new o9c[2];
        this.Q0 = new FrameLayout[2];
        this.R0 = new TextView[2];
        this.S0 = new TextView[2];
        this.T0 = new FrameLayout[2];
        this.a1 = new HashMap();
        this.q1 = 0.5f;
        this.s1 = 0.0f;
        this.x1 = PorterDuff.Mode.SRC_IN;
        this.D1 = 1.0f;
        this.L1 = "640_360";
        this.M1 = 1920;
        this.P1 = true;
        this.X1 = new n45(getParentActivity(), new r29(this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof qid) {
            qid qidVar = (qid) obj;
            this.J1 = qidVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = qidVar.g;
            this.b1 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = qidVar.h;
                this.q1 = f;
                if (f < 0.0f && !d7c.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        r6cVar.v = true;
        r6cVar3.v = true;
        r6cVar2.v = true;
        r6cVar4.v = true;
    }

    public y9c(c7c c7cVar) {
        this(c7cVar, false, 0, false, false);
    }
}
