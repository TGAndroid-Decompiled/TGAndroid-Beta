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
public class wna extends FrameLayout implements nv7 {
    public final yxb E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public ut8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public tub N;
    public final mf0 a;
    public final ea9 b;
    public final vva c;
    public final yi2 d;
    public final una e;
    public vna f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public wna(int i, yxb yxbVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = dlc.t0;
        f73 f73Var = f73.h;
        this.F = new gn(this, 0L, 350L, f73Var);
        this.H = new gn(this, 0L, 350L, f73Var);
        this.L = new Paint();
        this.E = yxbVar;
        this.e = new una(this, yxbVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        if (i == 2) {
            addView(mf0Var, h3f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(mf0Var, h3f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        ea9 ea9Var = new ea9(context, (byte) 2);
        this.b = ea9Var;
        rv7.i(ea9Var);
        if (this.G) {
            i2 = cyb.w6;
        } else {
            i2 = cyb.d5;
        }
        ezb.X(ea9Var, i2, yxbVar);
        ea9Var.setTextSize(1, 12.0f);
        ea9Var.setMaxLines(2);
        ea9Var.setGravity(49);
        ea9Var.setLines(2);
        ea9Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(ea9Var, h3f.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        vva vvaVar = new vva(context);
        this.c = vvaVar;
        ezb.W(vvaVar, cyb.d5, yxbVar);
        vvaVar.setTextSize(12);
        vvaVar.setMaxLines(2);
        vvaVar.setGravity(49);
        vvaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(vvaVar, h3f.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        yi2 yi2Var = new yi2(21, yxbVar, context);
        this.d = yi2Var;
        yi2Var.b(cyb.v5, cyb.b5, cyb.w5);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(4);
        yi2Var.setProgressDelegate(new tn9(this, (byte) 28));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(yi2Var, h3f.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = cyb.c6;
        Drawable V = cyb.V(cyb.u0(i3, yxbVar), bm.M(2.0f), bm.M(2.0f));
        azb M = ezb.M(i3);
        setBackground(V);
        ezb.j(this, V, null, M, yxbVar);
    }

    public String a() {
        return hi6.M0(2131750439, null);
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
        una unaVar = this.e;
        unaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        ea9 ea9Var = this.b;
        mf0 mf0Var = this.a;
        if (i2 == 0) {
            ea9Var.setText(a());
            vna vnaVar = this.f;
            if (vnaVar == null) {
                vna vnaVar2 = new vna(getContext(), mf0Var, true, 2131231622, this.E);
                this.f = vnaVar2;
                vnaVar = vnaVar2;
            }
            mf0Var.n(null, null, vnaVar, null);
        } else {
            boolean D = si3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = lj7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = lj7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = si3.j(P2);
                if (this.G) {
                    i = cyb.w6;
                } else {
                    i = cyb.d5;
                }
                yxb yxbVar = this.E;
                ezb.X(ea9Var, i, yxbVar);
                gnVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gnVar.a(z2);
                invalidate();
                unaVar.q(this.h);
                if (this.n != 2) {
                    if (rlc.B(this.h)) {
                        ea9Var.setText(hi6.M0(2131745906, null));
                        unaVar.f(12);
                        mf0Var.n(null, null, unaVar, this.h);
                    } else if (rlc.D(this.h)) {
                        ea9Var.setText(hi6.M0(2131745541, null));
                        unaVar.f(1);
                        mf0Var.n(null, null, unaVar, this.h);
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
                if (this.h != null && lj7.s1(i3).r2(j)) {
                    v2a v2aVar = new v2a(2);
                    v2aVar.b(cyb.u0(cyb.d9, yxbVar));
                    ip2 ip2Var = new ip2(2, v2aVar);
                    ip2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(ip2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                ea9Var.setText(spannableStringBuilder);
                mf0Var.g(this.h, unaVar);
                mf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.e(true, 0.0f);
                this.I = lj7.s1(i3).M1(j);
                gnVar.getClass();
                gnVar.e(true, 0.0f);
                TLRPC.Chat M0 = lj7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    ea9Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        ea9Var.setText(os4.i(i3, M0, false));
                    } else {
                        ea9Var.setText(M0.title);
                    }
                } else {
                    ea9Var.setText("");
                }
                if (bf2.p0(M0)) {
                    os4.n(i3, M0, unaVar, mf0Var);
                } else {
                    unaVar.p(M0);
                    mf0Var.g(M0, unaVar);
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
        vva vvaVar = this.c;
        mza mzaVar = (mza) vvaVar.getTag(2131296665);
        if (mzaVar != null) {
            mzaVar.d();
        }
        if (z3) {
            if (z) {
                vvaVar.l(lj7.s1(this.y).A1(si3.n(tL_forumTopic.from_id), false), false);
            } else {
                vvaVar.l(os4.j(tL_forumTopic, vvaVar.getTextPaint(), null), false);
            }
            vvaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            mza mzaVar2 = new mza(new uo4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            nza nzaVar = new nza(f2);
            nzaVar.b(1500.0f);
            nzaVar.a(1.0f);
            mzaVar2.m = nzaVar;
            mzaVar2.b(new p20(this, (byte) 16));
            mzaVar2.a(new qx0(this, (byte) 13));
            vvaVar.setTag(2131296665, mzaVar2);
            mzaVar2.h();
        } else {
            ea9 ea9Var = this.b;
            if (z3) {
                vvaVar.setAlpha(1.0f);
                ea9Var.setAlpha(0.0f);
                vvaVar.setTranslationX(0.0f);
                ea9Var.setTranslationX(bm.M(10.0f));
            } else {
                vvaVar.setAlpha(0.0f);
                ea9Var.setAlpha(1.0f);
                vvaVar.setTranslationX(-bm.M(10.0f));
                ea9Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == rv7.l3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = lj7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = lj7.s1(i4).M1(this.w);
            } else {
                j = si3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = cyb.w6;
                } else {
                    i3 = cyb.d5;
                }
                ezb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wna.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
        rv7.f(this.y).b(this, rv7.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.y).n(this, rv7.l3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        mf0 mf0Var = this.a;
        int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        cyb.l0.setColor(cyb.u0(cyb.v5, this.E));
        cyb.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = bm.M(f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, mf0Var.getRoundRadius()[0], mf0Var.getRoundRadius()[0], cyb.l0);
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
