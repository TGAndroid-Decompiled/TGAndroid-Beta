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
public class xna extends FrameLayout implements ov7 {
    public final ayb E;
    public final gn F;
    public boolean G;
    public final gn H;
    public long I;
    public vt8 J;
    public Drawable K;
    public final Paint L;
    public long M;
    public vub N;
    public final mf0 a;
    public final fa9 b;
    public final wva c;
    public final yi2 d;
    public final vna e;
    public wna f;
    public TLRPC.User h;
    public final byte n;
    public float r;
    public long s;
    public long w;
    public boolean x;
    public final int y;

    public xna(int i, ayb aybVar, Context context) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        this.y = glc.t0;
        f73 f73Var = f73.h;
        this.F = new gn(this, 0L, 350L, f73Var);
        this.H = new gn(this, 0L, 350L, f73Var);
        this.L = new Paint();
        this.E = aybVar;
        this.e = new vna(this, aybVar, (byte) 0);
        setWillNotDraw(false);
        this.n = i;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(28.0f));
        if (i == 2) {
            addView(mf0Var, j3f.d(48, 48.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        } else {
            addView(mf0Var, j3f.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        }
        fa9 fa9Var = new fa9(context, (byte) 2);
        this.b = fa9Var;
        sv7.i(fa9Var);
        if (this.G) {
            i2 = eyb.w6;
        } else {
            i2 = eyb.d5;
        }
        gzb.X(fa9Var, i2, aybVar);
        fa9Var.setTextSize(1, 12.0f);
        fa9Var.setMaxLines(2);
        fa9Var.setGravity(49);
        fa9Var.setLines(2);
        fa9Var.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 2) {
            f = 58.0f;
        } else {
            f = 66.0f;
        }
        addView(fa9Var, j3f.d(-1, -2.0f, 51, 6.0f, f, 6.0f, 0.0f));
        wva wvaVar = new wva(context);
        this.c = wvaVar;
        gzb.W(wvaVar, eyb.d5, aybVar);
        wvaVar.setTextSize(12);
        wvaVar.setMaxLines(2);
        wvaVar.setGravity(49);
        wvaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        if (i == 2) {
            f2 = 58.0f;
        } else {
            f2 = 66.0f;
        }
        addView(wvaVar, j3f.d(-1, -2.0f, 51, 6.0f, f2, 6.0f, 0.0f));
        yi2 yi2Var = new yi2(21, aybVar, context);
        this.d = yi2Var;
        yi2Var.b(eyb.v5, eyb.b5, eyb.w5);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(4);
        yi2Var.setProgressDelegate(new un9(this, (byte) 28));
        if (i == 2) {
            f3 = -40.0f;
        } else {
            f3 = 42.0f;
        }
        addView(yi2Var, j3f.d(24, 24.0f, 49, 19.0f, f3, 0.0f, 0.0f));
        int i3 = eyb.c6;
        Drawable V = eyb.V(eyb.u0(i3, aybVar), bm.M(2.0f), bm.M(2.0f));
        czb M = gzb.M(i3);
        setBackground(V);
        gzb.j(this, V, null, M, aybVar);
    }

    public String a() {
        return ii6.M0(2131750439, null);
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
        vna vnaVar = this.e;
        vnaVar.p = 1.0f;
        int i2 = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
        fa9 fa9Var = this.b;
        mf0 mf0Var = this.a;
        if (i2 == 0) {
            fa9Var.setText(a());
            wna wnaVar = this.f;
            if (wnaVar == null) {
                wna wnaVar2 = new wna(getContext(), mf0Var, true, 2131231622, this.E);
                this.f = wnaVar2;
                wnaVar = wnaVar2;
            }
            mf0Var.n(null, null, wnaVar, null);
        } else {
            boolean D = si3.D(j);
            gn gnVar = this.H;
            gn gnVar2 = this.F;
            int i3 = this.y;
            if (D) {
                this.h = mj7.s1(i3).X1(Long.valueOf(j));
                TL_account.RequirementToContact P2 = mj7.s1(i3).P2(j);
                this.G = P2 instanceof TL_account.requirementToContactPremium;
                this.I = si3.j(P2);
                if (this.G) {
                    i = eyb.w6;
                } else {
                    i = eyb.d5;
                }
                ayb aybVar = this.E;
                gzb.X(fa9Var, i, aybVar);
                gnVar2.a(this.G);
                if (this.I > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                gnVar.a(z2);
                invalidate();
                vnaVar.q(this.h);
                if (this.n != 2) {
                    if (tlc.B(this.h)) {
                        fa9Var.setText(ii6.M0(2131745906, null));
                        vnaVar.f(12);
                        mf0Var.n(null, null, vnaVar, this.h);
                    } else if (tlc.D(this.h)) {
                        fa9Var.setText(ii6.M0(2131745541, null));
                        vnaVar.f(1);
                        mf0Var.n(null, null, vnaVar, this.h);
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
                if (this.h != null && mj7.s1(i3).r2(j)) {
                    w2a w2aVar = new w2a(2);
                    w2aVar.b(eyb.u0(eyb.d9, aybVar));
                    ip2 ip2Var = new ip2(2, w2aVar);
                    ip2Var.d = false;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) "  ");
                    spannableStringBuilder2.setSpan(ip2Var, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder = spannableStringBuilder2;
                }
                fa9Var.setText(spannableStringBuilder);
                mf0Var.g(this.h, vnaVar);
                mf0Var.setRoundRadius(bm.M(28.0f));
            } else {
                this.h = null;
                this.G = false;
                gnVar2.e(true, 0.0f);
                this.I = mj7.s1(i3).M1(j);
                gnVar.getClass();
                gnVar.e(true, 0.0f);
                TLRPC.Chat M0 = mj7.s1(i3).M0(Long.valueOf(-j));
                if (spannableStringBuilder != null) {
                    fa9Var.setText(spannableStringBuilder);
                } else if (M0 != null) {
                    if (M0.monoforum) {
                        fa9Var.setText(ps4.i(i3, M0, false));
                    } else {
                        fa9Var.setText(M0.title);
                    }
                } else {
                    fa9Var.setText("");
                }
                if (bf2.p0(M0)) {
                    ps4.n(i3, M0, vnaVar, mf0Var);
                } else {
                    vnaVar.p(M0);
                    mf0Var.g(M0, vnaVar);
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
        wva wvaVar = this.c;
        nza nzaVar = (nza) wvaVar.getTag(2131296665);
        if (nzaVar != null) {
            nzaVar.d();
        }
        if (z3) {
            if (z) {
                wvaVar.l(mj7.s1(this.y).A1(si3.n(tL_forumTopic.from_id), false), false);
            } else {
                wvaVar.l(ps4.j(tL_forumTopic, wvaVar.getTextPaint(), null), false);
            }
            wvaVar.requestLayout();
        }
        float f2 = 0.0f;
        if (z2) {
            if (z3) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            nza nzaVar2 = new nza(new vo4(f));
            if (z3) {
                f2 = 1000.0f;
            }
            oza ozaVar = new oza(f2);
            ozaVar.b(1500.0f);
            ozaVar.a(1.0f);
            nzaVar2.m = ozaVar;
            nzaVar2.b(new p20(this, (byte) 16));
            nzaVar2.a(new qx0(this, (byte) 13));
            wvaVar.setTag(2131296665, nzaVar2);
            nzaVar2.h();
        } else {
            fa9 fa9Var = this.b;
            if (z3) {
                wvaVar.setAlpha(1.0f);
                fa9Var.setAlpha(0.0f);
                wvaVar.setTranslationX(0.0f);
                fa9Var.setTranslationX(bm.M(10.0f));
            } else {
                wvaVar.setAlpha(0.0f);
                fa9Var.setAlpha(1.0f);
                wvaVar.setTranslationX(-bm.M(10.0f));
                fa9Var.setTranslationX(0.0f);
            }
        }
        this.x = z3;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TL_account.RequirementToContact requirementToContact;
        long j;
        int i3;
        if (i == sv7.l3) {
            TLRPC.User user = this.h;
            int i4 = this.y;
            if (user != null) {
                requirementToContact = mj7.s1(i4).P2(this.h.id);
            } else {
                requirementToContact = null;
            }
            if (this.w < 0) {
                j = mj7.s1(i4).M1(this.w);
            } else {
                j = si3.j(requirementToContact);
            }
            boolean z = requirementToContact instanceof TL_account.requirementToContactPremium;
            if (this.G != z || this.I != j) {
                this.G = z;
                this.I = j;
                if (z) {
                    i3 = eyb.w6;
                } else {
                    i3 = eyb.d5;
                }
                gzb.X(this.b, i3, this.E);
                invalidate();
            }
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r27, android.view.View r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xna.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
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
        sv7.f(this.y).b(this, sv7.l3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.y).n(this, sv7.l3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        mf0 mf0Var = this.a;
        int measuredWidth = (mf0Var.getMeasuredWidth() / 2) + mf0Var.getLeft();
        int measuredHeight = (mf0Var.getMeasuredHeight() / 2) + mf0Var.getTop();
        eyb.l0.setColor(eyb.u0(eyb.v5, this.E));
        eyb.l0.setAlpha((int) (this.d.getProgress() * 255.0f));
        if (this.n == 2) {
            f = 24.0f;
        } else {
            f = 28.0f;
        }
        int M = bm.M(f);
        RectF rectF = bm.P;
        rectF.set(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
        canvas.drawRoundRect(rectF, mf0Var.getRoundRadius()[0], mf0Var.getRoundRadius()[0], eyb.l0);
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
