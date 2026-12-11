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
public final class xu extends View implements ss3, kub {
    public int E;
    public int F;
    public int G;
    public int H;
    public byte I;
    public boolean J;
    public final int K;
    public TL_iv.pageBlockAudio L;
    public TLRPC.Document M;
    public ca7 N;
    public final jo5 a;
    public final zx b;
    public xw c;
    public xw d;
    public final RadialProgress2 e;
    public final i6a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public xw x;
    public StaticLayout y;

    public xu(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.r = am.M(58.0f);
        this.a = jo5Var;
        this.b = zxVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(am.M(24.0f));
        this.K = us3.q(((o) jo5Var).Y).k();
        i6a i6aVar = new i6a(this);
        this.f = i6aVar;
        i6aVar.h = new m0(this, (byte) 19);
    }

    private int getIconForCurrentState() {
        byte b = this.I;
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
    public final void C(boolean z) {
        a(true);
    }

    @Override
    public final void O(String str) {
        this.e.o(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).Y;
        String s = gf4.s(null, this.M);
        gf4.H(i);
        boolean exists = gf4.L(this.M, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            us3.q(i).v(this);
            boolean I = MediaController.y().I(this.N);
            if (I && (!I || !MediaController.y().H())) {
                this.I = (byte) 1;
            } else {
                this.I = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            us3.q(i).a(s, null, this);
            if (!gf4.H(i).U(s)) {
                this.I = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.I = (byte) 3;
                Float s2 = us5.z().s(s);
                if (s2 != null) {
                    radialProgress2.o(z, s2.floatValue());
                } else {
                    radialProgress2.o(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        b();
    }

    public final void b() {
        ca7 ca7Var;
        int i;
        if (this.M != null && (ca7Var = this.N) != null) {
            i6a i6aVar = this.f;
            if (!i6aVar.e) {
                i6aVar.g(ca7Var.b0);
            }
            if (MediaController.y().I(this.N)) {
                i = this.N.i0;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 < this.M.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = this.M.attributes.get(i2);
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
            String h0 = am.h0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(h0)) {
                this.w = h0;
                TextPaint textPaint = o.g1;
                textPaint.setTextSize(am.M(16.0f));
                this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = o.g1;
            ((o) this.a).getClass();
            textPaint2.setColor(jwb.x0(null, jwb.G6, false));
            invalidate();
        }
    }

    public ca7 getMessageObject() {
        return this.N;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public final void h(long j, long j2) {
        this.e.o(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.I != 3) {
            a(true);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        xw xwVar = this.x;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.c;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
        xw xwVar3 = this.d;
        if (xwVar3 != null) {
            arrayList.add(xwVar3);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        xw xwVar = this.x;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.c;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
        xw xwVar3 = this.d;
        if (xwVar3 != null) {
            xwVar3.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        us3.q(((o) this.a).Y).v(this);
        xw xwVar = this.x;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.c;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
        xw xwVar3 = this.d;
        if (xwVar3 != null) {
            xwVar3.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int i = jwb.Ze;
        int i2 = jwb.af;
        int i3 = jwb.ld;
        int i4 = jwb.md;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.g(i, i2, i3, i4);
        int i5 = jwb.se;
        jo5 jo5Var = this.a;
        ((o) jo5Var).getClass();
        radialProgress2.d = jwb.v0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.E, this.F);
        int i6 = jwb.le;
        ((o) jo5Var).getClass();
        int v0 = jwb.v0(i6);
        int i7 = jwb.me;
        ((o) jo5Var).getClass();
        int v02 = jwb.v0(i7);
        int i8 = jwb.oe;
        ((o) jo5Var).getClass();
        int v03 = jwb.v0(i8);
        ((o) jo5Var).getClass();
        int v04 = jwb.v0(i8);
        int i9 = jwb.ne;
        ((o) jo5Var).getClass();
        int v05 = jwb.v0(i9);
        i6a i6aVar = this.f;
        i6aVar.f(v0, v02, v03, v04, v05);
        i6aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(am.M(54.0f) + this.G, am.M(6.0f) + this.F);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = am.M(54.0f) + this.G;
            this.x.w = this.F - am.M(16.0f);
            xw xwVar = this.x;
            canvas.translate(xwVar.s, xwVar.w);
            o.s(jo5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        xw xwVar2 = this.c;
        int i11 = this.r;
        if (xwVar2 != null) {
            canvas.save();
            xw xwVar3 = this.c;
            int i12 = this.n;
            xwVar3.s = i12;
            xwVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(jo5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            xw xwVar4 = this.d;
            int i13 = this.n;
            xwVar4.s = i13;
            int i14 = this.s;
            xwVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            o.s(jo5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, jo5Var, this.L, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(jh6.M0(2131754869, null));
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
        int M2 = am.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.L;
        if (pageblockaudio != null) {
            int i4 = pageblockaudio.level;
            if (i4 > 0) {
                M = am.M(18.0f) + am.M(i4 * 14);
                this.n = M;
            } else {
                M = am.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - am.M(18.0f);
            int M4 = am.M(44.0f);
            this.G = am.M(16.0f);
            int M5 = am.M(5.0f);
            this.H = M5;
            int i5 = this.G;
            this.e.p(i5, M5, i5 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.L;
            xw m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + am.M(8.0f);
                this.s = height;
                M2 = gp9.w(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.L;
            TL_iv.RichText richText = pageblockaudio3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.H) {
                alignment = u8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            xw n = o.n(this.a, this, null, richText, M3, i6, pageblockaudio3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + am.M(4.0f);
            }
            if (!this.h && this.L.level <= 0) {
                i3 += am.M(8.0f);
            }
            String x1 = this.N.x1(false);
            String z1 = this.N.z1(false);
            int w = gp9.w(50.0f, this.G, M4);
            this.E = w;
            int M6 = (size - w) - am.M(18.0f);
            if (TextUtils.isEmpty(z1) && TextUtils.isEmpty(x1)) {
                this.x = null;
                this.F = ((M4 - am.M(30.0f)) / 2) + this.H;
            } else {
                if (!TextUtils.isEmpty(z1) && !TextUtils.isEmpty(x1)) {
                    spannableStringBuilder = new SpannableStringBuilder(ah4.p(x1, " - ", z1));
                } else if (!TextUtils.isEmpty(z1)) {
                    spannableStringBuilder = new SpannableStringBuilder(z1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(x1);
                }
                if (!TextUtils.isEmpty(x1)) {
                    spannableStringBuilder.setSpan(new dgc(am.o()), 0, x1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, jwb.O2, M6, TextUtils.TruncateAt.END);
                xw xwVar = new xw(this.a);
                this.x = xwVar;
                xwVar.d = new StaticLayout(ellipsize, o.g1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.L;
                this.F = am.M(11.0f) + ((M4 - am.M(30.0f)) / 2) + this.H;
            }
            this.f.h(M6, am.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xu.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void m(long j, long j2) {
    }
}
