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
public final class zk9 extends FrameLayout {
    public int H;
    public boolean I;
    public pib J;
    public final wk9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final wk9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final bl9 T;
    public final yk9 a;
    public final yk9 b;
    public final yk9 c;
    public final ImageReceiver d;
    public pl9 e;
    public f19 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public zk9(bl9 bl9Var, Context context) {
        super(context);
        this.T = bl9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.K = new wk9(this, (byte) 0);
        this.M = 1.0f;
        this.O = new wk9(this, (byte) 1);
        this.S = true;
        yk9 yk9Var = new yk9(this, context, (byte) 0);
        this.a = yk9Var;
        yk9 yk9Var2 = new yk9(this, context, (byte) 1);
        this.b = yk9Var2;
        yk9Var.getImageReceiver().L(0);
        yk9Var.getImageReceiver().y0 = false;
        yk9 yk9Var3 = new yk9(this, context, (byte) 2);
        this.c = yk9Var3;
        addView(yk9Var, eff.e(34, 34, 17));
        addView(yk9Var3, eff.e(34, 34, 17));
        addView(yk9Var2, eff.e(34, 34, 17));
        if (bl9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        yk9Var.setLayerNum(Integer.MAX_VALUE);
        yk9Var2.setLayerNum(Integer.MAX_VALUE);
        yk9Var2.a.L(0);
        ImageReceiver imageReceiver = yk9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        yk9Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        yk9 yk9Var = this.b;
        rn rnVar = yk9Var.e;
        if (rnVar != null) {
            imageReceiver = rnVar.k;
        } else {
            imageReceiver = yk9Var.a;
        }
        if (imageReceiver != null && imageReceiver.x() != null) {
            bl9 bl9Var = this.T;
            if (bl9Var.B0 == null && !this.R && bl9Var.K0) {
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
                yk9 yk9Var = this.b;
                float f4 = this.M;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                yk9Var.setScaleY(f4 * f2);
                yk9 yk9Var2 = this.b;
                float f5 = this.M;
                if (!this.x) {
                    f3 = 1.0f;
                }
                yk9Var2.setScaleX(f5 * f3);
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
            yk9 yk9Var3 = this.b;
            float f6 = this.M;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            yk9Var3.setScaleY(f6 * f);
            yk9 yk9Var4 = this.b;
            float f7 = this.M;
            if (!this.x) {
                f3 = 1.0f;
            }
            yk9Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new j69(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(k93.h);
            this.N.setStartDelay(i * this.T.c);
            this.N.start();
            this.n = true;
        }
    }

    public final void c() {
        float f;
        float f2;
        boolean z = this.r;
        bl9 bl9Var = this.T;
        float f3 = 1.0f;
        yk9 yk9Var = this.b;
        if (z) {
            cn.r(this.K);
            yk9 yk9Var2 = this.a;
            if (yk9Var2.getImageReceiver().x() != null && !yk9Var2.getImageReceiver().x().u()) {
                yk9Var2.getImageReceiver().x().stop();
                if (bl9Var.n0) {
                    yk9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    yk9Var2.getImageReceiver().x().J(yk9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            yk9Var.setVisibility(4);
            yk9Var2.setVisibility(0);
            this.w = false;
            float f4 = this.M;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            yk9Var.setScaleY(f4 * f2);
            float f5 = this.M;
            if (this.x) {
                f3 = 0.76f;
            }
            yk9Var.setScaleX(f5 * f3);
        } else {
            yk9Var.animate().cancel();
            if (bl9Var.R0) {
                float f6 = this.M;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                yk9Var.setScaleY(f6 * f);
                float f7 = this.M;
                if (this.x) {
                    f3 = 0.76f;
                }
                yk9Var.setScaleX(f7 * f3);
            } else {
                yk9Var.setScaleY(0.0f);
                yk9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, pl9 pl9Var) {
        boolean z;
        boolean z2;
        int i2;
        bl9 bl9Var = this.T;
        z6c z6cVar = bl9Var.o0;
        byte b = bl9Var.Q0;
        f(pl9Var, false);
        pl9 pl9Var2 = this.e;
        if (pl9Var2 != null && pl9Var2.equals(pl9Var)) {
            this.H = i;
            e(pl9Var);
            return;
        }
        boolean p = yuc.h(bl9Var.N).p();
        if ((b == 3 && !p) || (b == 5 && pl9Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.L = z;
        yk9 yk9Var = this.b;
        if (z && this.f == null) {
            f19 f19Var = new f19(1, null, getContext());
            this.f = f19Var;
            f19Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(yk9Var.getImageReceiver());
            addView(this.f, eff.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        f19 f19Var2 = this.f;
        if (f19Var2 != null) {
            if (this.L) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            f19Var2.setVisibility(i2);
        }
        c();
        this.e = pl9Var;
        if (!pl9Var.a && (pl9Var.f == null || ((!bl9Var.n() && !bl9Var.K0) || !ml6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        pl9 pl9Var3 = this.e;
        boolean z3 = pl9Var3.a;
        yk9 yk9Var2 = this.c;
        yk9 yk9Var3 = this.a;
        if (!z3 && pl9Var3.f == null) {
            yk9Var2.getImageReceiver().f();
            yk9Var.getImageReceiver().f();
            rn rnVar = new rn(4, bl9Var.N, this.e.g);
            rn rnVar2 = new rn(3, bl9Var.N, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = d7c.p6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                f8c.x(this, rnVar, i3, z6cVar, mode);
                f8c.x(this, rnVar2, i3, z6cVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                rnVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                rnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            yk9Var2.setAnimatedEmojiDrawable(rnVar);
            yk9Var.setAnimatedEmojiDrawable(rnVar2);
            f19 f19Var3 = this.f;
            if (f19Var3 != null) {
                f19Var3.setAnimatedEmojiDrawable(rnVar2);
            }
        } else {
            e(pl9Var);
            yk9Var2.setAnimatedEmojiDrawable(null);
            if (yk9Var3.getImageReceiver().x() != null) {
                yk9Var3.getImageReceiver().x().J(0, false, false);
            }
            f19 f19Var4 = this.f;
            if (f19Var4 != null) {
                f19Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            yk9Var3.setVisibility(8);
            yk9Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            yk9Var3.setVisibility(0);
            yk9Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = yk9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = yk9Var.getLayoutParams();
        int M = cn.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = yk9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = yk9Var3.getLayoutParams();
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
            pl9 pl9Var = this.e;
            bl9 bl9Var = this.T;
            if (pl9Var != null && pl9Var.a) {
                paint = bl9Var.M0;
            } else {
                paint = bl9Var.L0;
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
        pl9 pl9Var2 = this.e;
        if (pl9Var2 != null && pl9Var2.a && this.J != null && ml6.e(8200) && ml6.e(131072)) {
            RectF rectF = cn.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            vi9 x = this.a.getImageReceiver().x();
            pib pibVar = this.J;
            if (x != null && (i = x.e0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            pibVar.j = (int) (pibVar.b.size() * f);
            this.J.g(rectF);
            this.J.d();
            this.J.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(pl9 pl9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        yk9 yk9Var;
        jzb jzbVar;
        jzb jzbVar2;
        jzb jzbVar3;
        ?? r14;
        jzb jzbVar4;
        TLRPC.Document document;
        jzb jzbVar5;
        int i;
        bl9 bl9Var = this.T;
        byte b = bl9Var.Q0;
        yk9 yk9Var2 = this.a;
        yk9 yk9Var3 = this.b;
        if (pl9Var != null && pl9Var.a) {
            yk9Var2.getImageReceiver().f0(new vi9(2131624229, cn.M(30.0f), cn.M(30.0f)));
            yk9Var3.getImageReceiver().f0(getContext().getResources().getDrawable(2131232790));
            if (this.J == null) {
                if (xwa.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.J = new pib(1, i);
            }
        } else if (b == 4 && pl9Var != null && pl9Var.f != null) {
            yk9Var2.getImageReceiver().f0(s24.g(pl9Var.f));
            yk9Var3.getImageReceiver().f0(s24.g(pl9Var.f));
        } else {
            pl9 pl9Var2 = this.e;
            if (pl9Var2.b) {
                cq7 w1 = cq7.w1(bl9Var.N);
                long j = this.e.g;
                if (w1.f5 != null) {
                    for (int i2 = 0; i2 < w1.f5.documents.size(); i2++) {
                        if (w1.f5.documents.get(i2).id == j) {
                            document = w1.f5.documents.get(i2);
                            break;
                        }
                    }
                }
                document = null;
                jzb f = fw3.f(document, d7c.g6, 0.2f, null);
                ImageReceiver imageReceiver = yk9Var3.getImageReceiver();
                tz5 b2 = tz5.b(document);
                if (this.r) {
                    jzbVar5 = null;
                } else {
                    jzbVar5 = f;
                }
                imageReceiver.Y(b2, "60_60_firstframe", null, null, jzbVar5, 0L, "tgs", this.e, 0);
            } else if (pl9Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) i57.e0(bl9Var.N).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    jzb f2 = fw3.f(tL_availableReaction2.activate_animation, d7c.g6, 0.2f, null);
                    if (ml6.e(8200) && b != 4) {
                        jzbVar = f2;
                        yk9Var = yk9Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        yk9Var2.getImageReceiver().Y(tz5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, jzbVar, 0L, "tgs", pl9Var, 0);
                        ImageReceiver imageReceiver2 = yk9Var3.getImageReceiver();
                        tz5 b3 = tz5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            jzbVar4 = null;
                        } else {
                            jzbVar4 = jzbVar;
                        }
                        imageReceiver2.Y(b3, "60_60_pcache", null, null, jzbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        yk9Var = yk9Var2;
                        boolean z = false;
                        jzbVar = f2;
                        if (xwa.o() > 0 && b != 4) {
                            yk9Var.getImageReceiver().Y(tz5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, jzbVar, 0L, "tgs", pl9Var, 0);
                            ImageReceiver imageReceiver3 = yk9Var3.getImageReceiver();
                            tz5 b4 = tz5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                jzbVar3 = null;
                            } else {
                                jzbVar3 = jzbVar;
                            }
                            imageReceiver3.Y(b4, "60_60_firstframe", null, null, jzbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = yk9Var3.getImageReceiver();
                            tz5 b5 = tz5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                jzbVar2 = null;
                            } else {
                                jzbVar2 = jzbVar;
                            }
                            imageReceiver4.Y(b5, "60_60_firstframe", null, null, jzbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (yk9Var.getImageReceiver().x() != null) {
                        yk9Var.getImageReceiver().x().J(r14, r14, true);
                    }
                    this.c.getImageReceiver().Y(tz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, jzbVar, 0L, "tgs", pl9Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.y0 = r14;
                    i57.e0(bl9Var.N);
                    i57.p1(imageReceiver5, tz5.b(tL_availableReaction.around_animation), ll9.a());
                }
                f19 f19Var = this.f;
                if (f19Var != null) {
                    f19Var.setImageReceiver(yk9Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(pl9 pl9Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(pl9Var);
        this.x = contains;
        if (contains != z2) {
            yk9 yk9Var = this.b;
            yk9 yk9Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.M;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                yk9Var.setScaleX(f8 * f4);
                float f9 = this.M;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                yk9Var.setScaleY(f9 * f5);
                float f10 = this.M;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                yk9Var2.setScaleX(f10 * f6);
                float f11 = this.M;
                if (this.x) {
                    f7 = 0.76f;
                }
                yk9Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = yk9Var.animate();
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
                k93 k93Var = k93.h;
                duration.setInterpolator(k93Var).start();
                ViewPropertyAnimator animate2 = yk9Var2.animate();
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
                scaleX2.scaleY(f15 * f7).setDuration(240L).setInterpolator(k93Var).start();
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
        pl9 pl9Var = this.e;
        if (pl9Var != null) {
            String str = pl9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(uo6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        al9 al9Var;
        if (this.S) {
            bl9 bl9Var = this.T;
            if (bl9Var.U == null) {
                int action = motionEvent.getAction();
                wk9 wk9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = bl9Var.Q0) != 3 && b != 4 && b != 5 && ((al9Var = bl9Var.k0) == null || al9Var.z())) {
                        cn.h3(wk9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((bl9Var.p0 == null || bl9Var.r0 > 0.8f) && bl9Var.k0 != null)) {
                    bl9Var.v0 = true;
                    if (System.currentTimeMillis() - bl9Var.w0 > 300) {
                        bl9Var.w0 = System.currentTimeMillis();
                        al9 al9Var2 = bl9Var.k0;
                        pl9 pl9Var = this.e;
                        if (bl9Var.r0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        al9Var2.y(this, pl9Var, z, false);
                    }
                }
                if (!bl9Var.v0 && bl9Var.p0 != null) {
                    bl9Var.s0 = 0.0f;
                    float f = bl9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    bl9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new qk9(bl9Var, f));
                    bl9Var.U.addListener(new kc8(bl9Var, (byte) 2));
                    bl9Var.U.setDuration(150L);
                    bl9Var.U.setInterpolator(k93.f);
                    bl9Var.U.start();
                }
                cn.r(wk9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
