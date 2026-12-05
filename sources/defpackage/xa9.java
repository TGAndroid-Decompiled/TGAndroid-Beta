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
public final class xa9 extends FrameLayout {
    public int E;
    public boolean F;
    public e7b G;
    public final ua9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final ua9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final za9 Q;
    public final wa9 a;
    public final wa9 b;
    public final wa9 c;
    public final ImageReceiver d;
    public nb9 e;
    public rr8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public xa9(za9 za9Var, Context context) {
        super(context);
        this.Q = za9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new ua9(this, (byte) 0);
        this.J = 1.0f;
        this.L = new ua9(this, (byte) 1);
        this.P = true;
        wa9 wa9Var = new wa9(this, context, (byte) 0);
        this.a = wa9Var;
        wa9 wa9Var2 = new wa9(this, context, (byte) 1);
        this.b = wa9Var2;
        wa9Var.getImageReceiver().M(0);
        wa9Var.getImageReceiver().v0 = false;
        wa9 wa9Var3 = new wa9(this, context, (byte) 2);
        this.c = wa9Var3;
        addView(wa9Var, j0f.e(34, 34, 17));
        addView(wa9Var3, j0f.e(34, 34, 17));
        addView(wa9Var2, j0f.e(34, 34, 17));
        if (za9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        wa9Var.setLayerNum(Integer.MAX_VALUE);
        wa9Var2.setLayerNum(Integer.MAX_VALUE);
        wa9Var2.a.M(0);
        ImageReceiver imageReceiver = wa9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        wa9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        wa9 wa9Var = this.b;
        em emVar = wa9Var.e;
        if (emVar != null) {
            imageReceiver = emVar.k;
        } else {
            imageReceiver = wa9Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            za9 za9Var = this.Q;
            if (za9Var.y0 == null && !this.O && za9Var.H0) {
                if (imageReceiver.y().b0 <= 2) {
                    imageReceiver.y().stop();
                    return;
                }
                return;
            }
            imageReceiver.y().start();
        }
    }

    public final void b(int i) {
        float f;
        float f2;
        float f3 = 0.76f;
        if (!this.Q.k0) {
            c();
            this.n = true;
            if (!this.r) {
                this.b.setVisibility(0);
                wa9 wa9Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                wa9Var.setScaleY(f4 * f2);
                wa9 wa9Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                wa9Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        pl.r(this.H);
        if (this.r) {
            if (this.a.getImageReceiver().y() != null && !this.a.getImageReceiver().y().u() && !this.n) {
                this.n = true;
                if (i == 0) {
                    this.F = false;
                    this.a.getImageReceiver().y().stop();
                    this.a.getImageReceiver().y().J(0, false, false);
                    this.H.run();
                    return;
                }
                this.F = true;
                this.a.getImageReceiver().y().stop();
                this.a.getImageReceiver().y().J(0, false, false);
                pl.f3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().u()) {
                this.a.getImageReceiver().y().J(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            wa9 wa9Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            wa9Var3.setScaleY(f6 * f);
            wa9 wa9Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            wa9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new e49(this, (byte) 8));
            this.K.setDuration(150L);
            this.K.setInterpolator(j63.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        za9 za9Var = this.Q;
        float f3 = 1.0f;
        wa9 wa9Var = this.b;
        if (z) {
            pl.r(this.H);
            wa9 wa9Var2 = this.a;
            if (wa9Var2.getImageReceiver().y() != null && !wa9Var2.getImageReceiver().y().u()) {
                wa9Var2.getImageReceiver().y().stop();
                if (za9Var.k0) {
                    wa9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    wa9Var2.getImageReceiver().y().J(wa9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            wa9Var.setVisibility(4);
            wa9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            wa9Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            wa9Var.setScaleX(f5 * f3);
        } else {
            wa9Var.animate().cancel();
            if (za9Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                wa9Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                wa9Var.setScaleX(f7 * f3);
            } else {
                wa9Var.setScaleY(0.0f);
                wa9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, nb9 nb9Var) {
        boolean z;
        boolean z2;
        int i2;
        za9 za9Var = this.Q;
        hvb hvbVar = za9Var.l0;
        byte b = za9Var.N0;
        f(nb9Var, false);
        nb9 nb9Var2 = this.e;
        if (nb9Var2 != null && nb9Var2.equals(nb9Var)) {
            this.E = i;
            e(nb9Var);
            return;
        }
        boolean p = nic.h(za9Var.K).p();
        if ((b == 3 && !p) || (b == 5 && nb9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        wa9 wa9Var = this.b;
        if (z && this.f == null) {
            rr8 rr8Var = new rr8(1, null, getContext());
            this.f = rr8Var;
            rr8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(wa9Var.getImageReceiver());
            addView(this.f, j0f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        rr8 rr8Var2 = this.f;
        if (rr8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            rr8Var2.setVisibility(i2);
        }
        c();
        this.e = nb9Var;
        if (!nb9Var.a && (nb9Var.f == null || ((!za9Var.n() && !za9Var.H0) || !rc6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        nb9 nb9Var3 = this.e;
        boolean z3 = nb9Var3.a;
        wa9 wa9Var2 = this.c;
        wa9 wa9Var3 = this.a;
        if (!z3 && nb9Var3.f == null) {
            wa9Var2.getImageReceiver().f();
            wa9Var.getImageReceiver().f();
            em emVar = new em(4, za9Var.K, this.e.g);
            em emVar2 = new em(3, za9Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = lvb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                jwb.x(this, emVar, i3, hvbVar, mode);
                jwb.x(this, emVar2, i3, hvbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                emVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                emVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            wa9Var2.setAnimatedEmojiDrawable(emVar);
            wa9Var.setAnimatedEmojiDrawable(emVar2);
            rr8 rr8Var3 = this.f;
            if (rr8Var3 != null) {
                rr8Var3.setAnimatedEmojiDrawable(emVar2);
            }
        } else {
            e(nb9Var);
            wa9Var2.setAnimatedEmojiDrawable(null);
            if (wa9Var3.getImageReceiver().y() != null) {
                wa9Var3.getImageReceiver().y().J(0, false, false);
            }
            rr8 rr8Var4 = this.f;
            if (rr8Var4 != null) {
                rr8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            wa9Var3.setVisibility(8);
            wa9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            wa9Var3.setVisibility(0);
            wa9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = wa9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = wa9Var.getLayoutParams();
        int M = pl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = wa9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = wa9Var3.getLayoutParams();
        int M2 = pl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        vl vlVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - pl.M(1.0f);
            nb9 nb9Var = this.e;
            za9 za9Var = this.Q;
            if (nb9Var != null && nb9Var.a) {
                paint = za9Var.J0;
            } else {
                paint = za9Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        em emVar = this.b.e;
        if (emVar != null && (vlVar = emVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                vlVar.r0(pl.M(6.0f), 0, 0, pl.M(6.0f));
            } else {
                if (this.x) {
                    i2 = pl.M(6.0f);
                }
                vlVar.q0(i2);
            }
        }
        nb9 nb9Var2 = this.e;
        if (nb9Var2 != null && nb9Var2.a && this.G != null && rc6.e(8200) && rc6.e(131072)) {
            RectF rectF = pl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            u89 y = this.a.getImageReceiver().y();
            e7b e7bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            e7bVar.j = (int) (e7bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(nb9 nb9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        wa9 wa9Var;
        pnb pnbVar;
        pnb pnbVar2;
        pnb pnbVar3;
        ?? r14;
        pnb pnbVar4;
        TLRPC.Document document;
        pnb pnbVar5;
        int i;
        za9 za9Var = this.Q;
        byte b = za9Var.N0;
        wa9 wa9Var2 = this.a;
        wa9 wa9Var3 = this.b;
        if (nb9Var != null && nb9Var.a) {
            wa9Var2.getImageReceiver().g0(new u89(2131624214, pl.M(30.0f), pl.M(30.0f)));
            wa9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232782));
            if (this.G == null) {
                if (tla.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new e7b(1, i);
            }
        } else if (b == 4 && nb9Var != null && nb9Var.f != null) {
            wa9Var2.getImageReceiver().g0(ux3.g(nb9Var.f));
            wa9Var3.getImageReceiver().g0(ux3.g(nb9Var.f));
        } else {
            nb9 nb9Var2 = this.e;
            if (nb9Var2.b) {
                kh7 s1 = kh7.s1(za9Var.K);
                long j = this.e.g;
                if (s1.Z4 != null) {
                    for (int i2 = 0; i2 < s1.Z4.documents.size(); i2++) {
                        if (s1.Z4.documents.get(i2).id == j) {
                            document = s1.Z4.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                pnb f = nr3.f(document, lvb.m6, 0.2f, null);
                ImageReceiver imageReceiver = wa9Var3.getImageReceiver();
                lr5 b2 = lr5.b(document);
                if (this.r) {
                    pnbVar5 = null;
                } else {
                    pnbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, pnbVar5, 0L, "tgs", this.e, 0);
            } else if (nb9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) sw6.d0(za9Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    pnb f2 = nr3.f(tL_availableReaction2.activate_animation, lvb.m6, 0.2f, null);
                    if (rc6.e(8200) && b != 4) {
                        pnbVar = f2;
                        wa9Var = wa9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        wa9Var2.getImageReceiver().Z(lr5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, pnbVar, 0L, "tgs", nb9Var, 0);
                        ImageReceiver imageReceiver2 = wa9Var3.getImageReceiver();
                        lr5 b3 = lr5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            pnbVar4 = null;
                        } else {
                            pnbVar4 = pnbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, pnbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        wa9Var = wa9Var2;
                        boolean z = false;
                        pnbVar = f2;
                        if (tla.o() > 0 && b != 4) {
                            wa9Var.getImageReceiver().Z(lr5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, pnbVar, 0L, "tgs", nb9Var, 0);
                            ImageReceiver imageReceiver3 = wa9Var3.getImageReceiver();
                            lr5 b4 = lr5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                pnbVar3 = null;
                            } else {
                                pnbVar3 = pnbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, pnbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = wa9Var3.getImageReceiver();
                            lr5 b5 = lr5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                pnbVar2 = null;
                            } else {
                                pnbVar2 = pnbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, pnbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (wa9Var.getImageReceiver().y() != null) {
                        wa9Var.getImageReceiver().y().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(lr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, pnbVar, 0L, "tgs", nb9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    sw6.d0(za9Var.K);
                    sw6.o1(imageReceiver5, lr5.b(tL_availableReaction.around_animation), jb9.a());
                }
                rr8 rr8Var = this.f;
                if (rr8Var != null) {
                    rr8Var.setImageReceiver(wa9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(nb9 nb9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(nb9Var);
        this.x = contains;
        if (contains != z2) {
            wa9 wa9Var = this.b;
            wa9 wa9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                wa9Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                wa9Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                wa9Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                wa9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = wa9Var.animate();
                float f12 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f12 * f);
                float f13 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator duration = scaleX.scaleY(f13 * f2).setDuration(240L);
                j63 j63Var = j63.h;
                duration.setInterpolator(j63Var).start();
                ViewPropertyAnimator animate2 = wa9Var2.animate();
                float f14 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                } else {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator scaleX2 = animate2.scaleX(f14 * f3);
                float f15 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(j63Var).start();
            }
            requestLayout();
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        this.d.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        nb9 nb9Var = this.e;
        if (nb9Var != null) {
            String str = nb9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(ag6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        ya9 ya9Var;
        if (this.P) {
            za9 za9Var = this.Q;
            if (za9Var.R == null) {
                int action = motionEvent.getAction();
                ua9 ua9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = za9Var.N0) != 3 && b != 4 && b != 5 && ((ya9Var = za9Var.h0) == null || ya9Var.k())) {
                        pl.f3(ua9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((za9Var.m0 == null || za9Var.o0 > 0.8f) && za9Var.h0 != null)) {
                    za9Var.s0 = true;
                    if (System.currentTimeMillis() - za9Var.t0 > 300) {
                        za9Var.t0 = System.currentTimeMillis();
                        ya9 ya9Var2 = za9Var.h0;
                        nb9 nb9Var = this.e;
                        if (za9Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ya9Var2.j(this, nb9Var, z, false);
                    }
                }
                if (!za9Var.s0 && za9Var.m0 != null) {
                    za9Var.p0 = 0.0f;
                    float f = za9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    za9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new oa9(za9Var, f));
                    za9Var.R.addListener(new v28(za9Var, (byte) 2));
                    za9Var.R.setDuration(150L);
                    za9Var.R.setInterpolator(j63.f);
                    za9Var.R.start();
                }
                pl.r(ua9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
