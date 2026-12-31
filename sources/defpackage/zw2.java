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
public final class zw2 {
    public static TextPaint f0;
    public static volatile zw2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public t38 C;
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
    public wp8 O;
    public k31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public dpd T;
    public final ww2 U;
    public int V;
    public TLRPC.Document W;
    public bba X;
    public String Y;
    public pmb Z;
    public int a;
    public q6c a0;
    public int b;
    public Object b0;
    public float c;
    public wue c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public jt6 j;
    public o8 k;
    public xw2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final f45 s;
    public final en0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public ke y;
    public o2a z;
    public float e = 0.0f;
    public ut5 q = ut5.e;

    public zw2() {
        f45 f45Var = new f45();
        this.s = f45Var;
        this.t = new en0(f45Var, f45Var, f45Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = pm.M(200.0f);
        this.N = new Paint(1);
        this.U = new ww2(this);
    }

    public static zw2 e() {
        zw2 zw2Var;
        zw2 zw2Var2 = g0;
        if (zw2Var2 == null) {
            synchronized (PhotoViewer.class) {
                zw2Var = g0;
                if (zw2Var == null) {
                    zw2Var = new zw2();
                    g0 = zw2Var;
                }
            }
            return zw2Var;
        }
        return zw2Var2;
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
        ha9 ha9Var;
        String str2;
        ha9 ha9Var2;
        e eVar;
        xw2 xw2Var = this.l;
        if (xw2Var != null) {
            hgc f3 = xw2Var.f();
            toc n = this.l.n();
            if (f3 != null && f3.poll != null && n != null) {
                uoc J1 = z77.J1(f3, n.option);
                if (J1 != null && J1.voters > 0 && z77.A(f3)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z77.k5(f3) && !f3.poll.closed && !this.l.e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && z77.E(f3)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    ha9 ha9Var3 = new ha9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    wx5 wx5Var = new wx5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = wx5Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = ave.y8;
                    wx5Var.W(ave.q1(0.06f, ave.u0(i3, this.c0)));
                    hn0 k = u3h.k(this.c0);
                    if (view != null) {
                        ha9Var = ha9Var3;
                        str2 = null;
                        cn0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        ha9Var = ha9Var3;
                        str2 = null;
                    }
                    wx5Var.b(2131231249, rf6.M0(2131753710, str2), new ow2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    wx5Var.k();
                    z77 y0 = this.l.y0();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && y0 != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                            eVar = launchActivity.O().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            pgf a = ha9Var.a(eVar, z77.E0(y0.k), y0.j1(), n.option, J1.voters, new mw1(this, eVar, (byte) 12));
                            ha9Var2 = ha9Var;
                            wx5Var.q(a);
                            ha9Var2.setText(rf6.G(J1.voters, "PollVotesCount", new Object[0]));
                            ha9Var2.a.d(J1.recent_voters, false);
                            ha9Var2.setLayoutParams(g2i.o(-1, 48));
                            int i4 = ave.C5;
                            rq9 W = ave.W(ave.u0(i4, this.c0), 12, 0);
                            xve M = bwe.M(i4);
                            wue wueVar = this.c0;
                            ha9Var2.setBackground(W);
                            bwe.j(ha9Var2, W, null, M, wueVar);
                            ha9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ha9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            bwe.i(l8Var, bwe.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(g2i.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    ha9Var2 = ha9Var;
                    ha9Var2.setText(rf6.G(J1.voters, "PollVotesCount", new Object[0]));
                    ha9Var2.a.d(J1.recent_voters, false);
                    ha9Var2.setLayoutParams(g2i.o(-1, 48));
                    int i42 = ave.C5;
                    rq9 W2 = ave.W(ave.u0(i42, this.c0), 12, 0);
                    xve M2 = bwe.M(i42);
                    wue wueVar2 = this.c0;
                    ha9Var2.setBackground(W2);
                    bwe.j(ha9Var2, W2, null, M2, wueVar2);
                    ha9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ha9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    bwe.i(l8Var2, bwe.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(g2i.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232372, rf6.M0(2131746687, null), false, this.c0).setOnClickListener(new nw2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232429, rf6.M0(2131743237, str), false, this.c0).setOnClickListener(new nw2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    bwe.i(l8Var3, bwe.K(f2, ave.y8), this.c0);
                    l8Var3.setLayoutParams(g2i.o(i2, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(l8Var3);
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
            pm.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            pm.i3(new lw2(this, (byte) 0), 200L);
            wp8 wp8Var = this.O;
            if (wp8Var != null) {
                wp8Var.animate().alpha(0.0f).translationY(pm.M(56.0f)).setDuration(150L).setInterpolator(t43.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(t43.f).start();
            }
            ws7.e().k(ws7.m1, 8);
        }
    }

    public final void c() {
        n53 reactionsWindow;
        k31 k31Var = this.P;
        if (k31Var != null && (reactionsWindow = k31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
            reactionsWindow.d();
            return;
        }
        this.K = false;
        d();
        b();
    }

    public final void d() {
        o8 o8Var = this.k;
        if (o8Var != null) {
            o8Var.dismiss();
            this.k = null;
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.L;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            qp8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(pm.M(-12.0f)), t43.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.t0(true, false);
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
        f45 f45Var = this.s;
        f45Var.b(bitmap2);
        pm0.d(f45Var, this.y);
        this.t.d();
        this.e0 = false;
        o2a o2aVar = this.z;
        if (o2aVar != null) {
            o2aVar.invalidate();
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
                imageReceiver.t0(false, false);
                ny9.d(new z82(this, (byte) 11));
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
                        canvas.drawColor(ave.q1(this.M, ave.u0(ave.U6, this.c0)));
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
            ut5 ut5Var = this.q;
            int i4 = ut5Var.d;
            int i5 = ut5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - pm.M(40.0f);
            } else {
                boolean z3 = this.S;
                o2a o2aVar = this.z;
                if (z3) {
                    min = Math.min(o2aVar.getWidth(), this.z.getHeight() - i6) - pm.O(40.0f);
                } else {
                    min = Math.min(o2aVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = pm.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += pm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, pm.M(70.0f));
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
                imageReceiver.g0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.g(canvas);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i8) / 2.0f;
                imageReceiver2.g0(f10, f10, f6, f6);
                imageReceiver2.g(canvas);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i8) / 2.0f;
                float f12 = i8;
                imageReceiver.g0(f11, f11, f12, f12);
                imageReceiver.g(canvas);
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
                RectF rectF = pm.P;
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
                int M = (int) (imageReceiver.T0.top - pm.M(((this.d / pm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - pm.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - pm.M(30.0f));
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
                    imageReceiver.e0(null);
                    pm.P3(this.w);
                    pm.h3(new lw2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    pm.Y3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, rb9 rb9Var, xw2 xw2Var, wue wueVar) {
        int i;
        this.l = xw2Var;
        if (xw2Var != null) {
            this.m = xw2Var.r();
            this.n = this.l.I();
        }
        xw2 xw2Var2 = this.l;
        if ((xw2Var2 == null || xw2Var2.p()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = rb9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = rb9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof p5b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((p5b) childAt).a.D()) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof m5b) {
                            if (((m5b) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof dx2) {
                                dx2 dx2Var = (dx2) childAt;
                                if (dx2Var.a.m() != null) {
                                    byte b = dx2Var.T;
                                    if (b == 6) {
                                        imageReceiver.o0(0);
                                        i = 0;
                                    } else if (b == 2 && dx2Var.w) {
                                        imageReceiver.o0(pm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof f04) {
                                imageReceiver.o0(0);
                            } else if ((childAt instanceof h34) && ((h34) childAt).getSpan() != null) {
                                imageReceiver.o0(0);
                            } else {
                                if ((childAt instanceof aib) && (((aib) childAt).b instanceof en)) {
                                    imageReceiver.o0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            jt6 jt6Var = new jt6(this, rb9Var, i, wueVar, (byte) 18);
                            this.j = jt6Var;
                            pm.i3(jt6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.rb9 r18, java.lang.Object r19, defpackage.xw2 r20, defpackage.wue r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw2.i(android.view.MotionEvent, rb9, java.lang.Object, xw2, wue):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.bba r39, java.lang.String r40, java.lang.String r41, defpackage.pmb r42, int r43, boolean r44, java.lang.Object r45, defpackage.wue r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw2.j(org.telegram.tgnet.TLRPC$Document, bba, java.lang.String, java.lang.String, pmb, int, boolean, java.lang.Object, wue, int):void");
    }

    public final void k() {
        jt6 jt6Var = this.j;
        if (jt6Var != null) {
            pm.r(jt6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof p5b) {
                ((p5b) view).setScaled(false);
            } else if (view instanceof m5b) {
                ((m5b) view).setScaled(false);
            } else if (view instanceof dx2) {
                ((dx2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(xw2 xw2Var) {
        this.l = xw2Var;
        if (xw2Var != null) {
            this.m = xw2Var.r();
            this.n = this.l.I();
        }
    }

    public final void m(Activity activity) {
        int i = zhf.w0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.k0(Integer.MAX_VALUE);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.k0(Integer.MAX_VALUE);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(2131232605);
        this.y = new ke((byte) 17, activity, this);
        xrf xrfVar = new xrf(this.y);
        ke keVar = this.y;
        en0 en0Var = this.t;
        en0Var.h = xrfVar;
        en0Var.i = keVar;
        en0Var.g = new ed9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        ke keVar2 = this.y;
        mw2 mw2Var = new mw2(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(keVar2, mw2Var);
        o2a o2aVar = new o2a(this, activity);
        this.z = o2aVar;
        o2aVar.setFocusable(false);
        this.y.addView(this.z, g2i.e(-1, -1, 51));
        this.z.setOnTouchListener(new d7(this, (byte) 3));
        gg7.w1(this.r);
        this.I = gg7.f1().getInt("kbd_height", pm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        pm.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.n0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.n0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof p5b)) {
            return false;
        }
        Activity X = pm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        p5b p5bVar = (p5b) view;
        View view2 = this.h;
        if (view2 instanceof p5b) {
            ((p5b) view2).setScaled(false);
        } else if (view2 instanceof m5b) {
            ((m5b) view2).setScaled(false);
        } else if (view2 instanceof dx2) {
            ((dx2) view2).setScaled(false);
        }
        this.h = p5bVar;
        TLRPC.Document sticker = p5bVar.getSticker();
        bba stickerPath = p5bVar.getStickerPath();
        String str = null;
        String W = z77.W(p5bVar.getSticker(), null, Integer.valueOf(this.r));
        xw2 xw2Var = this.l;
        if (xw2Var != null) {
            str = xw2Var.V0(false);
        }
        j(sticker, stickerPath, W, str, null, 0, p5bVar.H, p5bVar.getParentObject(), this.c0, 0);
        ww2 ww2Var = this.U;
        pm.r(ww2Var);
        pm.i3(ww2Var, 16L);
        p5bVar.setScaled(true);
        return true;
    }
}
