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
public class zna extends FrameLayout implements qv7 {
    public final cyb E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public xt8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public xub N;
    public final mf0 a;
    public final ha9 b;
    public final yva c;
    public final yi2 d;
    public final xna e;
    public yna f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public zna(int i, cyb cybVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = ilc.t0;
        f73 f73Var = f73.h;
        this.F = new gn(this, 0L, 350L, f73Var);
        this.H = new gn(this, 0L, 350L, f73Var);
        this.L = new Paint();
        this.E = cybVar;
        this.e = new xna(this, cybVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        if (i == 2) {
            addView(mf0Var, l3f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(mf0Var, l3f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        ha9 ha9Var = new ha9(context, (byte) 2);
        this.b = ha9Var;
        uv7.i(ha9Var);
        if (this.G) {
            i2 = gyb.w6;
        } else {
            i2 = gyb.d5;
        }
        izb.X(ha9Var, i2, cybVar);
        ha9Var.setTextSize(1, 12.0f);
        ha9Var.setMaxLines(2);
        ha9Var.setGravity(49);
        ha9Var.setLines(2);
        ha9Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(ha9Var, l3f.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        yva yvaVar = new yva(context);
        this.c = yvaVar;
        izb.W(yvaVar, gyb.d5, cybVar);
        yvaVar.setTextSize(12);
        yvaVar.setMaxLines(2);
        yvaVar.setGravity(49);
        yvaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(yvaVar, l3f.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        yi2 yi2Var = new yi2(21, cybVar, context);
        this.d = yi2Var;
        yi2Var.b(gyb.v5, gyb.b5, gyb.w5);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(4);
        yi2Var.setProgressDelegate(new wn9(this, (byte) 28));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(yi2Var, l3f.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = gyb.c6;
        Drawable V = gyb.V(gyb.u0(i3, cybVar), bm.M(2.0f), bm.M(2.0f));
        ezb M = izb.M(i3);
        setBackground(V);
        izb.j(this, V, null, M, cybVar);
    }

    public String a() {
        return ki6.M0(2131750439, null);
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
        xna xnaVar = this.e;
        xnaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        ha9 ha9Var = this.b;
        mf0 mf0Var = this.a;
        if (i2 == 0) {
            ha9Var.setText(a());
            yna ynaVar = this.f;
            if (ynaVar == null) {
                yna ynaVar2 = new yna(getContext(), mf0Var, true, 2131231622, this.E);
                this.f = ynaVar2;
                ynaVar = ynaVar2;
            }
            mf0Var.n(null, null, ynaVar, null);
        } else {
            boolean D = si3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = oj7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = oj7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = si3.j(P2);
                if (this.G) {
                    i = gyb.w6;
                } else {
                    i = gyb.d5;
                }
                cyb cybVar = this.E;
                izb.X(ha9Var, i, cybVar);
                gnVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gnVar.a(z2);
                invalidate();
                xnaVar.q(this.h);
                if (this.n != 2) {
                    if (wlc.B(this.h)) {
                        ha9Var.setText(ki6.M0(2131745906, null));
                        xnaVar.f(12);
                        mf0Var.n(null, null, xnaVar, this.h);
                    } else if (wlc.D(this.h)) {
                        ha9Var.setText(ki6.M0(2131745541, null));
                        xnaVar.f(1);
                        mf0Var.n(null, null, xnaVar, this.h);
                    }
                    mf0Var.setRoundRadius(bm.M(28.0f));
                }
                if (spannableStringBuilder == null) {
                    TLRPC.User user = this.h;
                    if (user == null) {
                        spannableStringBuilder = "";
                    } else {
                        spannableStringBuilder = by2.m(0, user.first_name, user.last_name);
                    }
                }
                if (this.h != null && oj7.s1(i3).r2(j)) {
                    y2a y2aVar = new y2a(2);
                    y2aVar.b(gyb.u0(gyb.d9, cybVar));
                    ip2 ip2Var = new ip2(2, y2aVar);
                    ip2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(ip2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                ha9Var.setText(spannableStringBuilder);
                mf0Var.g(this.h, xnaVar);
                mf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.e(true, 0.0f);
                this.I = oj7.s1(i3).M1(j);
                gnVar.getClass();
                gnVar.e(true, 0.0f);
                TLRPC.Chat M0 = oj7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    ha9Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        ha9Var.setText(ps4.i(i3, M0, false));
                    } else {
                        ha9Var.setText(M0.title);
                    }
                } else {
                    ha9Var.setText("");
                }
                if (bf2.p0(M0)) {
                    ps4.n(i3, M0, xnaVar, mf0Var);
                } else {
                    xnaVar.p(M0);
                    mf0Var.g(M0, xnaVar);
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
        yva yvaVar = this.c;
        pza pzaVar = (pza) yvaVar.getTag(2131296665);
        if (pzaVar != null) {
            pzaVar.d();
        }
        if (z3) {
            if (z) {
                yvaVar.l(oj7.s1(this.y).A1(si3.n(tL_forumTopic.from_id), false), false);
            } else {
                yvaVar.l(ps4.j(tL_forumTopic, yvaVar.getTextPaint(), null), false);
            }
            yvaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            pza pzaVar2 = new pza(new vo4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            qza qzaVar = new qza(f2);
            qzaVar.b(1500.0f);
            qzaVar.a(1.0f);
            pzaVar2.m = qzaVar;
            pzaVar2.b(new p20(this, (byte) 16));
            pzaVar2.a(new qx0(this, (byte) 13));
            yvaVar.setTag(2131296665, pzaVar2);
            pzaVar2.h();
        } else {
            ha9 ha9Var = this.b;
            if (z3) {
                yvaVar.setAlpha(1.0f);
                ha9Var.setAlpha(0.0f);
                yvaVar.setTranslationX(0.0f);
                ha9Var.setTranslationX(bm.M(10.0f));
            } else {
                yvaVar.setAlpha(0.0f);
                ha9Var.setAlpha(1.0f);
                yvaVar.setTranslationX(-bm.M(10.0f));
                ha9Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == uv7.l3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = oj7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = oj7.s1(i4).M1(this.w);
            } else {
                j = si3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = gyb.w6;
                } else {
                    i3 = gyb.d5;
                }
                izb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zna.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
        uv7.f(this.y).b(this, uv7.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.y).n(this, uv7.l3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        mf0 mf0Var = this.a;
        int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        gyb.l0.setColor(gyb.u0(gyb.v5, this.E));
        gyb.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = bm.M(f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, mf0Var.getRoundRadius()[0], mf0Var.getRoundRadius()[0], gyb.l0);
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
