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
public final class yu extends View implements mt3, pyb {
    public int E;
    public int F;
    public int G;
    public int H;
    public byte I;
    public boolean J;
    public final int K;
    public TL_iv.pageBlockAudio L;
    public TLRPC.Document M;
    public fc7 N;
    public final up5 a;
    public final ay b;
    public yw c;
    public yw d;
    public final RadialProgress2 e;
    public final n9a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public yw x;
    public StaticLayout y;

    public yu(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.r = bm.M(58.0f);
        this.a = up5Var;
        this.b = ayVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        this.K = ot3.q(((o) up5Var).Y).k();
        n9a n9aVar = new n9a(this);
        this.f = n9aVar;
        n9aVar.h = new m0(this, (byte) 19);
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
    public final void N(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).Y;
        String t = uf4.t(null, this.M);
        uf4.I(i);
        boolean exists = uf4.M(this.M, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            ot3.q(i).v(this);
            boolean H = MediaController.y().H(this.N);
            if (H && (!H || !MediaController.y().G())) {
                this.I = (byte) 1;
            } else {
                this.I = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ot3.q(i).a(t, null, this);
            if (!uf4.I(i).V(t)) {
                this.I = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.I = (byte) 3;
                Float s = fu5.z().s(t);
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
        fc7 fc7Var;
        int i;
        if (this.M != null && (fc7Var = this.N) != null) {
            n9a n9aVar = this.f;
            if (!n9aVar.e) {
                n9aVar.g(fc7Var.b0);
            }
            if (MediaController.y().H(this.N)) {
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
            String h0 = bm.h0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(h0)) {
                this.w = h0;
                TextPaint textPaint = o.g1;
                textPaint.setTextSize(bm.M(16.0f));
                this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = o.g1;
            ((o) this.a).getClass();
            textPaint2.setColor(p0c.v0(null, p0c.A6, false));
            invalidate();
        }
    }

    public fc7 getMessageObject() {
        return this.N;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public final void h(long j, long j2) {
        this.e.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.I != 3) {
            a(true);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.x;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.c;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
        yw ywVar3 = this.d;
        if (ywVar3 != null) {
            arrayList.add(ywVar3);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        yw ywVar = this.x;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.c;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
        yw ywVar3 = this.d;
        if (ywVar3 != null) {
            ywVar3.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ot3.q(((o) this.a).Y).v(this);
        yw ywVar = this.x;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.c;
        if (ywVar2 != null) {
            ywVar2.h(this);
        }
        yw ywVar3 = this.d;
        if (ywVar3 != null) {
            ywVar3.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int i = p0c.Te;
        int i2 = p0c.Ue;
        int i3 = p0c.fd;
        int i4 = p0c.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = p0c.me;
        up5 up5Var = this.a;
        ((o) up5Var).getClass();
        radialProgress2.d = p0c.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.E, this.F);
        int i6 = p0c.fe;
        ((o) up5Var).getClass();
        int t0 = p0c.t0(i6);
        int i7 = p0c.ge;
        ((o) up5Var).getClass();
        int t02 = p0c.t0(i7);
        int i8 = p0c.ie;
        ((o) up5Var).getClass();
        int t03 = p0c.t0(i8);
        ((o) up5Var).getClass();
        int t04 = p0c.t0(i8);
        int i9 = p0c.he;
        ((o) up5Var).getClass();
        int t05 = p0c.t0(i9);
        n9a n9aVar = this.f;
        n9aVar.f(t0, t02, t03, t04, t05);
        n9aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(bm.M(54.0f) + this.G, bm.M(6.0f) + this.F);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = bm.M(54.0f) + this.G;
            this.x.w = this.F - bm.M(16.0f);
            yw ywVar = this.x;
            canvas.translate(ywVar.s, ywVar.w);
            o.s(up5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        yw ywVar2 = this.c;
        int i11 = this.r;
        if (ywVar2 != null) {
            canvas.save();
            yw ywVar3 = this.c;
            int i12 = this.n;
            ywVar3.s = i12;
            ywVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(up5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            yw ywVar4 = this.d;
            int i13 = this.n;
            ywVar4.s = i13;
            int i14 = this.s;
            ywVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            o.s(up5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, up5Var, this.L, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(wi6.M0(2131754869, null));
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
        int M2 = bm.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.L;
        if (pageblockaudio != null) {
            int i4 = pageblockaudio.level;
            if (i4 > 0) {
                M = bm.M(18.0f) + bm.M(i4 * 14);
                this.n = M;
            } else {
                M = bm.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - bm.M(18.0f);
            int M4 = bm.M(44.0f);
            this.G = bm.M(16.0f);
            int M5 = bm.M(5.0f);
            this.H = M5;
            int i5 = this.G;
            this.e.o(i5, M5, i5 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.L;
            yw m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + bm.M(8.0f);
                this.s = height;
                M2 = nu9.w(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.L;
            TL_iv.RichText richText = pageblockaudio3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.H) {
                alignment = gcb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            yw n = o.n(this.a, this, null, richText, M3, i6, pageblockaudio3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + bm.M(4.0f);
            }
            if (!this.h && this.L.level <= 0) {
                i3 += bm.M(8.0f);
            }
            String A1 = this.N.A1(false);
            String C1 = this.N.C1(false);
            int w = nu9.w(50.0f, this.G, M4);
            this.E = w;
            int M6 = (size - w) - bm.M(18.0f);
            if (TextUtils.isEmpty(C1) && TextUtils.isEmpty(A1)) {
                this.x = null;
                this.F = ((M4 - bm.M(30.0f)) / 2) + this.H;
            } else {
                if (!TextUtils.isEmpty(C1) && !TextUtils.isEmpty(A1)) {
                    spannableStringBuilder = new SpannableStringBuilder(ho4.p(A1, " - ", C1));
                } else if (!TextUtils.isEmpty(C1)) {
                    spannableStringBuilder = new SpannableStringBuilder(C1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(A1);
                }
                if (!TextUtils.isEmpty(A1)) {
                    spannableStringBuilder.setSpan(new vkc(bm.o()), 0, A1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, p0c.I2, M6, TextUtils.TruncateAt.END);
                yw ywVar = new yw(this.a);
                this.x = ywVar;
                ywVar.d = new StaticLayout(ellipsize, o.g1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.L;
                this.F = bm.M(11.0f) + ((M4 - bm.M(30.0f)) / 2) + this.H;
            }
            this.f.h(M6, bm.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void m(long j, long j2) {
    }
}
