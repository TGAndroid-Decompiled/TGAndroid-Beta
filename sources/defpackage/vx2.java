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
public final class vx2 {
    public static TextPaint f0;
    public static volatile vx2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public y18 C;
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
    public dp8 O;
    public p21 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final rx2 U;
    public int V;
    public TLRPC.Document W;
    public gca X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public ysb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public ls6 j;
    public m8 k;
    public tx2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final d25 s;
    public final wl0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public yc y;
    public rt z;
    public float e = 0.0f;
    public lt5 q = lt5.e;

    public vx2() {
        d25 d25Var = new d25();
        this.s = d25Var;
        this.t = new wl0(d25Var, d25Var, d25Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = gl.M(200.0f);
        this.N = new Paint(1);
        this.U = new rx2(this);
    }

    public static vx2 e() {
        vx2 vx2Var;
        vx2 vx2Var2 = g0;
        if (vx2Var2 == null) {
            synchronized (PhotoViewer.class) {
                vx2Var = g0;
                if (vx2Var == null) {
                    vx2Var = new vx2();
                    g0 = vx2Var;
                }
            }
            return vx2Var;
        }
        return vx2Var2;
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
        ia9 ia9Var;
        String str2;
        ia9 ia9Var2;
        e eVar;
        tx2 tx2Var = this.l;
        if (tx2Var != null) {
            TLRPC.TL_messageMediaPoll d = tx2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters E1 = a87.E1(d, g.option);
                if (E1 != null && E1.voters > 0 && a87.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!a87.V4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && a87.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    ia9 ia9Var3 = new ia9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    ix5 ix5Var = new ix5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = ix5Var.G;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = ctb.E8;
                    ix5Var.W(ctb.p1(0.06f, ctb.v0(i3, this.c0)));
                    zl0 k = hzd.k(this.c0);
                    if (view != null) {
                        ia9Var = ia9Var3;
                        str2 = null;
                        ul0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        ia9Var = ia9Var3;
                        str2 = null;
                    }
                    ix5Var.b(2131231246, ve6.M0(2131753741, str2), new jx2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    ix5Var.k();
                    a87 x = this.l.x();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && x != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            tec a = ia9Var.a(eVar, a87.B0(x.k), x.e1(), g.option, E1.voters, new gy1(this, eVar, (byte) 11));
                            ia9Var2 = ia9Var;
                            ix5Var.q(a);
                            ia9Var2.setText(ve6.G(E1.voters, "PollVotesCount", new Object[0]));
                            ia9Var2.a.d(E1.recent_voters, false);
                            ia9Var2.setLayoutParams(uxe.o(-1, 48));
                            int i4 = ctb.I5;
                            rf0 Y = ctb.Y(ctb.v0(i4, this.c0), 12, 0);
                            wtb M = aub.M(i4);
                            ysb ysbVar = this.c0;
                            ia9Var2.setBackground(Y);
                            aub.j(ia9Var2, Y, null, M, ysbVar);
                            ia9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ia9Var2);
                            View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            j8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            aub.i(j8Var, aub.K(0.06f, i3), this.c0);
                            i = -1;
                            j8Var.setLayoutParams(uxe.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                        }
                    }
                    ia9Var2 = ia9Var;
                    ia9Var2.setText(ve6.G(E1.voters, "PollVotesCount", new Object[0]));
                    ia9Var2.a.d(E1.recent_voters, false);
                    ia9Var2.setLayoutParams(uxe.o(-1, 48));
                    int i42 = ctb.I5;
                    rf0 Y2 = ctb.Y(ctb.v0(i42, this.c0), 12, 0);
                    wtb M2 = aub.M(i42);
                    ysb ysbVar2 = this.c0;
                    ia9Var2.setBackground(Y2);
                    aub.j(ia9Var2, Y2, null, M2, ysbVar2);
                    ia9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ia9Var2);
                    View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    aub.i(j8Var2, aub.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var2.setLayoutParams(uxe.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, ve6.M0(2131746875, null), false, this.c0).setOnClickListener(new ix2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232422, ve6.M0(2131743471, str), false, this.c0).setOnClickListener(new ix2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    j8Var3.setTag(2131296439, 1);
                    aub.i(j8Var3, aub.K(f2, ctb.E8), this.c0);
                    j8Var3.setLayoutParams(uxe.o(i2, 8));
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
            gl.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            gl.e3(new gx2(this, (byte) 0), 200L);
            dp8 dp8Var = this.O;
            if (dp8Var != null) {
                dp8Var.animate().alpha(0.0f).translationY(gl.M(56.0f)).setDuration(150L).setInterpolator(q53.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(q53.f).start();
            }
            nr7.e().k(nr7.k1, 8);
        }
    }

    public final void c() {
        k63 reactionsWindow;
        p21 p21Var = this.P;
        if (p21Var != null && (reactionsWindow = p21Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            yo8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(gl.M(-12.0f)), q53.h, 320L);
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
        d25 d25Var = this.s;
        d25Var.a(bitmap2);
        fl0.d(d25Var, this.y);
        this.t.d();
        this.e0 = false;
        rt rtVar = this.z;
        if (rtVar != null) {
            rtVar.invalidate();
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
                fz9.d(new o92(this, (byte) 11));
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
                        canvas.drawColor(ctb.p1(this.M, ctb.v0(ctb.a7, this.c0)));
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
            lt5 lt5Var = this.q;
            int i4 = lt5Var.d;
            int i5 = lt5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - gl.M(40.0f);
            } else {
                boolean z3 = this.S;
                rt rtVar = this.z;
                if (z3) {
                    min = Math.min(rtVar.getWidth(), this.z.getHeight() - i6) - gl.O(40.0f);
                } else {
                    min = Math.min(rtVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = gl.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += gl.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, gl.M(70.0f));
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
                RectF rectF = gl.P;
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
                int M = (int) (imageReceiver.Q0.top - gl.M(((this.d / gl.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - gl.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - gl.M(30.0f));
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
                    gl.L3(this.w);
                    gl.d3(new gx2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    gl.U3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, tb9 tb9Var, tx2 tx2Var, ysb ysbVar) {
        int i;
        this.l = tx2Var;
        if (tx2Var != null) {
            this.m = tx2Var.i();
            this.n = this.l.n();
        }
        tx2 tx2Var2 = this.l;
        if ((tx2Var2 == null || tx2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = tb9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = tb9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof x7b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((x7b) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof u7b) {
                            if (((u7b) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof zx2) {
                                zx2 zx2Var = (zx2) childAt;
                                if (zx2Var.a.n() != null) {
                                    byte b = zx2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && zx2Var.w) {
                                        imageReceiver.q0(gl.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof nz3) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof g34) && ((g34) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof bkb) && (((bkb) childAt).b instanceof vl)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            ls6 ls6Var = new ls6(this, tb9Var, i, ysbVar, (byte) 18);
                            this.j = ls6Var;
                            gl.e3(ls6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.tb9 r18, java.lang.Object r19, defpackage.tx2 r20, defpackage.ysb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx2.i(android.view.MotionEvent, tb9, java.lang.Object, tx2, ysb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.gca r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.ysb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx2.j(org.telegram.tgnet.TLRPC$Document, gca, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, ysb, int):void");
    }

    public final void k() {
        ls6 ls6Var = this.j;
        if (ls6Var != null) {
            gl.r(ls6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof x7b) {
                ((x7b) view).setScaled(false);
            } else if (view instanceof u7b) {
                ((u7b) view).setScaled(false);
            } else if (view instanceof zx2) {
                ((zx2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(tx2 tx2Var) {
        this.l = tx2Var;
        if (tx2Var != null) {
            this.m = tx2Var.i();
            this.n = this.l.n();
        }
    }

    public final void m(Activity activity) {
        int i = bgc.t0;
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
        this.J = activity.getResources().getDrawable(2131232593);
        this.y = new yc((byte) 16, activity, this);
        aoc aocVar = new aoc(this.y);
        yc ycVar = this.y;
        wl0 wl0Var = this.t;
        wl0Var.h = aocVar;
        wl0Var.i = ycVar;
        wl0Var.g = new kd9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        yc ycVar2 = this.y;
        hx2 hx2Var = new hx2(this);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(ycVar2, hx2Var);
        rt rtVar = new rt(this, activity);
        this.z = rtVar;
        rtVar.setFocusable(false);
        this.y.addView(this.z, uxe.e(-1, -1, 51));
        this.z.setOnTouchListener(new a7(this, (byte) 3));
        fg7.s1(this.r);
        this.I = fg7.d1().getInt("kbd_height", gl.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        gl.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof x7b)) {
            return false;
        }
        Activity X = gl.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        x7b x7bVar = (x7b) view;
        View view2 = this.h;
        if (view2 instanceof x7b) {
            ((x7b) view2).setScaled(false);
        } else if (view2 instanceof u7b) {
            ((u7b) view2).setScaled(false);
        } else if (view2 instanceof zx2) {
            ((zx2) view2).setScaled(false);
        }
        this.h = x7bVar;
        TLRPC.Document sticker = x7bVar.getSticker();
        gca stickerPath = x7bVar.getStickerPath();
        String str = null;
        String V = a87.V(x7bVar.getSticker(), null, Integer.valueOf(this.r));
        tx2 tx2Var = this.l;
        if (tx2Var != null) {
            str = tx2Var.D(false);
        }
        j(sticker, stickerPath, V, str, null, 0, x7bVar.E, x7bVar.getParentObject(), this.c0, 0);
        rx2 rx2Var = this.U;
        gl.r(rx2Var);
        gl.e3(rx2Var, 16L);
        x7bVar.setScaled(true);
        return true;
    }
}
