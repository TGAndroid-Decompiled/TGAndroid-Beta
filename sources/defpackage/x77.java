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
public class x77 extends Dialog implements ap7 {
    public boolean A0;
    public ec2 B0;
    public enb C0;
    public Paint D0;
    public float E;
    public final m77 F;
    public final s77 G;
    public final m77 H;
    public long I;
    public tl J;
    public final t77 K;
    public final ll2 L;
    public final f57 M;
    public final ArrayList N;
    public int O;
    public final ej6 P;
    public ec2 Q;
    public int R;
    public wx1 S;
    public final Paint T;
    public c U;
    public mw1 V;
    public ez1 W;
    public o77 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final n77 a0;
    public final kqb b;
    public boolean b0;
    public final int c;
    public float c0;
    public lr5 d;
    public FrameLayout d0;
    public Bitmap e;
    public p77 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final yra i0;
    public final k05 j0;
    public final ll0 k0;
    public RectF l0;
    public si4 m0;
    public Matrix n;
    public qx n0;
    public final int[] o0;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public final int[] r0;
    public boolean s;
    public final float[] s0;
    public boolean t0;
    public boolean u0;
    public ec2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public x77(Context context, kqb kqbVar) {
        super(context, 2131755352);
        int i = pdc.t0;
        this.c = i;
        this.d = lr5.e;
        this.N = new ArrayList();
        this.P = new ej6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = kqbVar;
        gl.T(getWindow());
        m77 m77Var = new m77(this, context, (byte) 1);
        this.F = m77Var;
        this.i0 = yra.d(1, m77Var, m77Var);
        m77Var.setOnClickListener(new View.OnClickListener(this) {
            public final x77 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x77 x77Var = this.b;
                switch (b) {
                    case 0:
                        x77Var.onBackPressed();
                        return;
                    default:
                        x77Var.onBackPressed();
                        return;
                }
            }
        });
        m77Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new u72(this, (byte) 1));
        k05 k05Var = new k05();
        this.j0 = k05Var;
        ll0 ll0Var = new ll0(k05Var, k05Var, k05Var);
        this.k0 = ll0Var;
        ll0Var.h = new plc(m77Var);
        ll0Var.i = m77Var;
        s77 s77Var = new s77(this, context, kqbVar);
        this.G = s77Var;
        s77Var.setClipToPadding(false);
        m77Var.addView(s77Var, que.e(-1, -1, 119));
        jj3 jj3Var = new jj3(this, (byte) 21);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(m77Var, jj3Var);
        t77 t77Var = new t77(this, context, kqbVar);
        this.K = t77Var;
        t77Var.setOnClickListener(new View.OnClickListener(this) {
            public final x77 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x77 x77Var = this.b;
                switch (b) {
                    case 0:
                        x77Var.onBackPressed();
                        return;
                    default:
                        x77Var.onBackPressed();
                        return;
                }
            }
        });
        t77Var.setOnItemClickListener(new wh4(this, (byte) 12));
        t77Var.setOnScrollListener(new cp2(this, (byte) 26));
        t77Var.setItemAnimator(new ib2(null, t77Var, kqbVar));
        f57 f57Var = new f57(this, (byte) 2);
        this.M = f57Var;
        f57Var.O = new cr1(this, (byte) 10);
        t77Var.setLayoutManager(f57Var);
        t77Var.i(new dr1((byte) 10));
        ll2 ll2Var = new ll2(this, context, kqbVar, (byte) 1);
        this.L = ll2Var;
        t77Var.setAdapter(ll2Var);
        t77Var.setVerticalScrollBarEnabled(false);
        t77Var.setOverScrollMode(2);
        s77Var.addView(t77Var, que.c(-2.0f, -1));
        m77 m77Var2 = new m77(this, context, (byte) 0);
        this.H = m77Var2;
        m77Var.addView(m77Var2, que.c(-1.0f, -1));
        this.a0 = new n77(this, m77Var2, i);
    }

    public final void a(e eVar) {
        j53 j53Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            ce7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, gl.M(24.0f));
            ?? q69Var = new q69(5, this.c, this.b, getContext(), null);
            this.e0 = q69Var;
            q69Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(gl.M(4.0f), gl.M(22.0f), gl.M(4.0f), gl.M(22.0f));
            this.e0.setDelegate(new q77(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(sc6.M0(2131754436, null));
            this.e0.setBubbleOffset(gl.M(-25.0f));
            this.e0.setMiniBubblesOffset(gl.M(2.0f));
            this.G.addView(this.d0, que.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, que.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = ce7.s1(i).X4;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                ep7.f(i).b(this, ep7.w3);
            }
            p77 p77Var = this.e0;
            if (p77Var != null && !p77Var.h1) {
                p77Var.h1 = true;
                p77Var.i1 = true;
                n53 n53Var = p77Var.y0;
                if (n53Var != null && (j53Var = n53Var.m) != null && !j53Var.M1) {
                    j53Var.M1 = true;
                    j53Var.N1 = true;
                    v2a v2aVar = j53Var.i0;
                    if (v2aVar != null) {
                        v2aVar.invalidate();
                    }
                    l2a l2aVar = j53Var.j0;
                    if (l2aVar != null) {
                        l2aVar.invalidate();
                    }
                }
            }
            new sy5(this.F, false, new ik3(this, (byte) 29));
        }
    }

    public final void b(int[] iArr) {
        qx qxVar = this.n0;
        if (qxVar != null) {
            int[] iArr2 = (int[]) qxVar.c;
            eqc eqcVar = (eqc) qxVar.d;
            if (!qxVar.b || (!eqcVar.H3 && eqcVar.isAttachedToWindow() && !eqcVar.l0.isEmpty())) {
                int[] iArr3 = eqcVar.I3;
                RectF rectF = eqcVar.l0;
                eqcVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                qxVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.o0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = gl.M(22.0f) + ((i - this.W.l()) - gl.M(6.0f));
            iArr[1] = gl.M(22.0f) + (iArr4[1] - this.W.getHeight());
            return;
        }
        this.W.getLocationOnScreen(iArr);
        iArr[0] = b00.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        p77 p77Var;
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
            m8.i((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.Z);
        }
        float f = 0.0f;
        if (!z && (p77Var = this.e0) != null && this.f0) {
            p77Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-gl.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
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
        ofFloat.addUpdateListener(new d20((byte) 6, this, z2));
        this.z0.addListener(new x5(this, z, z2, runnable));
        this.z0.setInterpolator(t43.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(y57 y57Var) {
        t57 j = j(y57Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((y57) obj);
            }
            return;
        }
        e(y57Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == ep7.w3 && (messages_availableeffects = ce7.s1(this.c).X4) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        o77 o77Var = this.X;
        if (o77Var != null) {
            o77Var.invalidate();
        }
        ez1 ez1Var = this.W;
        if (ez1Var != null) {
            ez1Var.invalidate();
        }
        c(new i77(this, (byte) 2), false);
        this.F.invalidate();
        ep7.f(this.c).n(this, ep7.w3);
    }

    public final void e(y57 y57Var) {
        ec2 ec2Var;
        t77 t77Var = this.K;
        if (t77Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < t77Var.getChildCount()) {
                View childAt = t77Var.getChildAt(i2);
                if (childAt instanceof ec2) {
                    ec2Var = (ec2) childAt;
                    if (ec2Var.getMessageObject() == y57Var) {
                        break;
                    }
                }
                i2++;
            } else {
                ec2Var = null;
                break;
            }
        }
        ec2 ec2Var2 = ec2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == y57Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (ec2Var2 == null) {
            t77Var.getAdapter().g(i3);
            return;
        }
        y57Var.M1 = true;
        ec2Var2.z3(y57Var, ec2Var2.getCurrentMessagesGroup(), ec2Var2.K2(), ec2Var2.L2(), ec2Var2.C2(), false);
        t77Var.getAdapter().g(i3);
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
        yra.f(false);
        yra yraVar = this.i0;
        if (yraVar != null) {
            yraVar.b(this.F);
        }
        super.dismiss();
        ep7.f(this.c).n(this, ep7.w3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 != null && this.D0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = gl.M(28.0f) + this.C0.c;
            RectF rectF = gl.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = gl.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.D0);
            this.C0.c(f8 + gl.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        y57 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            ec2 ec2Var = this.Q;
            if (ec2Var != null && (messageObject = ec2Var.getMessageObject()) != null) {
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

    public final t57 j(y57 y57Var) {
        if (y57Var.c1() != 0) {
            t57 t57Var = (t57) this.P.f(y57Var.c1());
            if (t57Var == null || (t57Var.d.size() > 1 && t57Var.d(y57Var) != null)) {
                return t57Var;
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
        f57 f57Var;
        int i;
        t77 t77Var = this.K;
        if (t77Var != null && t77Var.getAdapter() != null && (f57Var = this.M) != null) {
            int b = t77Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            f57Var.h1(i, gl.M(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        qx qxVar = this.n0;
        if (qxVar != null) {
            eqc eqcVar = (eqc) qxVar.d;
            eqcVar.H3 = z;
            eqcVar.invalidate();
            return;
        }
        ez1 ez1Var = this.W;
        if (ez1Var != null) {
            if (z) {
                f = 0.0f;
            }
            ez1Var.setAlpha(f);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.b0) {
            gl.u1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        p77 p77Var = this.e0;
        if (p77Var != null && p77Var.getReactionsWindow() != null) {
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
        m77 m77Var = this.F;
        setContentView(m77Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        m77Var.setSystemUiVisibility(256);
        gl.k3(m77Var, !pqb.I.o());
    }

    public final void p(long j) {
        int i;
        y57 y57Var;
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
            y57Var = (y57) arrayList.get(i);
        } else {
            y57Var = null;
        }
        if (y57Var != null) {
            TLRPC.Message message = y57Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (Z0 = ce7.s1(this.c).Z0(j)) != null) {
            this.e0.setSelectedReactionAnimated(e79.e(Z0));
        }
    }

    public final void q(gv5 gv5Var) {
        int i = pqb.E8;
        kqb kqbVar = this.b;
        gv5Var.W(pqb.p1(0.06f, pqb.v0(i, kqbVar)));
        gv5Var.T(this.k0, awd.k(kqbVar), false);
        ViewGroup viewGroup = gv5Var.F;
        this.Z = viewGroup;
        this.G.addView(viewGroup, que.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        ej6 ej6Var;
        ec2 ec2Var;
        int i;
        int i2;
        ec2 ec2Var2;
        ArrayList arrayList2;
        t57 t57Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            ej6Var = this.P;
            if (i4 >= size) {
                break;
            }
            y57 y57Var = (y57) arrayList.get(i4);
            if (y57Var.z2()) {
                t57 t57Var2 = (t57) ej6Var.f(y57Var.d1());
                if (t57Var2 == null) {
                    t57Var2 = new t57();
                    t57Var2.n = false;
                    long c1 = y57Var.c1();
                    t57Var2.a = c1;
                    ej6Var.k(c1, t57Var2);
                }
                ArrayList arrayList3 = t57Var2.d;
                if (t57Var2.d(y57Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((y57) arrayList3.get(i5)).e1() != y57Var.e1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(y57Var);
                            break;
                        }
                    }
                }
            } else if (y57Var.d1() != 0) {
                y57Var.k.grouped_id = 0L;
                y57Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < ej6Var.m(); i6++) {
            ((t57) ej6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            y57 y57Var2 = (y57) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                ec2 ec2Var3 = this.B0;
                if (ec2Var3 == null) {
                    ec2 ec2Var4 = new ec2(getContext(), this.c, true, null, this.b);
                    this.B0 = ec2Var4;
                    ec2Var = ec2Var4;
                } else {
                    ec2Var = ec2Var3;
                }
                ec2Var.f6 = false;
                ec2Var.h6 = false;
                ec2Var.i6 = false;
                ec2Var.j6 = false;
                ec2Var.k6 = false;
                t57 t57Var3 = (t57) ej6Var.f(y57Var2.c1());
                ml mlVar = ec2Var.U0;
                mlVar.p0 = true;
                ImageReceiver imageReceiver = ec2Var.A7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = ec2Var.T7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = ec2Var.F7;
                imageReceiver3.p0 = true;
                if (t57Var3 != null) {
                    ArrayList arrayList5 = t57Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != t57Var3.f.size()) {
                            t57Var3.a();
                        }
                        ec2Var.ud = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            y57 y57Var3 = (y57) arrayList5.get(i9);
                            q57 d = t57Var3.d(y57Var3);
                            if (d != null && (d.l & 4) != 0) {
                                ec2 ec2Var5 = ec2Var;
                                arrayList2 = arrayList5;
                                t57Var = t57Var3;
                                ec2Var5.y3(y57Var3, t57Var, false, false, false, false);
                                ec2Var2 = ec2Var5;
                                i2 += ec2Var2.b7;
                            } else {
                                t57 t57Var4 = t57Var3;
                                ec2Var2 = ec2Var;
                                arrayList2 = arrayList5;
                                t57Var = t57Var4;
                            }
                            i9++;
                            t57 t57Var5 = t57Var;
                            arrayList5 = arrayList2;
                            ec2Var = ec2Var2;
                            t57Var3 = t57Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                ec2Var.y3(y57Var2, t57Var3, false, false, false, false);
                mlVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                ec2Var.S3();
                i2 = ec2Var.b7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        t77 t77Var = this.K;
        t77Var.getAdapter().f();
        int b = t77Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, gl.M(12.0f), true);
    }

    public final ez1 s(ez1 ez1Var, boolean z, View.OnClickListener onClickListener) {
        this.W = ez1Var;
        o77 o77Var = new o77(this, getContext(), ez1Var.d, this.b, ez1Var, z);
        this.X = o77Var;
        o77Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        ez1 ez1Var2 = this.W;
        o77 o77Var2 = this.X;
        o77Var2.H = ez1Var2.H;
        o77Var2.t0 = ez1Var2.t0;
        o77Var2.f0.t(ez1Var2.f0.i, false, true);
        o77Var2.g0 = ez1Var2.g0;
        o77Var2.setEmoji(ez1Var2.n.f[0]);
        o77Var2.i(ez1Var2.x, ez1Var2.w, true);
        o77Var2.S.e(true, ez1Var2.S.c);
        o77Var2.F.e(true, ez1Var2.F.c);
        int i = ez1Var2.L;
        int i2 = ez1Var2.M;
        o77Var2.L = i;
        o77Var2.M = i2;
        float f = ez1Var2.P;
        float f2 = ez1Var2.Q;
        o77Var2.P = f;
        o77Var2.Q = f2;
        this.X.S.e(true, ez1Var.S.c);
        this.X.setOnClickListener(onClickListener);
        this.G.addView(this.X, new ViewGroup.LayoutParams(ez1Var.getWidth(), ez1Var.getHeight()));
        ez1 ez1Var3 = this.W;
        ez1Var.getHeight();
        this.Y = ez1Var3.m();
        b(this.r0);
        return this.X;
    }

    @Override
    public final void show() {
        if (!gl.L1(getContext())) {
            return;
        }
        yra.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        ww9.d(new zec() {
            @Override
            public final void a(Object obj, Object obj2) {
                x77 x77Var = x77.this;
                x77Var.o(false, alpha);
                x77Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                x77Var.h = paint;
                Bitmap bitmap = x77Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                x77Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                x77Var.n = new Matrix();
                k05 k05Var = x77Var.j0;
                k05Var.a((Bitmap) obj2);
                uk0.c(k05Var, x77Var.F);
                ViewGroup viewGroup = x77Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        m77 m77Var = this.H;
        if (m77Var != null) {
            m77Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        enb enbVar = null;
        if (i > 0) {
            enbVar = new enb(b2b.a1(false, sc6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, gl.o());
        }
        this.C0 = enbVar;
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
                y57 y57Var = (y57) arrayList.get(i2);
                if (y57Var != null && (message = y57Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(t43.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
