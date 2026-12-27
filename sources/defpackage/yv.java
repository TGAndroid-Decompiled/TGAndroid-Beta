package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;
public final class yv extends View implements ax3, ppd {
    public int H;
    public int I;
    public int J;
    public int K;
    public byte L;
    public boolean M;
    public final int N;
    public TL_iv.pageBlockAudio O;
    public TLRPC.Document P;
    public vh7 Q;
    public final zu5 a;
    public final bz b;
    public yx c;
    public yx d;
    public final RadialProgress2 e;
    public final sga f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public yx x;
    public StaticLayout y;

    public yv(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.r = an.M(58.0f);
        this.a = zu5Var;
        this.b = bzVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(an.M(24.0f));
        this.N = cx3.q(((o) zu5Var).b0).k();
        sga sgaVar = new sga(this);
        this.f = sgaVar;
        sgaVar.h = new l0(this, (byte) 21);
    }

    private int getIconForCurrentState() {
        byte b = this.L;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b == 3) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void F(boolean z) {
        a(true);
    }

    @Override
    public final void S(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).b0;
        String t = hk4.t(null, this.P);
        hk4.I(i);
        boolean exists = hk4.M(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            cx3.q(i).v(this);
            boolean H = MediaController.x().H(this.Q);
            if (H && (!H || !MediaController.x().G())) {
                this.L = (byte) 1;
            } else {
                this.L = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            cx3.q(i).a(t, null, this);
            if (!hk4.I(i).V(t)) {
                this.L = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.L = (byte) 3;
                Float s = nz5.z().s(t);
                if (s != null) {
                    radialProgress2.n(z, s.floatValue());
                } else {
                    radialProgress2.n(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        b();
    }

    public final void b() {
        vh7 vh7Var;
        int i;
        if (this.P != null && (vh7Var = this.Q) != null) {
            sga sgaVar = this.f;
            if (!sgaVar.e) {
                sgaVar.g(vh7Var.b0);
            }
            if (MediaController.x().H(this.Q)) {
                i = this.Q.i0;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 < this.P.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = this.P.attributes.get(i2);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            i = (int) documentAttribute.duration;
                            break;
                        }
                        i2++;
                    } else {
                        i = 0;
                        break;
                    }
                }
            }
            String h0 = an.h0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(h0)) {
                this.w = h0;
                TextPaint textPaint = o.j1;
                textPaint.setTextSize(an.M(16.0f));
                this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = o.j1;
            ((o) this.a).getClass();
            textPaint2.setColor(ord.v0(null, ord.A6, false));
            invalidate();
        }
    }

    @Override
    public final void g(ArrayList arrayList) {
        yx yxVar = this.x;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        yx yxVar2 = this.c;
        if (yxVar2 != null) {
            arrayList.add(yxVar2);
        }
        yx yxVar3 = this.d;
        if (yxVar3 != null) {
            arrayList.add(yxVar3);
        }
    }

    public vh7 getMessageObject() {
        return this.Q;
    }

    @Override
    public int getObserverTag() {
        return this.N;
    }

    @Override
    public final void i(long j, long j2) {
        this.e.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.L != 3) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        yx yxVar = this.x;
        if (yxVar != null) {
            yxVar.k(this);
        }
        yx yxVar2 = this.c;
        if (yxVar2 != null) {
            yxVar2.k(this);
        }
        yx yxVar3 = this.d;
        if (yxVar3 != null) {
            yxVar3.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cx3.q(((o) this.a).b0).v(this);
        yx yxVar = this.x;
        if (yxVar != null) {
            yxVar.h(this);
        }
        yx yxVar2 = this.c;
        if (yxVar2 != null) {
            yxVar2.h(this);
        }
        yx yxVar3 = this.d;
        if (yxVar3 != null) {
            yxVar3.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.O == null) {
            return;
        }
        int i = ord.Te;
        int i2 = ord.Ue;
        int i3 = ord.fd;
        int i4 = ord.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = ord.me;
        zu5 zu5Var = this.a;
        ((o) zu5Var).getClass();
        radialProgress2.d = ord.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.H, this.I);
        int i6 = ord.fe;
        ((o) zu5Var).getClass();
        int t0 = ord.t0(i6);
        int i7 = ord.ge;
        ((o) zu5Var).getClass();
        int t02 = ord.t0(i7);
        int i8 = ord.ie;
        ((o) zu5Var).getClass();
        int t03 = ord.t0(i8);
        ((o) zu5Var).getClass();
        int t04 = ord.t0(i8);
        int i9 = ord.he;
        ((o) zu5Var).getClass();
        int t05 = ord.t0(i9);
        sga sgaVar = this.f;
        sgaVar.f(t0, t02, t03, t04, t05);
        sgaVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(an.M(54.0f) + this.J, an.M(6.0f) + this.I);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = an.M(54.0f) + this.J;
            this.x.w = this.I - an.M(16.0f);
            yx yxVar = this.x;
            canvas.translate(yxVar.s, yxVar.w);
            o.s(zu5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        yx yxVar2 = this.c;
        int i11 = this.r;
        if (yxVar2 != null) {
            canvas.save();
            yx yxVar3 = this.c;
            int i12 = this.n;
            yxVar3.s = i12;
            yxVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(zu5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            yx yxVar4 = this.d;
            int i13 = this.n;
            yxVar4.s = i13;
            int i14 = this.s;
            yxVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            o.s(zu5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, zu5Var, this.O, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(qo6.M0(2131754869, null));
        if (this.x != null) {
            sb.append(", ");
            sb.append(this.x.d.getText());
        }
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        Layout.Alignment alignment;
        SpannableStringBuilder spannableStringBuilder;
        int size = View.MeasureSpec.getSize(i);
        int M2 = an.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.O;
        if (pageblockaudio != null) {
            int i4 = pageblockaudio.level;
            if (i4 > 0) {
                M = an.M(18.0f) + an.M(i4 * 14);
                this.n = M;
            } else {
                M = an.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - an.M(18.0f);
            int M4 = an.M(44.0f);
            this.J = an.M(16.0f);
            int M5 = an.M(5.0f);
            this.K = M5;
            int i5 = this.J;
            this.e.o(i5, M5, i5 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.O;
            yx m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + an.M(8.0f);
                this.s = height;
                M2 = de9.v(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.O;
            TL_iv.RichText richText = pageblockaudio3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.K) {
                alignment = xjb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            yx n = o.n(this.a, this, null, richText, M3, i6, pageblockaudio3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + an.M(4.0f);
            }
            if (!this.h && this.O.level <= 0) {
                i3 += an.M(8.0f);
            }
            String A1 = this.Q.A1(false);
            String C1 = this.Q.C1(false);
            int v = de9.v(50.0f, this.J, M4);
            this.H = v;
            int M6 = (size - v) - an.M(18.0f);
            if (TextUtils.isEmpty(C1) && TextUtils.isEmpty(A1)) {
                this.x = null;
                this.I = ((M4 - an.M(30.0f)) / 2) + this.K;
            } else {
                if (!TextUtils.isEmpty(C1) && !TextUtils.isEmpty(A1)) {
                    spannableStringBuilder = new SpannableStringBuilder(kl4.r(A1, " - ", C1));
                } else if (!TextUtils.isEmpty(C1)) {
                    spannableStringBuilder = new SpannableStringBuilder(C1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(A1);
                }
                if (!TextUtils.isEmpty(A1)) {
                    spannableStringBuilder.setSpan(new ice(an.o()), 0, A1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, ord.I2, M6, TextUtils.TruncateAt.END);
                yx yxVar = new yx(this.a);
                this.x = yxVar;
                yxVar.d = new StaticLayout(ellipsize, o.j1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.O;
                this.I = an.M(11.0f) + ((M4 - an.M(30.0f)) / 2) + this.K;
            }
            this.f.h(M6, an.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void n(long j, long j2) {
    }
}
