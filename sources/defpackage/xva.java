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
public class xva extends FrameLayout implements r18 {
    public final f6c H;
    public final hn I;
    public boolean J;
    public final hn K;
    public long L;
    public p09 M;
    public Drawable N;
    public final Paint O;
    public long P;
    public y2c Q;
    public final xf0 a;
    public final ch9 b;
    public final t3b c;
    public final ck2 d;
    public final vva e;
    public wva f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public xva(int i, f6c f6cVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = ztc.w0;
        i83 i83Var = i83.h;
        this.I = new hn(this, 0L, 350L, i83Var);
        this.K = new hn(this, 0L, 350L, i83Var);
        this.O = new Paint();
        this.H = f6cVar;
        this.e = new vva(this, f6cVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(28.0f));
        if (i == 2) {
            addView(xf0Var, zdf.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(xf0Var, zdf.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        ch9 ch9Var = new ch9(context, (byte) 2);
        this.b = ch9Var;
        v18.i(ch9Var);
        if (this.J) {
            i2 = j6c.w6;
        } else {
            i2 = j6c.d5;
        }
        m7c.X(ch9Var, i2, f6cVar);
        ch9Var.setTextSize(1, 12.0f);
        ch9Var.setMaxLines(2);
        ch9Var.setGravity(49);
        ch9Var.setLines(2);
        ch9Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(ch9Var, zdf.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        m7c.W(t3bVar, j6c.d5, f6cVar);
        t3bVar.setTextSize(12);
        t3bVar.setMaxLines(2);
        t3bVar.setGravity(49);
        t3bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(t3bVar, zdf.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.d = ck2Var;
        ck2Var.b(j6c.v5, j6c.b5, j6c.w5);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(4);
        ck2Var.setProgressDelegate(new uva(this, (byte) 0));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(ck2Var, zdf.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = j6c.c6;
        Drawable V = j6c.V(j6c.u0(i3, f6cVar), cm.M(2.0f), cm.M(2.0f));
        i7c M = m7c.M(i3);
        setBackground(V);
        m7c.j(this, V, null, M, f6cVar);
    }

    public String a() {
        return on6.M0(2131750415, null);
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
        vva vvaVar = this.e;
        vvaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        ch9 ch9Var = this.b;
        xf0 xf0Var = this.a;
        if (i2 == 0) {
            ch9Var.setText(a());
            wva wvaVar = this.f;
            if (wvaVar == null) {
                wva wvaVar2 = new wva(getContext(), xf0Var, true, 2131231624, this.H);
                this.f = wvaVar2;
                wvaVar = wvaVar2;
            }
            xf0Var.m(null, null, wvaVar, null);
        } else {
            boolean D = gl3.D(j);
            hn hnVar = this.K;
            hn hnVar2 = this.I;
            int i3 = this.y;
            if (D) {
                this.h = ep7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = ep7.s1(i3).P2(j);
                this.J = P2 instanceof TL_account.requirementToContactPremium;
                this.L = gl3.j(P2);
                if (this.J) {
                    i = j6c.w6;
                } else {
                    i = j6c.d5;
                }
                f6c f6cVar = this.H;
                m7c.X(ch9Var, i, f6cVar);
                hnVar2.a(this.J);
                if (this.L > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hnVar.a(z2);
                invalidate();
                vvaVar.q(this.h);
                if (this.n != 2) {
                    if (muc.B(this.h)) {
                        ch9Var.setText(on6.M0(2131745870, null));
                        vvaVar.f(12);
                        xf0Var.m(null, null, vvaVar, this.h);
                    } else if (muc.D(this.h)) {
                        ch9Var.setText(on6.M0(2131745505, null));
                        vvaVar.f(1);
                        xf0Var.m(null, null, vvaVar, this.h);
                    }
                    xf0Var.setRoundRadius(cm.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = gz2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && ep7.s1(i3).r2(j)) {
                    oaa oaaVar = new oaa(2);
                    oaaVar.b(j6c.u0(j6c.d9, f6cVar));
                    mq2 mq2Var = new mq2(2, oaaVar);
                    mq2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(mq2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                ch9Var.setText(spannableStringBuilder);
                xf0Var.g(this.h, vvaVar);
                xf0Var.setRoundRadius(cm.M(28.0f));
            } else {
                this.h = null;
                this.J = false;
                hnVar2.e(true, 0.0f);
                this.L = ep7.s1(i3).M1(j);
                hnVar.getClass();
                hnVar.e(true, 0.0f);
                TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    ch9Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        ch9Var.setText(lw4.i(i3, M0, false));
                    } else {
                        ch9Var.setText(M0.title);
                    }
                } else {
                    ch9Var.setText("");
                }
                if (dg2.p0(M0)) {
                    lw4.n(i3, M0, vvaVar, xf0Var);
                } else {
                    vvaVar.p(M0);
                    xf0Var.g(M0, vvaVar);
                }
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    M = cm.M(16.0f);
                } else {
                    M = cm.M(28.0f);
                }
                xf0Var.setRoundRadius(M);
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
        t3b t3bVar = this.c;
        j7b j7bVar = (j7b) t3bVar.getTag(2131296665);
        if (j7bVar != null) {
            j7bVar.d();
        }
        if (z3) {
            if (z) {
                t3bVar.l(ep7.s1(this.y).A1(gl3.n(tL_forumTopic.from_id), false), false);
            } else {
                t3bVar.l(lw4.j(tL_forumTopic, t3bVar.getTextPaint(), null), false);
            }
            t3bVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            j7b j7bVar2 = new j7b(new ns4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            k7b k7bVar = new k7b(f2);
            k7bVar.b(1500.0f);
            k7bVar.a(1.0f);
            j7bVar2.m = k7bVar;
            j7bVar2.b(new z20(this, (byte) 16));
            j7bVar2.a(new ey0(this, (byte) 13));
            t3bVar.setTag(2131296665, j7bVar2);
            j7bVar2.h();
        } else {
            ch9 ch9Var = this.b;
            if (z3) {
                t3bVar.setAlpha(1.0f);
                ch9Var.setAlpha(0.0f);
                t3bVar.setTranslationX(0.0f);
                ch9Var.setTranslationX(cm.M(10.0f));
            } else {
                t3bVar.setAlpha(0.0f);
                ch9Var.setAlpha(1.0f);
                t3bVar.setTranslationX(-cm.M(10.0f));
                ch9Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == v18.l3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = ep7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = ep7.s1(i4).M1(this.w);
            } else {
                j = gl3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.J != z || this.L != j) {
                this.J = z;
                this.L = j;
                if (z) {
                    i3 = j6c.w6;
                } else {
                    i3 = j6c.d5;
                }
                m7c.X(this.b, i3, this.H);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xva.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    public long getCurrentDialog() {
        return this.w;
    }

    public xf0 getImageView() {
        return this.a;
    }

    public long getStarsPrice() {
        return this.L;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.y).b(this, v18.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.y).n(this, v18.l3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        xf0 xf0Var = this.a;
        int measuredWidth = (xf0Var.getMeasuredWidth() / 2) + xf0Var.getLeft();
        int measuredHeight = (xf0Var.getMeasuredHeight() / 2) + xf0Var.getTop();
        j6c.l0.setColor(j6c.u0(j6c.v5, this.H));
        j6c.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = cm.M(f);
        RectF rectF = cm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, xf0Var.getRoundRadius()[0], xf0Var.getRoundRadius()[0], j6c.l0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(f), 1073741824));
    }
}
