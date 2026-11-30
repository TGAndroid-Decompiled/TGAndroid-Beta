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
public class z87 extends Dialog implements hq7 {
    public boolean A0;
    public fc2 B0;
    public mob C0;
    public Paint D0;
    public float E;
    public final o87 F;
    public final u87 G;
    public final o87 H;
    public long I;
    public ul J;
    public final v87 K;
    public final ml2 L;
    public final h67 M;
    public final ArrayList N;
    public int O;
    public final ik6 P;
    public fc2 Q;
    public int R;
    public wx1 S;
    public final Paint T;
    public c U;
    public mw1 V;
    public ez1 W;
    public q87 X;
    public int Y;
    public ViewGroup Z;
    public final Context a;
    public final p87 a0;
    public final trb b;
    public boolean b0;
    public final int c;
    public float c0;
    public os5 d;
    public FrameLayout d0;
    public Bitmap e;
    public r87 e0;
    public BitmapShader f;
    public boolean f0;
    public boolean g0;
    public Paint h;
    public boolean h0;
    public final gta i0;
    public final f15 j0;
    public final ll0 k0;
    public RectF l0;
    public zi4 m0;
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
    public fc2 v0;
    public boolean w;
    public float w0;
    public boolean x;
    public float x0;
    public boolean y;
    public final Rect y0;
    public ValueAnimator z0;

