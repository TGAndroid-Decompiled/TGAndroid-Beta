package defpackage;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class zl9 extends FrameLayout {
    public int H;
    public boolean I;
    public ojb J;
    public final wl9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final wl9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final bm9 T;
    public final yl9 a;
    public final yl9 b;
    public final yl9 c;
    public final ImageReceiver d;
    public pm9 e;
    public e29 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public zl9(bm9 bm9Var, Context context) {
        super(context);
        this.T = bm9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.K = new wl9(this, (byte) 0);
        this.M = 1.0f;
        this.O = new wl9(this, (byte) 1);
        this.S = true;
        yl9 yl9Var = new yl9(this, context, (byte) 0);
        this.a = yl9Var;
        yl9 yl9Var2 = new yl9(this, context, (byte) 1);
        this.b = yl9Var2;
        yl9Var.getImageReceiver().L(0);
        yl9Var.getImageReceiver().y0 = false;
        yl9 yl9Var3 = new yl9(this, context, (byte) 2);
        this.c = yl9Var3;
        addView(yl9Var, mgf.e(34, 34, 17));
        addView(yl9Var3, mgf.e(34, 34, 17));
        addView(yl9Var2, mgf.e(34, 34, 17));
        if (bm9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        yl9Var.setLayerNum(Integer.MAX_VALUE);
        yl9Var2.setLayerNum(Integer.MAX_VALUE);
        yl9Var2.a.L(0);
        ImageReceiver imageReceiver = yl9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        yl9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        yl9 yl9Var = this.b;
        rn rnVar = yl9Var.e;
        if (rnVar != null) {
            imageReceiver = rnVar.k;
        } else {
            imageReceiver = yl9Var.a;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            bm9 bm9Var = this.T;
            if (bm9Var.B0 == null && !this.R && bm9Var.K0) {
                if (imageReceiver.x().e0 <= 2) {
                    imageReceiver.x().stop();
                    return;
                }
                return;
            }
            imageReceiver.x().start();
        }
    }

    public final void b(int i) {
        float f;
        float f2;
        float f3 = 0.76f;
        if (!this.T.n0) {
            c();
            this.n = true;
            if (!this.r) {
                this.b.setVisibility(0);
                yl9 yl9Var = this.b;
                float f4 = this.M;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                yl9Var.setScaleY(f4 * f2);
                yl9 yl9Var2 = this.b;
                float f5 = this.M;
                if (!this.x) {
                    f3 = 1.0f;
                }
                yl9Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        cn.r(this.K);
        if (this.r) {
            if (this.a.getImageReceiver().x() != null && !this.a.getImageReceiver().x().u() && !this.n) {
                this.n = true;
                if (i == 0) {
                    this.I = false;
                    this.a.getImageReceiver().x().stop();
                    this.a.getImageReceiver().x().J(0, false, false);
                    this.K.run();
                    return;
                }
                this.I = true;
                this.a.getImageReceiver().x().stop();
                this.a.getImageReceiver().x().J(0, false, false);
                cn.h3(this.K, i);
                return;
            }
            if (this.a.getImageReceiver().x() != null && this.n && !this.a.getImageReceiver().x().m0 && !this.a.getImageReceiver().x().u()) {
                this.a.getImageReceiver().x().J(this.a.getImageReceiver().x().e[0] - 1, false, false);
            }
            yl9 yl9Var3 = this.b;
            float f6 = this.M;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            yl9Var3.setScaleY(f6 * f);
            yl9 yl9Var4 = this.b;
            float f7 = this.M;
            if (!this.x) {
                f3 = 1.0f;
            }
            yl9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new f99(this, (byte) 13));
            this.N.setDuration(150L);
            this.N.setInterpolator(m93.h);
            this.N.setStartDelay(i * this.T.c);
            this.N.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        bm9 bm9Var = this.T;
        float f3 = 1.0f;
        yl9 yl9Var = this.b;
        if (z) {
            cn.r(this.K);
            yl9 yl9Var2 = this.a;
            if (yl9Var2.getImageReceiver().x() != null && !yl9Var2.getImageReceiver().x().u()) {
                yl9Var2.getImageReceiver().x().stop();
                if (bm9Var.n0) {
                    yl9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    yl9Var2.getImageReceiver().x().J(yl9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            yl9Var.setVisibility(4);
            yl9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.M;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            yl9Var.setScaleY(f4 * f2);
            float f5 = this.M;
            if (this.x) {
                f3 = 0.76f;
            }
            yl9Var.setScaleX(f5 * f3);
        } else {
            yl9Var.animate().cancel();
            if (bm9Var.R0) {
                float f6 = this.M;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                yl9Var.setScaleY(f6 * f);
                float f7 = this.M;
                if (this.x) {
                    f3 = 0.76f;
                }
                yl9Var.setScaleX(f7 * f3);
            } else {
                yl9Var.setScaleY(0.0f);
                yl9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, pm9 pm9Var) {
        boolean z;
        boolean z2;
        int i2;
        bm9 bm9Var = this.T;
        h8c h8cVar = bm9Var.o0;
        byte b = bm9Var.Q0;
        f(pm9Var, false);
        pm9 pm9Var2 = this.e;
        if (pm9Var2 != null && pm9Var2.equals(pm9Var)) {
            this.H = i;
            e(pm9Var);
            return;
        }
        boolean p = hwc.h(bm9Var.N).p();
        if ((b == 3 && !p) || (b == 5 && pm9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        yl9 yl9Var = this.b;
        if (z && this.f == null) {
            e29 e29Var = new e29(1, null, getContext());
            this.f = e29Var;
            e29Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(yl9Var.getImageReceiver());
            addView(this.f, mgf.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        e29 e29Var2 = this.f;
        if (e29Var2 != null) {
            if (this.L) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            e29Var2.setVisibility(i2);
        }
        c();
        this.e = pm9Var;
        if (!pm9Var.a && (pm9Var.f == null || ((!bm9Var.n() && !bm9Var.K0) || !ol6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        pm9 pm9Var3 = this.e;
        boolean z3 = pm9Var3.a;
        yl9 yl9Var2 = this.c;
        yl9 yl9Var3 = this.a;
        if (!z3 && pm9Var3.f == null) {
            yl9Var2.getImageReceiver().f();
            yl9Var.getImageReceiver().f();
            rn rnVar = new rn(4, bm9Var.N, this.e.g);
            rn rnVar2 = new rn(3, bm9Var.N, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = l8c.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                n9c.x(this, rnVar, i3, h8cVar, mode);
                n9c.x(this, rnVar2, i3, h8cVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                rnVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                rnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            yl9Var2.setAnimatedEmojiDrawable(rnVar);
            yl9Var.setAnimatedEmojiDrawable(rnVar2);
            e29 e29Var3 = this.f;
            if (e29Var3 != null) {
                e29Var3.setAnimatedEmojiDrawable(rnVar2);
            }
        } else {
            e(pm9Var);
            yl9Var2.setAnimatedEmojiDrawable(null);
            if (yl9Var3.getImageReceiver().x() != null) {
                yl9Var3.getImageReceiver().x().J(0, false, false);
            }
            e29 e29Var4 = this.f;
            if (e29Var4 != null) {
                e29Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            yl9Var3.setVisibility(8);
            yl9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            yl9Var3.setVisibility(0);
            yl9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = yl9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = yl9Var.getLayoutParams();
        int M = cn.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = yl9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = yl9Var3.getLayoutParams();
        int M2 = cn.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        in inVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - cn.M(1.0f);
            pm9 pm9Var = this.e;
            bm9 bm9Var = this.T;
            if (pm9Var != null && pm9Var.a) {
                paint = bm9Var.M0;
            } else {
                paint = bm9Var.L0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        rn rnVar = this.b.e;
        if (rnVar != null && (inVar = rnVar.k) != null) {
            int i2 = 0;
            if (this.H == 0) {
                inVar.q0(cn.M(6.0f), 0, 0, cn.M(6.0f));
            } else {
                if (this.x) {
                    i2 = cn.M(6.0f);
                }
                inVar.p0(i2);
            }
        }
        pm9 pm9Var2 = this.e;
        if (pm9Var2 != null && pm9Var2.a && this.J != null && ol6.e(8200) && ol6.e(131072)) {
            RectF rectF = cn.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            vj9 x = this.a.getImageReceiver().x();
            ojb ojbVar = this.J;
            if (x != null && (i = x.e0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            ojbVar.j = (int) (ojbVar.b.size() * f);
            this.J.g(rectF);
            this.J.d();
            this.J.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(pm9 pm9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        yl9 yl9Var;
        q0c q0cVar;
        q0c q0cVar2;
        q0c q0cVar3;
        ?? r14;
        q0c q0cVar4;
        TLRPC.Document document;
        q0c q0cVar5;
        int i;
        bm9 bm9Var = this.T;
        byte b = bm9Var.Q0;
        yl9 yl9Var2 = this.a;
        yl9 yl9Var3 = this.b;
        if (pm9Var != null && pm9Var.a) {
            yl9Var2.getImageReceiver().f0(new vj9(2131624229, cn.M(30.0f), cn.M(30.0f)));
            yl9Var3.getImageReceiver().f0(getContext().getResources().getDrawable(2131232790));
            if (this.J == null) {
                if (yxa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.J = new ojb(1, i);
            }
        } else if (b == 4 && pm9Var != null && pm9Var.f != null) {
            yl9Var2.getImageReceiver().f0(u24.g(pm9Var.f));
            yl9Var3.getImageReceiver().f0(u24.g(pm9Var.f));
        } else {
            pm9 pm9Var2 = this.e;
            if (pm9Var2.b) {
                pq7 v1 = pq7.v1(bm9Var.N);
                long j = this.e.g;
                if (v1.f5 != null) {
                    for (int i2 = 0; i2 < v1.f5.documents.size(); i2++) {
                        if (v1.f5.documents.get(i2).id == j) {
                            document = v1.f5.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                q0c f = hw3.f(document, l8c.g6, 0.2f, null);
                ImageReceiver imageReceiver = yl9Var3.getImageReceiver();
                xz5 b2 = xz5.b(document);
                if (this.r) {
                    q0cVar5 = null;
                } else {
                    q0cVar5 = f;
                }
                imageReceiver.Y(b2, "60_60_firstframe", null, null, q0cVar5, 0L, "tgs", this.e, 0);
            } else if (pm9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) x57.e0(bm9Var.N).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    q0c f2 = hw3.f(tL_availableReaction2.activate_animation, l8c.g6, 0.2f, null);
                    if (ol6.e(8200) && b != 4) {
                        q0cVar = f2;
                        yl9Var = yl9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        yl9Var2.getImageReceiver().Y(xz5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, q0cVar, 0L, "tgs", pm9Var, 0);
                        ImageReceiver imageReceiver2 = yl9Var3.getImageReceiver();
                        xz5 b3 = xz5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            q0cVar4 = null;
                        } else {
                            q0cVar4 = q0cVar;
                        }
                        imageReceiver2.Y(b3, "60_60_pcache", null, null, q0cVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        yl9Var = yl9Var2;
                        boolean z = false;
                        q0cVar = f2;
                        if (yxa.o() > 0 && b != 4) {
                            yl9Var.getImageReceiver().Y(xz5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, q0cVar, 0L, "tgs", pm9Var, 0);
                            ImageReceiver imageReceiver3 = yl9Var3.getImageReceiver();
                            xz5 b4 = xz5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                q0cVar3 = null;
                            } else {
                                q0cVar3 = q0cVar;
                            }
                            imageReceiver3.Y(b4, "60_60_firstframe", null, null, q0cVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = yl9Var3.getImageReceiver();
                            xz5 b5 = xz5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                q0cVar2 = null;
                            } else {
                                q0cVar2 = q0cVar;
                            }
                            imageReceiver4.Y(b5, "60_60_firstframe", null, null, q0cVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (yl9Var.getImageReceiver().x() != null) {
                        yl9Var.getImageReceiver().x().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Y(xz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, q0cVar, 0L, "tgs", pm9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.y0 = r14;
                    x57.e0(bm9Var.N);
                    x57.p1(imageReceiver5, xz5.b(tL_availableReaction.around_animation), lm9.a());
                }
                e29 e29Var = this.f;
                if (e29Var != null) {
                    e29Var.setImageReceiver(yl9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(pm9 pm9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(pm9Var);
        this.x = contains;
        if (contains != z2) {
            yl9 yl9Var = this.b;
            yl9 yl9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.M;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                yl9Var.setScaleX(f8 * f4);
                float f9 = this.M;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                yl9Var.setScaleY(f9 * f5);
                float f10 = this.M;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                yl9Var2.setScaleX(f10 * f6);
                float f11 = this.M;
                if (this.x) {
                    f7 = 0.76f;
                }
                yl9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = yl9Var.animate();
                float f12 = this.M;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f12 * f);
                float f13 = this.M;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator duration = scaleX.scaleY(f13 * f2).setDuration(240L);
                m93 m93Var = m93.h;
                duration.setInterpolator(m93Var).start();
                ViewPropertyAnimator animate2 = yl9Var2.animate();
                float f14 = this.M;
                if (this.x) {
                    f3 = 0.76f;
                } else {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator scaleX2 = animate2.scaleX(f14 * f3);
                float f15 = this.M;
                if (this.x) {
                    f7 = 0.76f;
                }
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(m93Var).start();
            }
            requestLayout();
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        this.d.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        pm9 pm9Var = this.e;
        if (pm9Var != null) {
            String str = pm9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(xo6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        am9 am9Var;
        if (this.S) {
            bm9 bm9Var = this.T;
            if (bm9Var.U == null) {
                int action = motionEvent.getAction();
                wl9 wl9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = bm9Var.Q0) != 3 && b != 4 && b != 5 && ((am9Var = bm9Var.k0) == null || am9Var.z())) {
                        cn.h3(wl9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((bm9Var.p0 == null || bm9Var.r0 > 0.8f) && bm9Var.k0 != null)) {
                    bm9Var.v0 = true;
                    if (System.currentTimeMillis() - bm9Var.w0 > 300) {
                        bm9Var.w0 = System.currentTimeMillis();
                        am9 am9Var2 = bm9Var.k0;
                        pm9 pm9Var = this.e;
                        if (bm9Var.r0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        am9Var2.y(this, pm9Var, z, false);
                    }
                }
                if (!bm9Var.v0 && bm9Var.p0 != null) {
                    bm9Var.s0 = 0.0f;
                    float f = bm9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    bm9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new ql9(bm9Var, f));
                    bm9Var.U.addListener(new kd8(bm9Var, (byte) 2));
                    bm9Var.U.setDuration(150L);
                    bm9Var.U.setInterpolator(m93.f);
                    bm9Var.U.start();
                }
                cn.r(wl9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
