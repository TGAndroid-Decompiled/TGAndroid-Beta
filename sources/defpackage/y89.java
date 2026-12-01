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
public final class y89 extends FrameLayout {
    public int E;
    public boolean F;
    public x4b G;
    public final u89 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final u89 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final a99 Q;
    public final x89 a;
    public final x89 b;
    public final x89 c;
    public final ImageReceiver d;
    public o99 e;
    public tp8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public y89(a99 a99Var, Context context) {
        super(context);
        this.Q = a99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new u89(this, (byte) 0);
        this.J = 1.0f;
        this.L = new u89(this, (byte) 1);
        this.P = true;
        x89 x89Var = new x89(this, context, (byte) 0);
        this.a = x89Var;
        x89 x89Var2 = new x89(this, context, (byte) 1);
        this.b = x89Var2;
        x89Var.getImageReceiver().M(0);
        x89Var.getImageReceiver().v0 = false;
        x89 x89Var3 = new x89(this, context, (byte) 2);
        this.c = x89Var3;
        addView(x89Var, vxe.e(34, 34, 17));
        addView(x89Var3, vxe.e(34, 34, 17));
        addView(x89Var2, vxe.e(34, 34, 17));
        if (a99Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        x89Var.setLayerNum(Integer.MAX_VALUE);
        x89Var2.setLayerNum(Integer.MAX_VALUE);
        x89Var2.a.M(0);
        ImageReceiver imageReceiver = x89Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        x89Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        x89 x89Var = this.b;
        vl vlVar = x89Var.e;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        } else {
            imageReceiver = x89Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            a99 a99Var = this.Q;
            if (a99Var.y0 == null && !this.O && a99Var.H0) {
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
                x89 x89Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                x89Var.setScaleY(f4 * f2);
                x89 x89Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                x89Var2.setScaleX(f5 * f3);
                return;
            }
            return;
        }
        gl.r(this.H);
        if (this.r) {
            if (this.a.getImageReceiver().y() != null && !this.a.getImageReceiver().y().t() && !this.n) {
                this.n = true;
                if (i == 0) {
                    this.F = false;
                    this.a.getImageReceiver().y().stop();
                    this.a.getImageReceiver().y().I(0, false, false);
                    this.H.run();
                    return;
                }
                this.F = true;
                this.a.getImageReceiver().y().stop();
                this.a.getImageReceiver().y().I(0, false, false);
                gl.e3(this.H, i);
                return;
            }
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().t()) {
                this.a.getImageReceiver().y().I(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            x89 x89Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            x89Var3.setScaleY(f6 * f);
            x89 x89Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            x89Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new x79(this, (byte) 4));
            this.K.setDuration(150L);
            this.K.setInterpolator(q53.h);
            this.K.setStartDelay(i * this.Q.c);
            this.K.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        a99 a99Var = this.Q;
        float f3 = 1.0f;
        x89 x89Var = this.b;
        if (z) {
            gl.r(this.H);
            x89 x89Var2 = this.a;
            if (x89Var2.getImageReceiver().y() != null && !x89Var2.getImageReceiver().y().t()) {
                x89Var2.getImageReceiver().y().stop();
                if (a99Var.k0) {
                    x89Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    x89Var2.getImageReceiver().y().I(x89Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            x89Var.setVisibility(4);
            x89Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            x89Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            x89Var.setScaleX(f5 * f3);
        } else {
            x89Var.animate().cancel();
            if (a99Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                x89Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                x89Var.setScaleX(f7 * f3);
            } else {
                x89Var.setScaleY(0.0f);
                x89Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, o99 o99Var) {
        boolean z;
        boolean z2;
        int i2;
        a99 a99Var = this.Q;
        atb atbVar = a99Var.l0;
        byte b = a99Var.N0;
        f(o99Var, false);
        o99 o99Var2 = this.e;
        if (o99Var2 != null && o99Var2.equals(o99Var)) {
            this.E = i;
            e(o99Var);
            return;
        }
        boolean p = dgc.h(a99Var.K).p();
        if ((b == 3 && !p) || (b == 5 && o99Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        x89 x89Var = this.b;
        if (z && this.f == null) {
            tp8 tp8Var = new tp8(1, null, getContext());
            this.f = tp8Var;
            tp8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(x89Var.getImageReceiver());
            addView(this.f, vxe.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        tp8 tp8Var2 = this.f;
        if (tp8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            tp8Var2.setVisibility(i2);
        }
        c();
        this.e = o99Var;
        if (!o99Var.a && (o99Var.f == null || ((!a99Var.n() && !a99Var.H0) || !mb6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        o99 o99Var3 = this.e;
        boolean z3 = o99Var3.a;
        x89 x89Var2 = this.c;
        x89 x89Var3 = this.a;
        if (!z3 && o99Var3.f == null) {
            x89Var2.getImageReceiver().f();
            x89Var.getImageReceiver().f();
            vl vlVar = new vl(4, a99Var.K, this.e.g);
            vl vlVar2 = new vl(3, a99Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = etb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                cub.x(this, vlVar, i3, atbVar, mode);
                cub.x(this, vlVar2, i3, atbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                vlVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                vlVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            x89Var2.setAnimatedEmojiDrawable(vlVar);
            x89Var.setAnimatedEmojiDrawable(vlVar2);
            tp8 tp8Var3 = this.f;
            if (tp8Var3 != null) {
                tp8Var3.setAnimatedEmojiDrawable(vlVar2);
            }
        } else {
            e(o99Var);
            x89Var2.setAnimatedEmojiDrawable(null);
            if (x89Var3.getImageReceiver().y() != null) {
                x89Var3.getImageReceiver().y().I(0, false, false);
            }
            tp8 tp8Var4 = this.f;
            if (tp8Var4 != null) {
                tp8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            x89Var3.setVisibility(8);
            x89Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            x89Var3.setVisibility(0);
            x89Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = x89Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = x89Var.getLayoutParams();
        int M = gl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = x89Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = x89Var3.getLayoutParams();
        int M2 = gl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        ml mlVar;
        Paint paint;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - gl.M(1.0f);
            o99 o99Var = this.e;
            a99 a99Var = this.Q;
            if (o99Var != null && o99Var.a) {
                paint = a99Var.J0;
            } else {
                paint = a99Var.I0;
            }
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, paint);
        }
        vl vlVar = this.b.e;
        if (vlVar != null && (mlVar = vlVar.k) != null) {
            int i2 = 0;
            if (this.E == 0) {
                mlVar.r0(gl.M(6.0f), 0, 0, gl.M(6.0f));
            } else {
                if (this.x) {
                    i2 = gl.M(6.0f);
                }
                mlVar.q0(i2);
            }
        }
        o99 o99Var2 = this.e;
        if (o99Var2 != null && o99Var2.a && this.G != null && mb6.e(8200) && mb6.e(131072)) {
            RectF rectF = gl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            t69 y = this.a.getImageReceiver().y();
            x4b x4bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            x4bVar.j = (int) (x4bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(o99 o99Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        x89 x89Var;
        jlb jlbVar;
        jlb jlbVar2;
        jlb jlbVar3;
        ?? r14;
        jlb jlbVar4;
        TLRPC.Document document;
        jlb jlbVar5;
        int i;
        a99 a99Var = this.Q;
        byte b = a99Var.N0;
        x89 x89Var2 = this.a;
        x89 x89Var3 = this.b;
        if (o99Var != null && o99Var.a) {
            x89Var2.getImageReceiver().g0(new t69(2131624214, gl.M(30.0f), gl.M(30.0f)));
            x89Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232778));
            if (this.G == null) {
                if (wja.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new x4b(1, i);
            }
        } else if (b == 4 && o99Var != null && o99Var.f != null) {
            x89Var2.getImageReceiver().g0(yw3.g(o99Var.f));
            x89Var3.getImageReceiver().g0(yw3.g(o99Var.f));
        } else {
            o99 o99Var2 = this.e;
            if (o99Var2.b) {
                fg7 s1 = fg7.s1(a99Var.K);
                long j = this.e.g;
                if (s1.X4 != null) {
                    for (int i2 = 0; i2 < s1.X4.documents.size(); i2++) {
                        if (s1.X4.documents.get(i2).id == j) {
                            document = s1.X4.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                jlb f = rq3.f(document, etb.m6, 0.2f, null);
                ImageReceiver imageReceiver = x89Var3.getImageReceiver();
                iq5 b2 = iq5.b(document);
                if (this.r) {
                    jlbVar5 = null;
                } else {
                    jlbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, jlbVar5, 0L, "tgs", this.e, 0);
            } else if (o99Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) nv6.d0(a99Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    jlb f2 = rq3.f(tL_availableReaction2.activate_animation, etb.m6, 0.2f, null);
                    if (mb6.e(8200) && b != 4) {
                        jlbVar = f2;
                        x89Var = x89Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        x89Var2.getImageReceiver().Z(iq5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, jlbVar, 0L, "tgs", o99Var, 0);
                        ImageReceiver imageReceiver2 = x89Var3.getImageReceiver();
                        iq5 b3 = iq5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            jlbVar4 = null;
                        } else {
                            jlbVar4 = jlbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, jlbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        x89Var = x89Var2;
                        boolean z = false;
                        jlbVar = f2;
                        if (wja.o() > 0 && b != 4) {
                            x89Var.getImageReceiver().Z(iq5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, jlbVar, 0L, "tgs", o99Var, 0);
                            ImageReceiver imageReceiver3 = x89Var3.getImageReceiver();
                            iq5 b4 = iq5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                jlbVar3 = null;
                            } else {
                                jlbVar3 = jlbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, jlbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = x89Var3.getImageReceiver();
                            iq5 b5 = iq5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                jlbVar2 = null;
                            } else {
                                jlbVar2 = jlbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, jlbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (x89Var.getImageReceiver().y() != null) {
                        x89Var.getImageReceiver().y().I(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(iq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, jlbVar, 0L, "tgs", o99Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    nv6.d0(a99Var.K);
                    nv6.o1(imageReceiver5, iq5.b(tL_availableReaction.around_animation), k99.a());
                }
                tp8 tp8Var = this.f;
                if (tp8Var != null) {
                    tp8Var.setImageReceiver(x89Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(o99 o99Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(o99Var);
        this.x = contains;
        if (contains != z2) {
            x89 x89Var = this.b;
            x89 x89Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                x89Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                x89Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                x89Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                x89Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = x89Var.animate();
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
                q53 q53Var = q53.h;
                duration.setInterpolator(q53Var).start();
                ViewPropertyAnimator animate2 = x89Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(q53Var).start();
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
        o99 o99Var = this.e;
        if (o99Var != null) {
            String str = o99Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(ue6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        z89 z89Var;
        if (this.P) {
            a99 a99Var = this.Q;
            if (a99Var.R == null) {
                int action = motionEvent.getAction();
                u89 u89Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = a99Var.N0) != 3 && b != 4 && b != 5 && ((z89Var = a99Var.h0) == null || z89Var.k())) {
                        gl.e3(u89Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((a99Var.m0 == null || a99Var.o0 > 0.8f) && a99Var.h0 != null)) {
                    a99Var.s0 = true;
                    if (System.currentTimeMillis() - a99Var.t0 > 300) {
                        a99Var.t0 = System.currentTimeMillis();
                        z89 z89Var2 = a99Var.h0;
                        o99 o99Var = this.e;
                        if (a99Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z89Var2.j(this, o99Var, z, false);
                    }
                }
                if (!a99Var.s0 && a99Var.m0 != null) {
                    a99Var.p0 = 0.0f;
                    float f = a99Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    a99Var.R = ofFloat;
                    ofFloat.addUpdateListener(new o89(a99Var, f));
                    a99Var.R.addListener(new y08(a99Var, (byte) 2));
                    a99Var.R.setDuration(150L);
                    a99Var.R.setInterpolator(q53.f);
                    a99Var.R.start();
                }
                gl.r(u89Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