    public z87(Context context, trb trbVar) {
        super(context, 2131755352);
        int i = wec.t0;
        this.c = i;
        this.d = os5.e;
        this.N = new ArrayList();
        this.P = new ik6();
        this.T = new Paint(1);
        this.o0 = new int[2];
        this.r0 = new int[2];
        this.s0 = new float[4];
        this.u0 = false;
        this.y0 = new Rect();
        this.a = context;
        this.b = trbVar;
        hl.T(getWindow());
        o87 o87Var = new o87(this, context, (byte) 1);
        this.F = o87Var;
        this.i0 = gta.d(1, o87Var, o87Var);
        o87Var.setOnClickListener(new View.OnClickListener(this) {
            public final z87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z87 z87Var = this.b;
                switch (b) {
                    case 0:
                        z87Var.onBackPressed();
                        return;
                    default:
                        z87Var.onBackPressed();
                        return;
                }
            }
        });
        o87Var.getViewTreeObserver().addOnGlobalFocusChangeListener(new v72(this, (byte) 1));
        f15 f15Var = new f15();
        this.j0 = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.k0 = ll0Var;
        ll0Var.h = new xmc(o87Var);
        ll0Var.i = o87Var;
        u87 u87Var = new u87(this, context, trbVar);
        this.G = u87Var;
        u87Var.setClipToPadding(false);
        o87Var.addView(u87Var, rwe.e(-1, -1, 119));
        h44 h44Var = new h44(this, (byte) 19);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(o87Var, h44Var);
        v87 v87Var = new v87(this, context, trbVar);
        this.K = v87Var;
        v87Var.setOnClickListener(new View.OnClickListener(this) {
            public final z87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z87 z87Var = this.b;
                switch (b) {
                    case 0:
                        z87Var.onBackPressed();
                        return;
                    default:
                        z87Var.onBackPressed();
                        return;
                }
            }
        });
        v87Var.setOnItemClickListener(new di4(this, (byte) 12));
        v87Var.setOnScrollListener(new dp2(this, (byte) 26));
        v87Var.setItemAnimator(new jb2(null, v87Var, trbVar));
        h67 h67Var = new h67(this, (byte) 2);
        this.M = h67Var;
        h67Var.O = new cr1(this, (byte) 10);
        v87Var.setLayoutManager(h67Var);
        v87Var.i(new dr1((byte) 10));
        ml2 ml2Var = new ml2(this, context, trbVar, (byte) 1);
        this.L = ml2Var;
        v87Var.setAdapter(ml2Var);
        v87Var.setVerticalScrollBarEnabled(false);
        v87Var.setOverScrollMode(2);
        u87Var.addView(v87Var, rwe.c(-2.0f, -1));
        o87 o87Var2 = new o87(this, context, (byte) 0);
        this.H = o87Var2;
        o87Var.addView(o87Var2, rwe.c(-1.0f, -1));
        this.a0 = new p87(this, o87Var2, i);
    }

    public final void a(e eVar) {
        l53 l53Var;
        if (this.e0 == null && eVar != null) {
            int i = this.c;
            ef7.s1(i).E0();
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.d0 = frameLayout;
            frameLayout.setClipChildren(false);
            this.d0.setClipToPadding(false);
            this.d0.setPadding(0, 0, 0, hl.M(24.0f));
            ?? w79Var = new w79(5, this.c, this.b, getContext(), null);
            this.e0 = w79Var;
            w79Var.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setPadding(hl.M(4.0f), hl.M(22.0f), hl.M(4.0f), hl.M(22.0f));
            this.e0.setDelegate(new s87(this, eVar));
            this.e0.setTop(false);
            this.e0.setClipChildren(false);
            this.e0.setClipToPadding(false);
            this.e0.setVisibility(0);
            this.e0.setHint(xd6.M0(2131754436, null));
            this.e0.setBubbleOffset(hl.M(-25.0f));
            this.e0.setMiniBubblesOffset(hl.M(2.0f));
            this.G.addView(this.d0, rwe.d(-2, 300.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
            this.d0.addView(this.e0, rwe.d(-1, 116.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            this.e0.setScaleY(0.4f);
            this.e0.setScaleX(0.4f);
            this.e0.setAlpha(0.0f);
            TLRPC.messages_AvailableEffects messages_availableeffects = ef7.s1(i).X4;
            if (messages_availableeffects != null && !messages_availableeffects.effects.isEmpty()) {
                u();
            } else {
                lq7.f(i).b(this, lq7.v3);
            }
            r87 r87Var = this.e0;
            if (r87Var != null && !r87Var.h1) {
                r87Var.h1 = true;
                r87Var.i1 = true;
                p53 p53Var = r87Var.y0;
                if (p53Var != null && (l53Var = p53Var.m) != null && !l53Var.M1) {
                    l53Var.M1 = true;
                    l53Var.N1 = true;
                    c4a c4aVar = l53Var.i0;
                    if (c4aVar != null) {
                        c4aVar.invalidate();
                    }
                    s3a s3aVar = l53Var.j0;
                    if (s3aVar != null) {
                        s3aVar.invalidate();
                    }
                }
            }
            new vz5(this.F, false, new lk3(this, (byte) 29));
        }
    }

    public final void b(int[] iArr) {
        qx qxVar = this.n0;
        if (qxVar != null) {
            int[] iArr2 = (int[]) qxVar.c;
            orc orcVar = (orc) qxVar.d;
            if (!qxVar.b || (!orcVar.H3 && orcVar.isAttachedToWindow() && !orcVar.l0.isEmpty())) {
                int[] iArr3 = orcVar.I3;
                RectF rectF = orcVar.l0;
                orcVar.getLocationOnScreen(iArr3);
                iArr2[0] = (int) (rectF.centerX() + iArr3[0]);
                iArr2[1] = (int) (rectF.centerY() + iArr3[1]);
                qxVar.b = true;
            }
            int i = iArr2[0];
            int[] iArr4 = this.o0;
            iArr4[0] = i;
            iArr4[1] = iArr2[1];
            iArr[0] = hl.M(22.0f) + ((i - this.W.l()) - hl.M(6.0f));
            iArr[1] = hl.M(22.0f) + (iArr4[1] - this.W.getHeight());
            return;
        }
        this.W.getLocationOnScreen(iArr);
        iArr[0] = b00.A(6.0f, this.W.getWidth() - this.W.l(), iArr[0]);
    }

    public final void c(Runnable runnable, boolean z) {
        boolean z2;
        r87 r87Var;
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
        if (!z && (r87Var = this.e0) != null && this.f0) {
            r87Var.b();
            if (this.e0.getReactionsWindow() != null && this.e0.getReactionsWindow().a != null) {
                this.e0.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
            }
            this.e0.animate().alpha(0.01f).translationY(-hl.M(12.0f)).scaleX(0.6f).scaleY(0.6f).setDuration(180L).start();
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
        this.z0.setInterpolator(v43.h);
        this.z0.setDuration(350L);
        this.z0.start();
    }

    public final void d(a77 a77Var) {
        v67 j = j(a77Var);
        if (j != null) {
            j.a();
            ArrayList arrayList = j.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e((a77) obj);
            }
            return;
        }
        e(a77Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.messages_AvailableEffects messages_availableeffects;
        if (i == lq7.v3 && (messages_availableeffects = ef7.s1(this.c).X4) != null && !messages_availableeffects.effects.isEmpty()) {
            u();
        }
    }

    @Override
    public final void dismiss() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        q87 q87Var = this.X;
        if (q87Var != null) {
            q87Var.invalidate();
        }
        ez1 ez1Var = this.W;
        if (ez1Var != null) {
            ez1Var.invalidate();
        }
        c(new k87(this, (byte) 2), false);
        this.F.invalidate();
        lq7.f(this.c).n(this, lq7.v3);
    }

    public final void e(a77 a77Var) {
        fc2 fc2Var;
        v87 v87Var = this.K;
        if (v87Var == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < v87Var.getChildCount()) {
                View childAt = v87Var.getChildAt(i2);
                if (childAt instanceof fc2) {
                    fc2Var = (fc2) childAt;
                    if (fc2Var.getMessageObject() == a77Var) {
                        break;
                    }
                }
                i2++;
            } else {
                fc2Var = null;
                break;
            }
        }
        fc2 fc2Var2 = fc2Var;
        int i3 = -1;
        while (true) {
            ArrayList arrayList = this.N;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == a77Var) {
                i3 = (arrayList.size() - 1) - i;
            }
            i++;
        }
        if (fc2Var2 == null) {
            v87Var.getAdapter().g(i3);
            return;
        }
        a77Var.M1 = true;
        fc2Var2.z3(a77Var, fc2Var2.getCurrentMessagesGroup(), fc2Var2.K2(), fc2Var2.L2(), fc2Var2.C2(), false);
        v87Var.getAdapter().g(i3);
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
        gta.f(false);
        gta gtaVar = this.i0;
        if (gtaVar != null) {
            gtaVar.b(this.F);
        }
        super.dismiss();
        lq7.f(this.c).n(this, lq7.v3);
    }

    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (this.C0 != null && this.D0 != null) {
            float f5 = (f + f3) / 2.0f;
            float f6 = (f2 + f4) / 2.0f;
            float M = hl.M(28.0f) + this.C0.c;
            RectF rectF = hl.P;
            float f7 = M / 2.0f;
            float f8 = f5 - f7;
            float M2 = hl.M(32.0f) / 2.0f;
            rectF.set(f8, f6 - M2, f5 + f7, f6 + M2);
            canvas.save();
            canvas.drawRoundRect(rectF, M2, M2, this.D0);
            this.C0.c(f8 + hl.M(14.0f), f6, 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final long i() {
        a77 messageObject;
        if (!this.q0 && this.e0 != null) {
            if (this.l0 != null) {
                this.q0 = true;
                return this.I;
            }
            fc2 fc2Var = this.Q;
            if (fc2Var != null && (messageObject = fc2Var.getMessageObject()) != null) {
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

    public final v67 j(a77 a77Var) {
        if (a77Var.c1() != 0) {
            v67 v67Var = (v67) this.P.f(a77Var.c1());
            if (v67Var == null || (v67Var.d.size() > 1 && v67Var.d(a77Var) != null)) {
                return v67Var;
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
        h67 h67Var;
        int i;
        v87 v87Var = this.K;
        if (v87Var != null && v87Var.getAdapter() != null && (h67Var = this.M) != null) {
            int b = v87Var.getAdapter().b();
            if (z) {
                if (b > 10) {
                    i = b % 10;
                } else {
                    i = 0;
                }
            } else {
                i = b - 1;
            }
            h67Var.h1(i, hl.M(12.0f), z);
            this.A0 = z;
        }
    }

    public final void o(boolean z, float f) {
        qx qxVar = this.n0;
        if (qxVar != null) {
            orc orcVar = (orc) qxVar.d;
            orcVar.H3 = z;
            orcVar.invalidate();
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
            hl.u1(getCurrentFocus());
            this.b0 = false;
            return;
        }
        r87 r87Var = this.e0;
        if (r87Var != null && r87Var.getReactionsWindow() != null) {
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
        o87 o87Var = this.F;
        setContentView(o87Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        attributes.softInputMode = 16;
        attributes.flags = (attributes.flags & (-3)) | (-1945959040);
        window.setAttributes(attributes);
        o87Var.setSystemUiVisibility(256);
        hl.k3(o87Var, !xrb.I.o());
    }

    public final void p(long j) {
        int i;
        a77 a77Var;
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
            a77Var = (a77) arrayList.get(i);
        } else {
            a77Var = null;
        }
        if (a77Var != null) {
            TLRPC.Message message = a77Var.k;
            message.flags2 |= 4;
            message.effect = j;
        }
        if (this.e0 != null && (Z0 = ef7.s1(this.c).Z0(j)) != null) {
            this.e0.setSelectedReactionAnimated(k89.e(Z0));
        }
    }

    public final void q(jw5 jw5Var) {
        int i = xrb.E8;
        trb trbVar = this.b;
        jw5Var.W(xrb.p1(0.06f, xrb.v0(i, trbVar)));
        jw5Var.T(this.k0, cyd.k(trbVar), false);
        ViewGroup viewGroup = jw5Var.F;
        this.Z = viewGroup;
        this.G.addView(viewGroup, rwe.c(-2.0f, -2));
    }

    public final void r(ArrayList arrayList) {
        ik6 ik6Var;
        fc2 fc2Var;
        int i;
        int i2;
        fc2 fc2Var2;
        ArrayList arrayList2;
        v67 v67Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int size = arrayList.size();
            ik6Var = this.P;
            if (i4 >= size) {
                break;
            }
            a77 a77Var = (a77) arrayList.get(i4);
            if (a77Var.z2()) {
                v67 v67Var2 = (v67) ik6Var.f(a77Var.d1());
                if (v67Var2 == null) {
                    v67Var2 = new v67();
                    v67Var2.n = false;
                    long c1 = a77Var.c1();
                    v67Var2.a = c1;
                    ik6Var.k(c1, v67Var2);
                }
                ArrayList arrayList3 = v67Var2.d;
                if (v67Var2.d(a77Var) == null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList3.size()) {
                            if (((a77) arrayList3.get(i5)).e1() != a77Var.e1()) {
                                i5++;
                            }
                        } else {
                            arrayList3.add(a77Var);
                            break;
                        }
                    }
                }
            } else if (a77Var.d1() != 0) {
                a77Var.k.grouped_id = 0L;
                a77Var.e = 0L;
            }
            i4++;
        }
        for (int i6 = 0; i6 < ik6Var.m(); i6++) {
            ((v67) ik6Var.n(i6)).a();
        }
        ArrayList arrayList4 = this.N;
        arrayList4.addAll(arrayList);
        int i7 = 0;
        while (i7 < arrayList4.size()) {
            int i8 = this.O;
            a77 a77Var2 = (a77) arrayList4.get(i7);
            if (getContext() == null) {
                i = i7;
                i2 = 0;
            } else {
                fc2 fc2Var3 = this.B0;
                if (fc2Var3 == null) {
                    fc2 fc2Var4 = new fc2(getContext(), this.c, true, null, this.b);
                    this.B0 = fc2Var4;
                    fc2Var = fc2Var4;
                } else {
                    fc2Var = fc2Var3;
                }
                fc2Var.f6 = false;
                fc2Var.h6 = false;
                fc2Var.i6 = false;
                fc2Var.j6 = false;
                fc2Var.k6 = false;
                v67 v67Var3 = (v67) ik6Var.f(a77Var2.c1());
                nl nlVar = fc2Var.U0;
                nlVar.p0 = true;
                ImageReceiver imageReceiver = fc2Var.A7;
                imageReceiver.p0 = true;
                ImageReceiver imageReceiver2 = fc2Var.T7;
                imageReceiver2.p0 = true;
                ImageReceiver imageReceiver3 = fc2Var.F7;
                imageReceiver3.p0 = true;
                if (v67Var3 != null) {
                    ArrayList arrayList5 = v67Var3.d;
                    if (arrayList5.size() != 1) {
                        if (arrayList5.size() != v67Var3.f.size()) {
                            v67Var3.a();
                        }
                        fc2Var.ud = 0;
                        int i9 = 0;
                        i2 = 0;
                        while (i9 < arrayList5.size()) {
                            a77 a77Var3 = (a77) arrayList5.get(i9);
                            s67 d = v67Var3.d(a77Var3);
                            if (d != null && (d.l & 4) != 0) {
                                fc2 fc2Var5 = fc2Var;
                                arrayList2 = arrayList5;
                                v67Var = v67Var3;
                                fc2Var5.y3(a77Var3, v67Var, false, false, false, false);
                                fc2Var2 = fc2Var5;
                                i2 += fc2Var2.b7;
                            } else {
                                v67 v67Var4 = v67Var3;
                                fc2Var2 = fc2Var;
                                arrayList2 = arrayList5;
                                v67Var = v67Var4;
                            }
                            i9++;
                            v67 v67Var5 = v67Var;
                            arrayList5 = arrayList2;
                            fc2Var = fc2Var2;
                            v67Var3 = v67Var5;
                        }
                        i = i7;
                    }
                }
                i = i7;
                fc2Var.y3(a77Var2, v67Var3, false, false, false, false);
                nlVar.p0 = false;
                imageReceiver.p0 = false;
                imageReceiver2.p0 = false;
                imageReceiver3.p0 = false;
                fc2Var.S3();
                i2 = fc2Var.b7;
            }
            this.O = Math.max(i8, i2);
            i7 = i + 1;
        }
        v87 v87Var = this.K;
        v87Var.getAdapter().f();
        int b = v87Var.getAdapter().b();
        if (b > 10) {
            i3 = b % 10;
        }
        this.M.h1(i3, hl.M(12.0f), true);
    }

    public final ez1 s(ez1 ez1Var, boolean z, View.OnClickListener onClickListener) {
        this.W = ez1Var;
        q87 q87Var = new q87(this, getContext(), ez1Var.d, this.b, ez1Var, z);
        this.X = q87Var;
        q87Var.setScaleX(this.W.getScaleX());
        this.X.setScaleY(this.W.getScaleY());
        ez1 ez1Var2 = this.W;
        q87 q87Var2 = this.X;
        q87Var2.H = ez1Var2.H;
        q87Var2.t0 = ez1Var2.t0;
        q87Var2.f0.t(ez1Var2.f0.i, false, true);
        q87Var2.g0 = ez1Var2.g0;
        q87Var2.setEmoji(ez1Var2.n.f[0]);
        q87Var2.i(ez1Var2.x, ez1Var2.w, true);
        q87Var2.S.e(true, ez1Var2.S.c);
        q87Var2.F.e(true, ez1Var2.F.c);
        int i = ez1Var2.L;
        int i2 = ez1Var2.M;
        q87Var2.L = i;
        q87Var2.M = i2;
        float f = ez1Var2.P;
        float f2 = ez1Var2.Q;
        q87Var2.P = f;
        q87Var2.Q = f2;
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
        if (!hl.L1(getContext())) {
            return;
        }
        gta.f(true);
        super.show();
        final float alpha = this.W.getAlpha();
        o(true, alpha);
        dy9.d(new ggc() {
            @Override
            public final void a(Object obj, Object obj2) {
                z87 z87Var = z87.this;
                z87Var.o(false, alpha);
                z87Var.e = (Bitmap) obj;
                Paint paint = new Paint(1);
                z87Var.h = paint;
                Bitmap bitmap = z87Var.e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                z87Var.f = bitmapShader;
                paint.setShader(bitmapShader);
                z87Var.n = new Matrix();
                f15 f15Var = z87Var.j0;
                f15Var.a((Bitmap) obj2);
                uk0.c(f15Var, z87Var.F);
                ViewGroup viewGroup = z87Var.Z;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        });
        o87 o87Var = this.H;
        if (o87Var != null) {
            o87Var.bringToFront();
        }
        c(null, true);
    }

    public final void t(long j) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        mob mobVar = null;
        if (i > 0) {
            mobVar = new mob(h3b.a1(false, xd6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, hl.o());
        }
        this.C0 = mobVar;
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
                a77 a77Var = (a77) arrayList.get(i2);
                if (a77Var != null && (message = a77Var.k) != null && (messageMedia = message.media) != null) {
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
        this.e0.animate().scaleY(1.0f).scaleX(1.0f).alpha(1.0f).setDuration(420L).setInterpolator(v43.h).start();
        this.e0.p(false);
    }

    public void m(long j) {
    }
}
