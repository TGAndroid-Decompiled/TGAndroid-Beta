package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class wpa extends FrameLayout implements tw7 {
    public final k0c E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public ov8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public dxb N;
    public final mf0 a;
    public final cc9 b;
    public final xxa c;
    public final yi2 d;
    public final upa e;
    public vpa f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public wpa(int i, k0c k0cVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = znc.t0;
        a73 a73Var = a73.h;
        this.F = new gn(this, 0L, 350L, a73Var);
        this.H = new gn(this, 0L, 350L, a73Var);
        this.L = new Paint();
        this.E = k0cVar;
        this.e = new upa(this, k0cVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        if (i == 2) {
            addView(mf0Var, o6f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(mf0Var, o6f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        cc9 cc9Var = new cc9(context, (byte) 2);
        this.b = cc9Var;
        xw7.i(cc9Var);
        if (this.G) {
            i2 = p0c.w6;
        } else {
            i2 = p0c.d5;
        }
        r1c.X(cc9Var, i2, k0cVar);
        cc9Var.setTextSize(1, 12.0f);
        cc9Var.setMaxLines(2);
        cc9Var.setGravity(49);
        cc9Var.setLines(2);
        cc9Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(cc9Var, o6f.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        r1c.W(xxaVar, p0c.d5, k0cVar);
        xxaVar.setTextSize(12);
        xxaVar.setMaxLines(2);
        xxaVar.setGravity(49);
        xxaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(xxaVar, o6f.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        yi2 yi2Var = new yi2(21, k0cVar, context);
        this.d = yi2Var;
        yi2Var.b(p0c.v5, p0c.b5, p0c.w5);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(4);
        yi2Var.setProgressDelegate(new eea(this, (byte) 1));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(yi2Var, o6f.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = p0c.c6;
        Drawable W = p0c.W(p0c.u0(i3, k0cVar), bm.M(2.0f), bm.M(2.0f));
        n1c M = r1c.M(i3);
        setBackground(W);
        r1c.j(this, W, null, M, k0cVar);
    }

    public String a() {
        return wi6.M0(2131750402, null);
    }

    public final void b(boolean z, boolean z2) {
        this.d.a(z, z2);
        if (!z) {
            d(null, false, true);
        }
    }

    public final void c(long j, boolean z, CharSequence charSequence) {
        int M;
        int i;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder = charSequence;
        upa upaVar = this.e;
        upaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        cc9 cc9Var = this.b;
        mf0 mf0Var = this.a;
        if (i2 == 0) {
            cc9Var.setText(a());
            vpa vpaVar = this.f;
            if (vpaVar == null) {
                vpa vpaVar2 = new vpa(getContext(), mf0Var, true, 2131231624, this.E);
                this.f = vpaVar2;
                vpaVar = vpaVar2;
            }
            mf0Var.n(null, null, vpaVar, null);
        } else {
            boolean D = qi3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = pk7.u1(i3).Z1(Long.valueOf(j));
                TL_account.RequirementToContact Q2 = pk7.u1(i3).Q2(j);
                this.G = Q2 instanceof TL_account.requirementToContactPremium;
                this.I = qi3.j(Q2);
                if (this.G) {
                    i = p0c.w6;
                } else {
                    i = p0c.d5;
                }
                k0c k0cVar = this.E;
                r1c.X(cc9Var, i, k0cVar);
                gnVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gnVar.a(z2);
                invalidate();
                upaVar.q(this.h);
                if (this.n != 2) {
                    if (moc.B(this.h)) {
                        cc9Var.setText(wi6.M0(2131745856, null));
                        upaVar.f(12);
                        mf0Var.n(null, null, upaVar, this.h);
                    } else if (moc.D(this.h)) {
                        cc9Var.setText(wi6.M0(2131745491, null));
                        upaVar.f(1);
                        mf0Var.n(null, null, upaVar, this.h);
                    }
                    mf0Var.setRoundRadius(bm.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = yx2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && pk7.u1(i3).t2(j)) {
                    s4a s4aVar = new s4a(2);
                    s4aVar.b(p0c.u0(p0c.d9, k0cVar));
                    gp2 gp2Var = new gp2(2, s4aVar);
                    gp2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(gp2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                cc9Var.setText(spannableStringBuilder);
                mf0Var.g(this.h, upaVar);
                mf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.f(true, 0.0f);
                this.I = pk7.u1(i3).O1(j);
                gnVar.getClass();
                gnVar.f(true, 0.0f);
                TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    cc9Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        cc9Var.setText(ps4.i(i3, M0, false));
                    } else {
                        cc9Var.setText(M0.title);
                    }
                } else {
                    cc9Var.setText("");
                }
                if (bf2.p0(M0)) {
                    ps4.n(i3, M0, upaVar, mf0Var);
                } else {
                    upaVar.p(M0);
                    mf0Var.g(M0, upaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = bm.M(16.0f);
                } else {
                    M = bm.M(28.0f);
                }
                mf0Var.setRoundRadius(M);
            }
        }
        this.w = j;
        this.d.a(z, false);
    }

    public final void d(TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2) {
        boolean z3;
        float f;
        boolean z4 = this.x;
        if (tL_forumTopic != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z4 == z3 && z2) {
            return;
        }
        xxa xxaVar = this.c;
        l1b l1bVar = (l1b) xxaVar.getTag(2131296665);
        if (l1bVar != null) {
            l1bVar.d();
        }
        if (z3) {
            if (z) {
                xxaVar.l(pk7.u1(this.y).C1(qi3.n(tL_forumTopic.from_id), false), false);
            } else {
                xxaVar.l(ps4.j(tL_forumTopic, xxaVar.getTextPaint(), null), false);
            }
            xxaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            l1b l1bVar2 = new l1b(new to4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            m1b m1bVar = new m1b(f2);
            m1bVar.b(1500.0f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            l1bVar2.b(new p20(this, (byte) 16));
            l1bVar2.a(new mx0(this, (byte) 13));
            xxaVar.setTag(2131296665, l1bVar2);
            l1bVar2.h();
        } else {
            cc9 cc9Var = this.b;
            if (z3) {
                xxaVar.setAlpha(1.0f);
                cc9Var.setAlpha(0.0f);
                xxaVar.setTranslationX(0.0f);
                cc9Var.setTranslationX(bm.M(10.0f));
            } else {
                xxaVar.setAlpha(0.0f);
                cc9Var.setAlpha(1.0f);
                xxaVar.setTranslationX(-bm.M(10.0f));
                cc9Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == xw7.o3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = pk7.u1(i4).Q2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = pk7.u1(i4).O1(this.w);
            } else {
                j = qi3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = p0c.w6;
                } else {
                    i3 = p0c.d5;
                }
                r1c.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wpa.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public mf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.I;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.y).b(this, xw7.o3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.y).n(this, xw7.o3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        mf0 mf0Var = this.a;
        int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        p0c.l0.setColor(p0c.u0(p0c.v5, this.E));
        p0c.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = bm.M(f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, mf0Var.getRoundRadius()[0], mf0Var.getRoundRadius()[0], p0c.l0);
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        if (this.n == 2) {
            f = 95.0f;
        } else {
            f = 103.0f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }
}
