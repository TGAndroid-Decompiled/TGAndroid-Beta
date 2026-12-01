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
public final class w89 extends FrameLayout {
    public int E;
    public boolean F;
    public w4b G;
    public final t89 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final t89 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final y89 Q;
    public final v89 a;
    public final v89 b;
    public final v89 c;
    public final ImageReceiver d;
    public m99 e;
    public sp8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public w89(y89 y89Var, Context context) {
        super(context);
        this.Q = y89Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        this.y = true;
        this.H = new t89(this, (byte) 0);
        this.J = 1.0f;
        this.L = new t89(this, (byte) 1);
        this.P = true;
        v89 v89Var = new v89(this, context, (byte) 0);
        this.a = v89Var;
        v89 v89Var2 = new v89(this, context, (byte) 1);
        this.b = v89Var2;
        v89Var.getImageReceiver().M(0);
        v89Var.getImageReceiver().v0 = false;
        v89 v89Var3 = new v89(this, context, (byte) 2);
        this.c = v89Var3;
        addView(v89Var, uxe.e(34, 34, 17));
        addView(v89Var3, uxe.e(34, 34, 17));
        addView(v89Var2, uxe.e(34, 34, 17));
        if (y89Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        v89Var.setLayerNum(Integer.MAX_VALUE);
        v89Var2.setLayerNum(Integer.MAX_VALUE);
        v89Var2.a.M(0);
        ImageReceiver imageReceiver = v89Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        v89Var3.setLayerNum(Integer.MAX_VALUE);
    }

    public final void a() {
        ImageReceiver imageReceiver;
        v89 v89Var = this.b;
        vl vlVar = v89Var.e;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        } else {
            imageReceiver = v89Var.a;
        }
        if (imageReceiver != null && imageReceiver.y() != null) {
            y89 y89Var = this.Q;
            if (y89Var.y0 == null && !this.O && y89Var.H0) {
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
                v89 v89Var = this.b;
                float f4 = this.J;
                if (this.x) {
                    f2 = 0.76f;
                } else {
                    f2 = 1.0f;
                }
                v89Var.setScaleY(f4 * f2);
                v89 v89Var2 = this.b;
                float f5 = this.J;
                if (!this.x) {
                    f3 = 1.0f;
                }
                v89Var2.setScaleX(f5 * f3);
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
            v89 v89Var3 = this.b;
            float f6 = this.J;
            if (this.x) {
                f = 0.76f;
            } else {
                f = 1.0f;
            }
            v89Var3.setScaleY(f6 * f);
            v89 v89Var4 = this.b;
            float f7 = this.J;
            if (!this.x) {
                f3 = 1.0f;
            }
            v89Var4.setScaleX(f7 * f3);
        } else if (!this.n) {
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new w79(this, (byte) 4));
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
        y89 y89Var = this.Q;
        float f3 = 1.0f;
        v89 v89Var = this.b;
        if (z) {
            gl.r(this.H);
            v89 v89Var2 = this.a;
            if (v89Var2.getImageReceiver().y() != null && !v89Var2.getImageReceiver().y().t()) {
                v89Var2.getImageReceiver().y().stop();
                if (y89Var.k0) {
                    v89Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    v89Var2.getImageReceiver().y().I(v89Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            v89Var.setVisibility(4);
            v89Var2.setVisibility(0);
            this.w = false;
            float f4 = this.J;
            if (this.x) {
                f2 = 0.76f;
            } else {
                f2 = 1.0f;
            }
            v89Var.setScaleY(f4 * f2);
            float f5 = this.J;
            if (this.x) {
                f3 = 0.76f;
            }
            v89Var.setScaleX(f5 * f3);
        } else {
            v89Var.animate().cancel();
            if (y89Var.O0) {
                float f6 = this.J;
                if (this.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                v89Var.setScaleY(f6 * f);
                float f7 = this.J;
                if (this.x) {
                    f3 = 0.76f;
                }
                v89Var.setScaleX(f7 * f3);
            } else {
                v89Var.setScaleY(0.0f);
                v89Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, m99 m99Var) {
        boolean z;
        boolean z2;
        int i2;
        y89 y89Var = this.Q;
        ysb ysbVar = y89Var.l0;
        byte b = y89Var.N0;
        f(m99Var, false);
        m99 m99Var2 = this.e;
        if (m99Var2 != null && m99Var2.equals(m99Var)) {
            this.E = i;
            e(m99Var);
            return;
        }
        boolean p = bgc.h(y89Var.K).p();
        if ((b == 3 && !p) || (b == 5 && m99Var.d && !p)) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        v89 v89Var = this.b;
        if (z && this.f == null) {
            sp8 sp8Var = new sp8(1, null, getContext());
            this.f = sp8Var;
            sp8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(v89Var.getImageReceiver());
            addView(this.f, uxe.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        sp8 sp8Var2 = this.f;
        if (sp8Var2 != null) {
            if (this.I) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            sp8Var2.setVisibility(i2);
        }
        c();
        this.e = m99Var;
        if (!m99Var.a && (m99Var.f == null || ((!y89Var.n() && !y89Var.H0) || !mb6.e(8200)))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.r = z2;
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        m99 m99Var3 = this.e;
        boolean z3 = m99Var3.a;
        v89 v89Var2 = this.c;
        v89 v89Var3 = this.a;
        if (!z3 && m99Var3.f == null) {
            v89Var2.getImageReceiver().f();
            v89Var.getImageReceiver().f();
            vl vlVar = new vl(4, y89Var.K, this.e.g);
            vl vlVar2 = new vl(3, y89Var.K, this.e.g);
            if (b != 1 && b != 2 && b != 4) {
                int i3 = ctb.v6;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                aub.x(this, vlVar, i3, ysbVar, mode);
                aub.x(this, vlVar2, i3, ysbVar, mode);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                vlVar.setColorFilter(new PorterDuffColorFilter(-1, mode2));
                vlVar2.setColorFilter(new PorterDuffColorFilter(-1, mode2));
            }
            v89Var2.setAnimatedEmojiDrawable(vlVar);
            v89Var.setAnimatedEmojiDrawable(vlVar2);
            sp8 sp8Var3 = this.f;
            if (sp8Var3 != null) {
                sp8Var3.setAnimatedEmojiDrawable(vlVar2);
            }
        } else {
            e(m99Var);
            v89Var2.setAnimatedEmojiDrawable(null);
            if (v89Var3.getImageReceiver().y() != null) {
                v89Var3.getImageReceiver().y().I(0, false, false);
            }
            sp8 sp8Var4 = this.f;
            if (sp8Var4 != null) {
                sp8Var4.setAnimatedEmojiDrawable(null);
            }
        }
        setFocusable(true);
        boolean z4 = this.r;
        this.s = z4;
        if (!z4) {
            v89Var3.setVisibility(8);
            v89Var.setVisibility(0);
            this.w = true;
        } else {
            this.w = false;
            v89Var3.setVisibility(0);
            v89Var.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = v89Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = v89Var.getLayoutParams();
        int M = gl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = v89Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = v89Var3.getLayoutParams();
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
            m99 m99Var = this.e;
            y89 y89Var = this.Q;
            if (m99Var != null && m99Var.a) {
                paint = y89Var.J0;
            } else {
                paint = y89Var.I0;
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
        m99 m99Var2 = this.e;
        if (m99Var2 != null && m99Var2.a && this.G != null && mb6.e(8200) && mb6.e(131072)) {
            RectF rectF = gl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            r69 y = this.a.getImageReceiver().y();
            w4b w4bVar = this.G;
            if (y != null && (i = y.b0) > 30) {
                f = Utilities.l((i - 30) / 30.0f);
            } else {
                f = 0.0f;
            }
            w4bVar.j = (int) (w4bVar.b.size() * f);
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e(m99 m99Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        v89 v89Var;
        ilb ilbVar;
        ilb ilbVar2;
        ilb ilbVar3;
        ?? r14;
        ilb ilbVar4;
        TLRPC.Document document;
        ilb ilbVar5;
        int i;
        y89 y89Var = this.Q;
        byte b = y89Var.N0;
        v89 v89Var2 = this.a;
        v89 v89Var3 = this.b;
        if (m99Var != null && m99Var.a) {
            v89Var2.getImageReceiver().g0(new r69(2131624214, gl.M(30.0f), gl.M(30.0f)));
            v89Var3.getImageReceiver().g0(getContext().getResources().getDrawable(2131232777));
            if (this.G == null) {
                if (vja.o() == 2) {
                    i = 45;
                } else {
                    i = 18;
                }
                this.G = new w4b(1, i);
            }
        } else if (b == 4 && m99Var != null && m99Var.f != null) {
            v89Var2.getImageReceiver().g0(zw3.g(m99Var.f));
            v89Var3.getImageReceiver().g0(zw3.g(m99Var.f));
        } else {
            m99 m99Var2 = this.e;
            if (m99Var2.b) {
                fg7 s1 = fg7.s1(y89Var.K);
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
                ilb f = sq3.f(document, ctb.m6, 0.2f, null);
                ImageReceiver imageReceiver = v89Var3.getImageReceiver();
                jq5 b2 = jq5.b(document);
                if (this.r) {
                    ilbVar5 = null;
                } else {
                    ilbVar5 = f;
                }
                imageReceiver.Z(b2, "60_60_firstframe", null, null, ilbVar5, 0L, "tgs", this.e, 0);
            } else if (m99Var2.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) ov6.d0(y89Var.K).r.get(this.e.f);
                if (tL_availableReaction2 != null) {
                    ilb f2 = sq3.f(tL_availableReaction2.activate_animation, ctb.m6, 0.2f, null);
                    if (mb6.e(8200) && b != 4) {
                        ilbVar = f2;
                        v89Var = v89Var2;
                        r14 = 0;
                        tL_availableReaction = tL_availableReaction2;
                        v89Var2.getImageReceiver().Z(jq5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, ilbVar, 0L, "tgs", m99Var, 0);
                        ImageReceiver imageReceiver2 = v89Var3.getImageReceiver();
                        jq5 b3 = jq5.b(tL_availableReaction.select_animation);
                        if (this.r) {
                            ilbVar4 = null;
                        } else {
                            ilbVar4 = ilbVar;
                        }
                        imageReceiver2.Z(b3, "60_60_pcache", null, null, ilbVar4, 0L, "tgs", this.e, 0);
                    } else {
                        tL_availableReaction = tL_availableReaction2;
                        v89Var = v89Var2;
                        boolean z = false;
                        ilbVar = f2;
                        if (vja.o() > 0 && b != 4) {
                            v89Var.getImageReceiver().Z(jq5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, ilbVar, 0L, "tgs", m99Var, 0);
                            ImageReceiver imageReceiver3 = v89Var3.getImageReceiver();
                            jq5 b4 = jq5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                ilbVar3 = null;
                            } else {
                                ilbVar3 = ilbVar;
                            }
                            imageReceiver3.Z(b4, "60_60_firstframe", null, null, ilbVar3, 0L, "tgs", this.e, 0);
                            r14 = z;
                        } else {
                            ImageReceiver imageReceiver4 = v89Var3.getImageReceiver();
                            jq5 b5 = jq5.b(tL_availableReaction.select_animation);
                            if (this.r) {
                                ilbVar2 = null;
                            } else {
                                ilbVar2 = ilbVar;
                            }
                            imageReceiver4.Z(b5, "60_60_firstframe", null, null, ilbVar2, 0L, "tgs", this.e, 0);
                            r14 = z;
                        }
                    }
                    if (v89Var.getImageReceiver().y() != null) {
                        v89Var.getImageReceiver().y().I(r14, r14, true);
                    }
                    this.c.getImageReceiver().Z(jq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, ilbVar, 0L, "tgs", m99Var, 0);
                    ImageReceiver imageReceiver5 = this.d;
                    imageReceiver5.v0 = r14;
                    ov6.d0(y89Var.K);
                    ov6.o1(imageReceiver5, jq5.b(tL_availableReaction.around_animation), i99.a());
                }
                sp8 sp8Var = this.f;
                if (sp8Var != null) {
                    sp8Var.setImageReceiver(v89Var3.getImageReceiver());
                }
            }
        }
    }

    public final void f(m99 m99Var, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(m99Var);
        this.x = contains;
        if (contains != z2) {
            v89 v89Var = this.b;
            v89 v89Var2 = this.a;
            float f7 = 1.0f;
            if (!z) {
                float f8 = this.J;
                if (contains) {
                    f4 = 0.76f;
                } else {
                    f4 = 1.0f;
                }
                v89Var.setScaleX(f8 * f4);
                float f9 = this.J;
                if (this.x) {
                    f5 = 0.76f;
                } else {
                    f5 = 1.0f;
                }
                v89Var.setScaleY(f9 * f5);
                float f10 = this.J;
                if (this.x) {
                    f6 = 0.76f;
                } else {
                    f6 = 1.0f;
                }
                v89Var2.setScaleX(f10 * f6);
                float f11 = this.J;
                if (this.x) {
                    f7 = 0.76f;
                }
                v89Var2.setScaleY(f11 * f7);
            } else {
                ViewPropertyAnimator animate = v89Var.animate();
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
                ViewPropertyAnimator animate2 = v89Var2.animate();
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
        m99 m99Var = this.e;
        if (m99Var != null) {
            String str = m99Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
                return;
            }
            accessibilityNodeInfo.setText(ve6.M0(2131754886, null));
            accessibilityNodeInfo.setEnabled(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        byte b;
        x89 x89Var;
        if (this.P) {
            y89 y89Var = this.Q;
            if (y89Var.R == null) {
                int action = motionEvent.getAction();
                t89 t89Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = y89Var.N0) != 3 && b != 4 && b != 5 && ((x89Var = y89Var.h0) == null || x89Var.k())) {
                        gl.e3(t89Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((y89Var.m0 == null || y89Var.o0 > 0.8f) && y89Var.h0 != null)) {
                    y89Var.s0 = true;
                    if (System.currentTimeMillis() - y89Var.t0 > 300) {
                        y89Var.t0 = System.currentTimeMillis();
                        x89 x89Var2 = y89Var.h0;
                        m99 m99Var = this.e;
                        if (y89Var.o0 > 0.8f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        x89Var2.j(this, m99Var, z, false);
                    }
                }
                if (!y89Var.s0 && y89Var.m0 != null) {
                    y89Var.p0 = 0.0f;
                    float f = y89Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    y89Var.R = ofFloat;
                    ofFloat.addUpdateListener(new n89(y89Var, f));
                    y89Var.R.addListener(new x08(y89Var, (byte) 2));
                    y89Var.R.setDuration(150L);
                    y89Var.R.setInterpolator(q53.f);
                    y89Var.R.start();
                }
                gl.r(t89Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
