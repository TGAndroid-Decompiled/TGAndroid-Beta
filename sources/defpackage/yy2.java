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
public final class yy2 {
    public static TextPaint f0;
    public static volatile yy2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public l58 C;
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
    public os8 O;
    public m31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final uy2 U;
    public int V;
    public TLRPC.Document W;
    public jfa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public iwb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public av6 j;
    public o8 k;
    public wy2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final r45 s;
    public final sm0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public kd y;
    public pu z;
    public float e = 0.0f;
    public yv5 q = yv5.e;

    public yy2() {
        r45 r45Var = new r45();
        this.s = r45Var;
        this.t = new sm0(r45Var, r45Var, r45Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = bm.M(200.0f);
        this.N = new Paint(1);
        this.U = new uy2(this);
    }

    public static yy2 e() {
        yy2 yy2Var;
        yy2 yy2Var2 = g0;
        if (yy2Var2 == null) {
            synchronized (PhotoViewer.class) {
                yy2Var = g0;
                if (yy2Var == null) {
                    yy2Var = new yy2();
                    g0 = yy2Var;
                }
            }
            return yy2Var;
        }
        return yy2Var2;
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
        wd9 wd9Var;
        String str2;
        wd9 wd9Var2;
        e eVar;
        wy2 wy2Var = this.l;
        if (wy2Var != null) {
            TLRPC.TL_messageMediaPoll d = wy2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters F1 = pa7.F1(d, g.option);
                if (F1 != null && F1.voters > 0 && pa7.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!pa7.W4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && pa7.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    wd9 wd9Var3 = new wd9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    wz5 wz5Var = new wz5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = wz5Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = nwb.E8;
                    wz5Var.W(nwb.r1(0.06f, nwb.w0(i3, this.c0)));
                    wm0 k = v2e.k(this.c0);
                    if (view != null) {
                        wd9Var = wd9Var3;
                        str2 = null;
                        qm0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        wd9Var = wd9Var3;
                        str2 = null;
                    }
                    wz5Var.b(2131231246, kh6.M0(2131753741, str2), new my2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    wz5Var.k();
                    pa7 x = this.l.x();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && x != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            gic a = wd9Var.a(eVar, pa7.B0(x.k), x.f1(), g.option, F1.voters, new xx1(this, eVar, (byte) 12));
                            wd9Var2 = wd9Var;
                            wz5Var.q(a);
                            wd9Var2.setText(kh6.G(F1.voters, "PollVotesCount", new Object[0]));
                            wd9Var2.a.d(F1.recent_voters, false);
                            wd9Var2.setLayoutParams(k1f.o(-1, 48));
                            int i4 = nwb.I5;
                            pg0 Y = nwb.Y(nwb.w0(i4, this.c0), 12, 0);
                            hxb M = lxb.M(i4);
                            iwb iwbVar = this.c0;
                            wd9Var2.setBackground(Y);
                            lxb.j(wd9Var2, Y, null, M, iwbVar);
                            wd9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(wd9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            lxb.i(l8Var, lxb.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(k1f.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    wd9Var2 = wd9Var;
                    wd9Var2.setText(kh6.G(F1.voters, "PollVotesCount", new Object[0]));
                    wd9Var2.a.d(F1.recent_voters, false);
                    wd9Var2.setLayoutParams(k1f.o(-1, 48));
                    int i42 = nwb.I5;
                    pg0 Y2 = nwb.Y(nwb.w0(i42, this.c0), 12, 0);
                    hxb M2 = lxb.M(i42);
                    iwb iwbVar2 = this.c0;
                    wd9Var2.setBackground(Y2);
                    lxb.j(wd9Var2, Y2, null, M2, iwbVar2);
                    wd9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(wd9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    lxb.i(l8Var2, lxb.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(k1f.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232367, kh6.M0(2131746822, null), false, this.c0).setOnClickListener(new ly2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232424, kh6.M0(2131743412, str), false, this.c0).setOnClickListener(new ly2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    lxb.i(l8Var3, lxb.K(f2, nwb.E8), this.c0);
                    l8Var3.setLayoutParams(k1f.o(i2, 8));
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
            bm.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            bm.g3(new jy2(this, (byte) 0), 200L);
            os8 os8Var = this.O;
            if (os8Var != null) {
                os8Var.animate().alpha(0.0f).translationY(bm.M(56.0f)).setDuration(150L).setInterpolator(t63.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(t63.f).start();
            }
            dv7.e().k(dv7.m1, 8);
        }
    }

    public final void c() {
        n73 reactionsWindow;
        m31 m31Var = this.P;
        if (m31Var != null && (reactionsWindow = m31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            js8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(bm.M(-12.0f)), t63.h, 320L);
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
        r45 r45Var = this.s;
        r45Var.b(bitmap2);
        dm0.d(r45Var, this.y);
        this.t.d();
        this.e0 = false;
        pu puVar = this.z;
        if (puVar != null) {
            puVar.invalidate();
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
                j2a.d(new ka2(this, (byte) 11));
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
                        canvas.drawColor(nwb.r1(this.M, nwb.w0(nwb.a7, this.c0)));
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
            yv5 yv5Var = this.q;
            int i4 = yv5Var.d;
            int i5 = yv5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - bm.M(40.0f);
            } else {
                boolean z3 = this.S;
                pu puVar = this.z;
                if (z3) {
                    min = Math.min(puVar.getWidth(), this.z.getHeight() - i6) - bm.O(40.0f);
                } else {
                    min = Math.min(puVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = bm.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += bm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, bm.M(70.0f));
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
                RectF rectF = bm.P;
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
                int M = (int) (imageReceiver.Q0.top - bm.M(((this.d / bm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - bm.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - bm.M(30.0f));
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
                    bm.N3(this.w);
                    bm.f3(new jy2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    bm.W3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, hf9 hf9Var, wy2 wy2Var, iwb iwbVar) {
        int i;
        this.l = wy2Var;
        if (wy2Var != null) {
            this.m = wy2Var.i();
            this.n = this.l.n();
        }
        wy2 wy2Var2 = this.l;
        if ((wy2Var2 == null || wy2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = hf9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = hf9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof ibb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((ibb) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof fbb) {
                            if (((fbb) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof cz2) {
                                cz2 cz2Var = (cz2) childAt;
                                if (cz2Var.a.n() != null) {
                                    byte b = cz2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && cz2Var.w) {
                                        imageReceiver.q0(bm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof r04) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof j44) && ((j44) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof mnb) && (((mnb) childAt).b instanceof qm)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            av6 av6Var = new av6(this, hf9Var, i, iwbVar, (byte) 18);
                            this.j = av6Var;
                            bm.g3(av6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.hf9 r18, java.lang.Object r19, defpackage.wy2 r20, defpackage.iwb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy2.i(android.view.MotionEvent, hf9, java.lang.Object, wy2, iwb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.jfa r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.iwb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy2.j(org.telegram.tgnet.TLRPC$Document, jfa, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, iwb, int):void");
    }

    public final void k() {
        av6 av6Var = this.j;
        if (av6Var != null) {
            bm.r(av6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof ibb) {
                ((ibb) view).setScaled(false);
            } else if (view instanceof fbb) {
                ((fbb) view).setScaled(false);
            } else if (view instanceof cz2) {
                ((cz2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(wy2 wy2Var) {
        this.l = wy2Var;
        if (wy2Var != null) {
            this.m = wy2Var.i();
            this.n = this.l.n();
        }
    }

    public final void m(Activity activity) {
        int i = njc.t0;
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
        this.J = activity.getResources().getDrawable(2131232600);
        this.y = new kd((byte) 16, activity, this);
        prc prcVar = new prc(this.y);
        kd kdVar = this.y;
        sm0 sm0Var = this.t;
        sm0Var.h = prcVar;
        sm0Var.i = kdVar;
        sm0Var.g = new ug9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        kd kdVar2 = this.y;
        ky2 ky2Var = new ky2(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(kdVar2, ky2Var);
        pu puVar = new pu(this, activity);
        this.z = puVar;
        puVar.setFocusable(false);
        this.y.addView(this.z, k1f.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        xi7.s1(this.r);
        this.I = xi7.d1().getInt("kbd_height", bm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        bm.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof ibb)) {
            return false;
        }
        Activity X = bm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        ibb ibbVar = (ibb) view;
        View view2 = this.h;
        if (view2 instanceof ibb) {
            ((ibb) view2).setScaled(false);
        } else if (view2 instanceof fbb) {
            ((fbb) view2).setScaled(false);
        } else if (view2 instanceof cz2) {
            ((cz2) view2).setScaled(false);
        }
        this.h = ibbVar;
        TLRPC.Document sticker = ibbVar.getSticker();
        jfa stickerPath = ibbVar.getStickerPath();
        String str = null;
        String V = pa7.V(ibbVar.getSticker(), null, Integer.valueOf(this.r));
        wy2 wy2Var = this.l;
        if (wy2Var != null) {
            str = wy2Var.E(false);
        }
        j(sticker, stickerPath, V, str, null, 0, ibbVar.E, ibbVar.getParentObject(), this.c0, 0);
        uy2 uy2Var = this.U;
        bm.r(uy2Var);
        bm.g3(uy2Var, 16L);
        ibbVar.setScaled(true);
        return true;
    }
}
