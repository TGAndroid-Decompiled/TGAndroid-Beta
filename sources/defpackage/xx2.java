package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.VibrationEffect;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class xx2 {
    public static TextPaint f0;
    public static volatile xx2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public zz7 C;
    private Path D;
    public boolean E;
    public float F;
    public StaticLayout G;
    public long H;
    public int I;
    public Drawable J;
    public boolean K;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout L;
    public float M;
    public final Paint N;
    public zm8 O;
    public d31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final tx2 U;
    public int V;
    public TLRPC.Document W;
    public caa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public wqb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public er6 j;
    public m8 k;
    public vx2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final g15 s;
    public final lm0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public zd y;
    public su z;
    public float e = 0.0f;
    public gs5 q = gs5.e;

    public xx2() {
        g15 g15Var = new g15();
        this.s = g15Var;
        this.t = new lm0(g15Var, g15Var, g15Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = hm.L(200.0f);
        this.N = new Paint(1);
        this.U = new tx2(this);
    }

    public static xx2 e() {
        xx2 xx2Var;
        xx2 xx2Var2 = g0;
        if (xx2Var2 == null) {
            synchronized (PhotoViewer.class) {
                xx2Var = g0;
                if (xx2Var == null) {
                    xx2Var = new xx2();
                    g0 = xx2Var;
                }
            }
            return xx2Var;
        }
        return xx2Var2;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        g89 g89Var;
        String str2;
        g89 g89Var2;
        e eVar;
        vx2 vx2Var = this.l;
        if (vx2Var != null) {
            TLRPC.TL_messageMediaPoll d = vx2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters E1 = s67.E1(d, g.option);
                if (E1 != null && E1.voters > 0 && s67.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!s67.V4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && s67.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    g89 g89Var3 = new g89(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    bw5 bw5Var = new bw5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = bw5Var.B;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = brb.E8;
                    bw5Var.U(brb.p1(0.06f, brb.v0(i3, this.c0)));
                    om0 k = swd.k(this.c0);
                    if (view != null) {
                        g89Var = g89Var3;
                        str2 = null;
                        jm0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        g89Var = g89Var3;
                        str2 = null;
                    }
                    bw5Var.b(2131231244, nd6.M0(2131753717, str2), new lx2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    bw5Var.j();
                    s67 y = this.l.y();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && y != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            scc a = g89Var.a(eVar, s67.B0(y.k), y.e1(), g.option, E1.voters, new ox1(this, eVar, (byte) 12));
                            g89Var2 = g89Var;
                            bw5Var.p(a);
                            g89Var2.setText(nd6.G(E1.voters, "PollVotesCount", new Object[0]));
                            g89Var2.a.d(E1.recent_voters, false);
                            g89Var2.setLayoutParams(dve.o(-1, 48));
                            int i4 = brb.I5;
                            hg0 Y = brb.Y(brb.v0(i4, this.c0), 12, 0);
                            wrb M = asb.M(i4);
                            wqb wqbVar = this.c0;
                            g89Var2.setBackground(Y);
                            asb.j(g89Var2, Y, null, M, wqbVar);
                            g89Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(g89Var2);
                            View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            j8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            asb.i(j8Var, asb.K(0.06f, i3), this.c0);
                            i = -1;
                            j8Var.setLayoutParams(dve.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                        }
                    }
                    g89Var2 = g89Var;
                    g89Var2.setText(nd6.G(E1.voters, "PollVotesCount", new Object[0]));
                    g89Var2.a.d(E1.recent_voters, false);
                    g89Var2.setLayoutParams(dve.o(-1, 48));
                    int i42 = brb.I5;
                    hg0 Y2 = brb.Y(brb.v0(i42, this.c0), 12, 0);
                    wrb M2 = asb.M(i42);
                    wqb wqbVar2 = this.c0;
                    g89Var2.setBackground(Y2);
                    asb.j(g89Var2, Y2, null, M2, wqbVar2);
                    g89Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(g89Var2);
                    View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    asb.i(j8Var2, asb.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var2.setLayoutParams(dve.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232363, nd6.M0(2131746851, null), false, this.c0).setOnClickListener(new kx2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232420, nd6.M0(2131743447, str), false, this.c0).setOnClickListener(new kx2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    j8Var3.setTag(2131296439, 1);
                    asb.i(j8Var3, asb.K(f2, brb.E8), this.c0);
                    j8Var3.setLayoutParams(dve.o(i2, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(j8Var3);
                }
                if (z || z2 || z3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void b() {
        if (this.w != null && !this.K) {
            hm.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            hm.d3(new ix2(this, (byte) 0), 200L);
            zm8 zm8Var = this.O;
            if (zm8Var != null) {
                zm8Var.animate().alpha(0.0f).translationY(hm.L(56.0f)).setDuration(150L).setInterpolator(r53.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(r53.f).start();
            }
            op7.e().k(op7.k1, 8);
        }
    }

    public final void c() {
        l63 reactionsWindow;
        d31 d31Var = this.P;
        if (d31Var != null && (reactionsWindow = d31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
            reactionsWindow.d();
            return;
        }
        this.K = false;
        d();
        b();
    }

    public final void d() {
        m8 m8Var = this.k;
        if (m8Var != null) {
            m8Var.dismiss();
            this.k = null;
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.L;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            um8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(hm.L(-12.0f)), r53.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.v0(true, false);
        this.v = bitmap;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(15.0f, 15.0f);
        bitmapShader.setLocalMatrix(matrix);
        if (Build.VERSION.SDK_INT >= 33) {
            bitmapShader.setFilterMode(2);
        }
        Paint paint = this.N;
        paint.setFilterBitmap(true);
        paint.setShader(bitmapShader);
        g15 g15Var = this.s;
        g15Var.a(bitmap2);
        ul0.c(g15Var, this.y);
        this.t.d();
        this.e0 = false;
        su suVar = this.z;
        if (suVar != null) {
            suVar.invalidate();
        }
    }

    public final void g(Canvas canvas) {
        float min;
        int i;
        int i2;
        StaticLayout staticLayout;
        Drawable drawable;
        if (this.z != null) {
            boolean z = this.K;
            ImageReceiver imageReceiver = this.A;
            if (z && this.v == null && this.w != null && !this.e0) {
                this.e0 = true;
                imageReceiver.v0(false, false);
                ex9.d(new q92(this, (byte) 11));
            }
            if (this.v != null) {
                boolean z2 = this.K;
                float f = this.M;
                if (z2) {
                    if (f != 1.0f) {
                        float f2 = f + 0.13333334f;
                        this.M = f2;
                        if (f2 > 1.0f) {
                            this.M = 1.0f;
                        }
                        this.z.invalidate();
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.13333334f;
                    this.M = f3;
                    if (f3 < 0.0f) {
                        this.M = 0.0f;
                    }
                    this.z.invalidate();
                }
                float f4 = this.M;
                if (f4 != 0.0f && this.v != null) {
                    Paint paint = this.N;
                    paint.setAlpha((int) (f4 * 255.0f));
                    if (paint.getAlpha() != 255) {
                        canvas.drawColor(brb.p1(this.M, brb.v0(brb.a7, this.c0)));
                    }
                    canvas.drawPaint(paint);
                }
            }
            int i3 = (int) (this.F * 180.0f);
            ColorDrawable colorDrawable = this.u;
            colorDrawable.setAlpha(i3);
            colorDrawable.setBounds(0, 0, this.z.getWidth(), this.z.getHeight());
            colorDrawable.draw(canvas);
            canvas.save();
            gs5 gs5Var = this.q;
            int i4 = gs5Var.d;
            int i5 = gs5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - hm.L(40.0f);
            } else {
                boolean z3 = this.S;
                su suVar = this.z;
                if (z3) {
                    min = Math.min(suVar.getWidth(), this.z.getHeight() - i6) - hm.N(40.0f);
                } else {
                    min = Math.min(suVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = hm.L(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += hm.L(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, hm.L(70.0f));
            }
            boolean z4 = this.S;
            float f5 = this.F;
            ImageReceiver imageReceiver2 = this.B;
            if (z4) {
                float f6 = i8;
                float f7 = 0.6669f * f6;
                imageReceiver.setAlpha(f5);
                float f8 = f6 - f7;
                float f9 = f6 / 2.0f;
                imageReceiver.i0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.h(canvas, null);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i8) / 2.0f;
                imageReceiver2.i0(f10, f10, f6, f6);
                imageReceiver2.h(canvas, null);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i8) / 2.0f;
                float f12 = i8;
                imageReceiver.i0(f11, f11, f12, f12);
                imageReceiver.h(canvas, null);
            }
            if (this.C != null) {
                canvas.save();
                float f13 = (-i8) / 2.0f;
                canvas.translate(f13, f13);
                float f14 = i8;
                canvas.scale(f14 / this.C.getWidth(), f14 / this.C.getHeight());
                this.C.setAlpha(this.F);
                Path path = this.D;
                if (path == null) {
                    path = new Path();
                    this.D = path;
                }
                path.rewind();
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, this.C.getWidth(), this.C.getHeight());
                float f15 = f14 / 8.0f;
                this.D.addRoundRect(rectF, f15, f15, Path.Direction.CW);
                canvas.clipPath(this.D);
                this.C.draw(canvas);
                canvas.restore();
            }
            if (this.V == 1 && !this.m && (drawable = this.J) != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.J.getIntrinsicHeight();
                int L = (int) (imageReceiver.Q0.top - hm.L(((this.d / hm.L(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + L, intrinsicWidth / 2, L);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - hm.L(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - hm.L(30.0f));
                }
                f0.setAlpha((int) (this.F * 255.0f));
                this.G.draw(canvas);
            }
            canvas.restore();
            boolean z5 = this.E;
            float f16 = this.F;
            if (z5) {
                if (f16 != 1.0f) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - this.H;
                    this.H = currentTimeMillis;
                    this.F = (((float) j) / 120.0f) + this.F;
                    this.z.invalidate();
                    if (this.F > 1.0f) {
                        this.F = 1.0f;
                    }
                }
            } else if (f16 != 0.0f) {
                long currentTimeMillis2 = System.currentTimeMillis();
                long j2 = currentTimeMillis2 - this.H;
                this.H = currentTimeMillis2;
                this.F -= ((float) j2) / 120.0f;
                this.z.invalidate();
                float f17 = this.F;
                if (f17 < 0.0f) {
                    this.F = 0.0f;
                    f17 = 0.0f;
                }
                if (f17 == 0.0f) {
                    imageReceiver.g0(null);
                    hm.K3(this.w);
                    hm.c3(new ix2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    hm.T3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, u99 u99Var, vx2 vx2Var, wqb wqbVar) {
        int i;
        this.l = vx2Var;
        if (vx2Var != null) {
            this.m = vx2Var.i();
            this.n = this.l.o();
        }
        vx2 vx2Var2 = this.l;
        if ((vx2Var2 == null || vx2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = u99Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = u99Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof t5b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((t5b) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof q5b) {
                            if (((q5b) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof by2) {
                                by2 by2Var = (by2) childAt;
                                if (by2Var.a.n() != null) {
                                    byte b = by2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && by2Var.w) {
                                        imageReceiver.q0(hm.L(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof jz3) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof c34) && ((c34) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof zhb) && (((zhb) childAt).b instanceof wm)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            er6 er6Var = new er6(this, u99Var, i, wqbVar, (byte) 18);
                            this.j = er6Var;
                            hm.d3(er6Var, 200L);
                            return true;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    break;
                }
            }
        }
        return false;
    }

    public final boolean i(android.view.MotionEvent r17, defpackage.u99 r18, java.lang.Object r19, defpackage.vx2 r20, defpackage.wqb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx2.i(android.view.MotionEvent, u99, java.lang.Object, vx2, wqb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.caa r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.wqb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx2.j(org.telegram.tgnet.TLRPC$Document, caa, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, wqb, int):void");
    }

    public final void k() {
        er6 er6Var = this.j;
        if (er6Var != null) {
            hm.r(er6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof t5b) {
                ((t5b) view).setScaled(false);
            } else if (view instanceof q5b) {
                ((q5b) view).setScaled(false);
            } else if (view instanceof by2) {
                ((by2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(vx2 vx2Var) {
        this.l = vx2Var;
        if (vx2Var != null) {
            this.m = vx2Var.i();
            this.n = this.l.o();
        }
    }

    public final void m(Activity activity) {
        int i = aec.t0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.m0(Integer.MAX_VALUE);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.m0(Integer.MAX_VALUE);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(2131232591);
        this.y = new zd((byte) 16, activity, this);
        amc amcVar = new amc(this.y);
        zd zdVar = this.y;
        lm0 lm0Var = this.t;
        lm0Var.h = amcVar;
        lm0Var.i = zdVar;
        lm0Var.g = new jb9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        zd zdVar2 = this.y;
        jx2 jx2Var = new jx2(this);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(zdVar2, jx2Var);
        su suVar = new su(this, activity);
        this.z = suVar;
        suVar.setFocusable(false);
        this.y.addView(this.z, dve.e(-1, -1, 51));
        this.z.setOnTouchListener(new a7(this, (byte) 3));
        ye7.t1(this.r);
        this.I = ye7.e1().getInt("kbd_height", hm.L(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        hm.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof t5b)) {
            return false;
        }
        Activity W = hm.W(view.getContext());
        if (W == null) {
            return true;
        }
        m(W);
        t5b t5bVar = (t5b) view;
        View view2 = this.h;
        if (view2 instanceof t5b) {
            ((t5b) view2).setScaled(false);
        } else if (view2 instanceof q5b) {
            ((q5b) view2).setScaled(false);
        } else if (view2 instanceof by2) {
            ((by2) view2).setScaled(false);
        }
        this.h = t5bVar;
        TLRPC.Document sticker = t5bVar.getSticker();
        caa stickerPath = t5bVar.getStickerPath();
        String str = null;
        String V = s67.V(t5bVar.getSticker(), null, Integer.valueOf(this.r));
        vx2 vx2Var = this.l;
        if (vx2Var != null) {
            str = vx2Var.F(false);
        }
        j(sticker, stickerPath, V, str, null, 0, t5bVar.E, t5bVar.getParentObject(), this.c0, 0);
        tx2 tx2Var = this.U;
        hm.r(tx2Var);
        hm.d3(tx2Var, 16L);
        t5bVar.setScaled(true);
        return true;
    }
}
