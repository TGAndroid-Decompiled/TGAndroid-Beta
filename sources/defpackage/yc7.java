package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public class yc7 extends Dialog implements kv7 {
    public boolean A0;
    public yd2 B0;
    public mub C0;
    public Paint D0;
    public float E;
    public final nc7 F;
    public final tc7 G;
    public final nc7 H;
    public long I;
    public om J;
    public final uc7 K;
    public final on2 L;
    public final ea7 M;
    public final ArrayList N;
    public int O;
    public final ro6 P;
    public yd2 Q;
    public int R;
    public az1 S;
    public final Paint T;
    public c U;
    public qx1 V;
    public i02 W;
    public pc7 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final oc7 a0;
    public final rxb b;
    public boolean b0;
    public final int c;
    public float c0;
    public sw5 d;
    public FrameLayout d0;
    public Bitmap e;
    public qc7 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final yya i0;
    public final f55 j0;
    public final tm0 k0;
    public RectF l0;
    public tl4 m0;
    public Matrix n;
    public oy n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public yd2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public yc7(Context context, rxb rxbVar) {
        super(context, 2131755352);
        int i = wkc.t0;
        this.c = i;
        this.d = sw5.e;
        this.N = new ArrayList();
        this.P = new ro6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = rxbVar;
        bm.T(getWindow());
        nc7 nc7Var = new nc7(this, context, (byte) 1);
        this.F = nc7Var;
        this.i0 = yya.d(1, nc7Var, nc7Var);
        nc7Var.setOnClickListener(new View.OnClickListener(this) {
            public final yc7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yc7 yc7Var = this.b;
                switch (b) {
                    case 0:
                        yc7Var.onBackPressed();
                        return;
                    default:
                        yc7Var.onBackPressed();
                        return;
                }
            }
        });
        nc7Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, (byte) 1));
        f55 f55Var = new f55();
        this.j0 = f55Var;
        tm0 tm0Var = new tm0(f55Var, f55Var, f55Var);
        this.k0 = tm0Var;
        tm0Var.h = new ysc(nc7Var);
        tm0Var.i = nc7Var;
        tc7 tc7Var = new tc7(this, context, rxbVar);
        this.G = tc7Var;
        tc7Var.setClipToPadding(false);
        nc7Var.addView(tc7Var, x2f.e(-1, -1, 119));
        t64 t64Var = new t64(this);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(nc7Var, t64Var);
        uc7 uc7Var = new uc7(this, context, rxbVar);
        this.K = uc7Var;
        uc7Var.setOnClickListener(new View.OnClickListener(this) {
            public final yc7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yc7 yc7Var = this.b;
                switch (b) {
                    case 0:
                        yc7Var.onBackPressed();
                        return;
                    default:
                        yc7Var.onBackPressed();
                        return;
                }
            }
        });
        uc7Var.setOnItemClickListener(new xk4(this, (byte) 13));
        uc7Var.setOnScrollListener(new br2(this, (byte) 28));
        uc7Var.setItemAnimator(new cd2(null, uc7Var, rxbVar));
        ea7 ea7Var = new ea7(this, (byte) 2);
        this.M = ea7Var;
        ea7Var.O = new is1(this, (byte) 10);
        uc7Var.setLayoutManager(ea7Var);
        uc7Var.i(new js1((byte) 10));
        on2 on2Var = new on2(this, context, rxbVar, (byte) 1);
        this.L = on2Var;
        uc7Var.setAdapter(on2Var);
        uc7Var.setVerticalScrollBarEnabled(false);
        uc7Var.setOverScrollMode(2);
        tc7Var.addView(uc7Var, x2f.c(-2.0f, -1));
        nc7 nc7Var2 = new nc7(this, context, (byte) 0);
        this.H = nc7Var2;
        nc7Var.addView(nc7Var2, x2f.c(-1.0f, -1));
        this.a0 = new oc7(this, nc7Var2, i);
    }

    public final void a(e eVar) {
        v73 v73Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            ij7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, bm.M(24.0f));
            ?? gd9Var = new gd9(5, this.c, this.b, getContext(), null);
            this.e0 = gd9Var;
            gd9Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(bm.M(4.0f), bm.M(22.0f), bm.M(4.0f), bm.M(22.0f));
            this.e0.setDelegate(new rc7(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(fi6.M0(2131754436, null));
            this.e0.setBubbleOffset(bm.M(-25.0f));
            this.e0.setMiniBubblesOffset(bm.M(2.0f));
            this.G.addView(this.d0, x2f.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, x2f.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = ij7.s1(i).b5;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                ov7.f(i).b(this, ov7.x3);
            }
            qc7 qc7Var = this.e0;
            if (qc7Var != null && !qc7Var.h1) {
                qc7Var.h1 = true;
                qc7Var.i1 = true;
                z73 z73Var = qc7Var.y0;
                if (z73Var != null && (v73Var = z73Var.m) != null && !v73Var.M1) {
                    v73Var.M1 = true;
                    v73Var.N1 = true;
                    f9a f9aVar = v73Var.i0;
                    if (f9aVar != null) {
                        f9aVar.invalidate();
                    }
                    v8a v8aVar = v73Var.j0;
                    if (v8aVar != null) {
                        v8aVar.invalidate();
                    }
                }
            }
            new b46(this.F, false, new lc7(this, (byte) 0));
        }
    }

    public final void b(int[] iArr) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            int[] iArr2 = (int[]) oyVar.c;
            nxc nxcVar = (nxc) oyVar.d;
            if (!oyVar.b || (!nxcVar.L3 && nxcVar.isAttachedToWindow() && !nxcVar.S1.isEmpty())) {
                int[] iArr3 = nxcVar.M3;
                RectF rectF = nxcVar.S1;
                nxcVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                oyVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.o0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = bm.M(22.0f) + ((i - this.W.l()) - bm.M(6.0f));
            iArr[1] = bm.M(22.0f) + (iArr4[1] - this.W.getHeight());
            return;
        }
        this.W.getLocationOnScreen(iArr);
        iArr[0] = ds1.k(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        qc7 qc7Var;
        ViewGroup viewGroup;
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z && (viewGroup = this.Z) != null && (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            o8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        float f = 0.0f;
        if (!z && (qc7Var = this.e0) != null && this.f0) {
            qc7Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-bm.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
        }
        this.w = true;
        this.s = !z;
        this.K.invalidate();
        this.x = true;
        this.y = true;
        float f2 = this.E;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.z0 = ofFloat;
        ofFloat.addUpdateListener(new k30((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(f73.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(xa7 xa7Var) {
        sa7 j = j(xa7Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((xa7) obj);
            }
            return;
        }
        e(xa7Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == ov7.x3 && (messages_availableeffects = ij7.s1(this.c).b5) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        pc7 pc7Var = this.X;
        if (pc7Var != null) {
            pc7Var.invalidate();
        }
        i02 i02Var = this.W;
        if (i02Var != null) {
            i02Var.invalidate();
        }
        c(new ic7(this, (byte) 2), false);
        this.F.invalidate();
        ov7.f(this.c).n(this, ov7.x3);
    }

    public final void e(xa7 xa7Var) {
        yd2 yd2Var;
        uc7 uc7Var = this.K;
        if (uc7Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < uc7Var.getChildCount()) {
                View childAt = uc7Var.getChildAt(i2);
                if (childAt instanceof yd2) {
                    yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject() == xa7Var) {
                        break;
                    }
                }
                i2++;
            } else {
                yd2Var = null;
                break;
            }
        }
        yd2 yd2Var2 = yd2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == xa7Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (yd2Var2 == null) {
            uc7Var.getAdapter().g(i3);
            return;
        }
        xa7Var.M1 = true;
        yd2Var2.A3(xa7Var, yd2Var2.getCurrentMessagesGroup(), yd2Var2.K2(), yd2Var2.L2(), yd2Var2.B2(), false);
        uc7Var.getAdapter().g(i3);
    }

    public final void f(boolean z) {
        this.r = z;
        dismiss();
    }

    public final void g() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        yya.f(false);
        yya yyaVar = this.i0;
        if (yyaVar != null) {
            yyaVar.b(this.F);
        }
        super.dismiss();
        ov7.f(this.c).n(this, ov7.x3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 != null && this.D0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = bm.M(28.0f) + this.C0.c;
            RectF rectF = bm.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = bm.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.D0);
            this.C0.c(f8 + bm.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        xa7 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            yd2 yd2Var = this.Q;
            if (yd2Var != null && (messageObject = yd2Var.getMessageObject()) != null) {
                TLRPC.Message message = messageObject.k;
                if ((message.flags2 & 4) != 0) {
                    this.q0 = true;
                    return message.effect;
                }
                return 0L;
            }
            return 0L;
        }
        return 0L;
    }

    @Override
    public final boolean isShowing() {
        return !this.u0;
    }

    public final sa7 j(xa7 xa7Var) {
        if (xa7Var.d1() != 0) {
            sa7 sa7Var = (sa7) this.P.f(xa7Var.d1());
            if (sa7Var == null || (sa7Var.d.size() > 1 && sa7Var.d(xa7Var) != null)) {
                return sa7Var;
            }
            return null;
        }
        return null;
    }

    public final void k() {
        super.dismiss();
    }

    public final void l() {
        super.dismiss();
    }

    public final void n(boolean z) {
        ea7 ea7Var;
        int i;
        uc7 uc7Var = this.K;
        if (uc7Var != null && uc7Var.getAdapter() != null && (ea7Var = this.M) != null) {
            int b = uc7Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            ea7Var.h1(i, bm.M(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        oy oyVar = this.n0;
        if (oyVar != null) {
            nxc nxcVar = (nxc) oyVar.d;
            nxcVar.L3 = z;
            nxcVar.invalidate();
            return;
        }
        i02 i02Var = this.W;
        if (i02Var != null) {
            if (z) {
                f = 0.0f;
            }
            i02Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.b0) {
            bm.w1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        qc7 qc7Var = this.e0;
        if (qc7Var != null && qc7Var.getReactionsWindow() != null) {
            if (!this.e0.getReactionsWindow().D) {
                this.e0.getReactionsWindow().d();
                return;
            }
            return;
        }
        this.q0 = true;
        super.onBackPressed();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        nc7 nc7Var = this.F;
        setContentView(nc7Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        nc7Var.setSystemUiVisibility(256);
        bm.m3(nc7Var, !vxb.I.o());
    }

    public final void p(long j) {
        int i;
        xa7 xa7Var;
        TLRPC.TL_availableEffect Z0;
        this.I = j;
        boolean i2 = this.P.i();
        ArrayList arrayList = this.N;
        if (!i2 && arrayList.size() >= 10) {
            i = arrayList.size() % 10;
        } else {
            i = 0;
        }
        if (i >= 0 && i < arrayList.size()) {
            xa7Var = (xa7) arrayList.get(i);
        } else {
            xa7Var = null;
        }
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (Z0 = ij7.s1(this.c).Z0(j)) != null) {
            this.e0.setSelectedReactionAnimated(ud9.e(Z0));
        }
    }

    public final void q(q06 q06Var) {
        int i = vxb.y8;
        rxb rxbVar = this.b;
        q06Var.W(vxb.p1(0.06f, vxb.u0(i, rxbVar)));
        q06Var.T(this.k0, g4e.k(rxbVar), false);
        ViewGroup viewGroup = q06Var.H;
        this.Z = viewGroup;
        this.G.addView(viewGroup, x2f.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        ro6 ro6Var;
        yd2 yd2Var;
        int i;
        int i2;
        yd2 yd2Var2;
        ArrayList arrayList2;
        sa7 sa7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            ro6Var = this.P;
            if (i4 >= size) {
                break;
            }
            xa7 xa7Var = (xa7) arrayList.get(i4);
            if (xa7Var.B2()) {
                sa7 sa7Var2 = (sa7) ro6Var.f(xa7Var.e1());
                if (sa7Var2 == null) {
                    sa7Var2 = new sa7();
                    sa7Var2.n = false;
                    long d1 = xa7Var.d1();
                    sa7Var2.a = d1;
                    ro6Var.k(d1, sa7Var2);
                }
                ArrayList arrayList3 = sa7Var2.d;
                if (sa7Var2.d(xa7Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((xa7) arrayList3.get(i5)).f1() != xa7Var.f1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(xa7Var);
                            break;
                        }
                    }
                }
            } else if (xa7Var.e1() != 0) {
                xa7Var.k.grouped_id = 0L;
                xa7Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < ro6Var.m(); i6++) {
            ((sa7) ro6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            xa7 xa7Var2 = (xa7) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                yd2 yd2Var3 = this.B0;
                if (yd2Var3 == null) {
                    yd2 yd2Var4 = new yd2(getContext(), this.c, true, null, this.b);
                    this.B0 = yd2Var4;
                    yd2Var = yd2Var4;
                } else {
                    yd2Var = yd2Var3;
                }
                yd2Var.i6 = false;
                yd2Var.k6 = false;
                yd2Var.l6 = false;
                yd2Var.m6 = false;
                yd2Var.n6 = false;
                sa7 sa7Var3 = (sa7) ro6Var.f(xa7Var2.d1());
                hm hmVar = yd2Var.U0;
                hmVar.p0 = true;
                ImageReceiver imageReceiver = yd2Var.F7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = yd2Var.Y7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = yd2Var.K7;
                imageReceiver3.p0 = true;
                if (sa7Var3 != null) {
                    ArrayList arrayList5 = sa7Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != sa7Var3.f.size()) {
                            sa7Var3.a();
                        }
                        yd2Var.Rd = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            xa7 xa7Var3 = (xa7) arrayList5.get(i9);
                            pa7 d = sa7Var3.d(xa7Var3);
                            if (d != null && (d.l & 4) != 0) {
                                yd2 yd2Var5 = yd2Var;
                                arrayList2 = arrayList5;
                                sa7Var = sa7Var3;
                                yd2Var5.z3(xa7Var3, sa7Var, false, false, false, false);
                                yd2Var2 = yd2Var5;
                                i2 += yd2Var2.g7;
                            } else {
                                sa7 sa7Var4 = sa7Var3;
                                yd2Var2 = yd2Var;
                                arrayList2 = arrayList5;
                                sa7Var = sa7Var4;
                            }
                            i9++;
                            sa7 sa7Var5 = sa7Var;
                            arrayList5 = arrayList2;
                            yd2Var = yd2Var2;
                            sa7Var3 = sa7Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                yd2Var.z3(xa7Var2, sa7Var3, false, false, false, false);
                hmVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                yd2Var.W3();
                i2 = yd2Var.g7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        uc7 uc7Var = this.K;
        uc7Var.getAdapter().f();
        int b = uc7Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, bm.M(12.0f), true);
    }

    public final i02 s(i02 i02Var, boolean z, View.OnClickListener onClickListener) {
        this.W = i02Var;
        pc7 pc7Var = new pc7(this, getContext(), i02Var.d, this.b, i02Var, z);
        this.X = pc7Var;
        pc7Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        i02 i02Var2 = this.W;
        pc7 pc7Var2 = this.X;
        pc7Var2.H = i02Var2.H;
        pc7Var2.t0 = i02Var2.t0;
        pc7Var2.f0.t(i02Var2.f0.i, false, true);
        pc7Var2.g0 = i02Var2.g0;
        pc7Var2.setEmoji(i02Var2.n.f[0]);
        pc7Var2.i(i02Var2.x, i02Var2.w, true);
        pc7Var2.S.e(true, i02Var2.S.c);
        pc7Var2.F.e(true, i02Var2.F.c);
        int i = i02Var2.L;
        int i2 = i02Var2.M;
        pc7Var2.L = i;
        pc7Var2.M = i2;
        float f = i02Var2.P;
        float f2 = i02Var2.Q;
        pc7Var2.P = f;
        pc7Var2.Q = f2;
        this.X.S.e(true, i02Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(i02Var.getWidth(), i02Var.getHeight()));
        i02 i02Var3 = this.W;
        i02Var.getHeight();
        this.Y = i02Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override
    public final void show() {
        if (!bm.N1(getContext())) {
            return;
        }
        yya.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        g3a.d(new jmc() {
            @Override
            public final void a(Object obj, Object obj2) {
                yc7 yc7Var = yc7.this;
                yc7Var.o(false, alpha);
                yc7Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                yc7Var.h = paint;
                Bitmap bitmap = yc7Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                yc7Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                yc7Var.n = new Matrix();
                f55 f55Var = yc7Var.j0;
                f55Var.c((Bitmap) obj2);
                em0.d(f55Var, yc7Var.F);
                ViewGroup viewGroup = yc7Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        nc7 nc7Var = this.H;
        if (nc7Var != null) {
            nc7Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        mub mubVar = null;
        if (i > 0) {
            mubVar = new mub(g9b.c1(false, fi6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o());
        }
        this.C0 = mubVar;
        if (this.D0 == null) {
            Paint paint = new Paint(1);
            this.D0 = paint;
            paint.setColor(1073741824);
        }
        this.K.invalidate();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.N;
            if (i2 < arrayList.size()) {
                xa7 xa7Var = (xa7) arrayList.get(i2);
                if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null) {
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    messageMedia.spoiler = z;
                }
                i2++;
            } else {
                this.L.f();
                return;
            }
        }
    }

    public final void u() {
        if (this.f0) {
            return;
        }
        this.g0 = false;
        this.f0 = true;
        this.e0.m(null, null, true);
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(f73.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
