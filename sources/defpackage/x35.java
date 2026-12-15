package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class x35 {
    public TextPaint A;
    public Paint B;
    public Paint C;
    public Paint D;
    public Paint E;
    public RectF F;
    public RectF G;
    public Rect H;
    public Rect I;
    public int[] J;
    public int K;
    public xv9 L;
    public bb7 M;
    public boolean N;
    public SpannableStringBuilder R;
    public int S;
    public int T;
    public dd6 U;
    public ImageReceiver[] a;
    public ad0[] b;
    public final yd2 c;
    public ImageReceiver d;
    public eb9 e;
    public CharSequence[] f;
    public TLRPC.User[] g;
    public float[] h;
    public boolean[] i;
    public Rect[] j;
    public boolean[] k;
    public int n;
    public int o;
    public Drawable p;
    public String q;
    public int r;
    public StaticLayout s;
    public StaticLayout t;
    public StaticLayout u;
    public TextPaint v;
    public TextPaint w;
    public TextPaint x;
    public TextPaint y;
    public TextPaint z;
    public int l = 0;
    public int m = 0;
    public int O = -1;
    public boolean P = false;
    public boolean Q = false;

    public x35(yd2 yd2Var) {
        this.c = yd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        StaticLayout staticLayout;
        int i;
        bb7 bb7Var = this.M;
        if (bb7Var != null && bb7Var.y3()) {
            dd6 dd6Var = this.U;
            yd2 yd2Var = this.c;
            if (dd6Var == null) {
                this.U = new dd6(yd2Var);
            }
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((action == 1 || action == 0) && this.R != null && (staticLayout = this.t) != null && (i = y - this.S) > 0) {
                int offsetForHorizontal = this.t.getOffsetForHorizontal(staticLayout.getLineForVertical(i - bm.M(10.0f)), x - this.T);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) this.R.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        this.U.e(true);
                        clickableSpanArr[0].onClick(yd2Var);
                        return true;
                    }
                    hd6 hd6Var = new hd6(clickableSpanArr[0], null, x, y, 0);
                    this.U.a(hd6Var, null);
                    try {
                        int spanStart = this.R.getSpanStart(clickableSpanArr[0]);
                        wc6 b = hd6Var.b();
                        b.e(this.t, spanStart, this.T, this.S);
                        this.t.getSelectionPath(spanStart, this.R.getSpanEnd(clickableSpanArr[0]), b);
                        return true;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return true;
                    }
                }
                this.U.e(true);
                yd2Var.invalidate();
            }
            if (action == 0) {
                int i2 = 0;
                while (true) {
                    Rect[] rectArr = this.j;
                    if (i2 < rectArr.length) {
                        if (rectArr[i2].contains(x, y)) {
                            this.O = i2;
                            this.L.setHotspot(x, y);
                            this.P = true;
                            c(true);
                            return true;
                        }
                        i2++;
                    } else if (this.I.contains(x, y)) {
                        this.Q = true;
                        return true;
                    }
                }
            } else if (action == 1) {
                if (this.P) {
                    if (yd2Var.getDelegate() != null) {
                        yd2Var.getDelegate().o0(yd2Var, this.O);
                    }
                    yd2Var.playSoundEffect(0);
                    c(false);
                    this.P = false;
                }
                if (this.Q) {
                    this.Q = false;
                    bb7 bb7Var2 = this.M;
                    if (bb7Var2 != null && bb7Var2.k != null) {
                        xo0.e(bb7Var2, new ah2(bb7Var2, (byte) 6), new jn0((byte) 1));
                        return false;
                    }
                }
            } else if (action != 2 && action == 3) {
                this.U.e(true);
                if (this.P) {
                    c(false);
                }
                this.P = false;
                this.Q = false;
            }
        }
        return false;
    }

    public final void b(Canvas canvas, int i, int i2, ayb aybVar) {
        float f;
        TextPaint textPaint;
        float f2;
        float f3;
        bj7 bj7Var;
        int u0;
        int i3;
        bb7 bb7Var = this.M;
        if (bb7Var != null && bb7Var.y3()) {
            xv9 xv9Var = this.L;
            yd2 yd2Var = this.c;
            vt5 vt5Var = null;
            if (xv9Var == null) {
                int v0 = eyb.v0(null, eyb.c6, false);
                this.K = v0;
                xv9 V = eyb.V(v0, 12, 12);
                this.L = V;
                V.setCallback(yd2Var);
            }
            this.y.setColor(eyb.i2.getColor());
            this.z.setColor(eyb.v0(null, eyb.k5, false));
            this.A.setColor(eyb.i2.getColor());
            boolean Q3 = this.M.Q3();
            TextPaint textPaint2 = this.x;
            if (Q3) {
                int i4 = eyb.Ib;
                textPaint2.setColor(eyb.u0(i4, aybVar));
                this.B.setColor(eyb.u0(i4, aybVar));
                this.C.setColor(eyb.u0(eyb.Lb, aybVar));
            } else {
                int i5 = eyb.vd;
                textPaint2.setColor(eyb.u0(i5, aybVar));
                this.B.setColor(eyb.u0(i5, aybVar));
                this.C.setColor(eyb.u0(eyb.Fd, aybVar));
            }
            if (this.N) {
                this.B.setColor(eyb.u0(eyb.Ok, aybVar));
            }
            canvas.save();
            int M = i2 - bm.M(4.0f);
            float f4 = M;
            canvas.translate(f4, i);
            this.I.set(M, i, this.m + M, this.l + i);
            canvas.saveLayer(0.0f, 0.0f, this.m, this.l, this.D, 31);
            this.d.h(canvas, null);
            float f5 = this.m / 2.0f;
            float M2 = bm.M(106.0f);
            int M3 = bm.M(12.0f) + this.H.width();
            int M4 = bm.M(10.0f) + this.H.height();
            this.F.set(f5 - ((bm.M(2.0f) + M3) / 2.0f), M2 - ((bm.M(2.0f) + M4) / 2.0f), ((bm.M(2.0f) + M3) / 2.0f) + f5, ((bm.M(2.0f) + M4) / 2.0f) + M2);
            canvas.drawRoundRect(this.F, bm.M(11.0f), bm.M(11.0f), this.E);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.F.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas.drawRoundRect(this.F, bm.M(10.0f), bm.M(10.0f), this.B);
            Drawable drawable = this.p;
            if (drawable != null) {
                drawable.setBounds(bm.M(5.0f) + ((int) this.F.left), ((int) this.F.centerY()) - bm.M(6.96f), bm.M(21.24f) + ((int) this.F.left), bm.M(6.96f) + ((int) this.F.centerY()));
                this.p.draw(canvas);
            }
            String str = this.q;
            float centerX = this.F.centerX();
            if (this.N) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + bm.M(f);
            float centerY = this.F.centerY() + bm.M(4.0f);
            if (this.N) {
                textPaint = this.w;
            } else {
                textPaint = this.v;
            }
            canvas.drawText(str, M5, centerY, textPaint);
            canvas.restore();
            canvas.translate(0.0f, bm.M(128.0f));
            int M6 = bm.M(128.0f) + i;
            this.S = this.n + M6;
            this.T = (int) ((this.r / 2.0f) + f4);
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.s.draw(canvas);
            canvas.translate(0.0f, this.n);
            this.t.draw(canvas);
            canvas.restore();
            float f8 = 6.0f;
            canvas.translate(0.0f, bm.M(6.0f) + this.o);
            int v = qs9.v(6.0f, this.o, M6);
            int i6 = 0;
            int i7 = 0;
            while (true) {
                boolean[] zArr = this.k;
                if (i6 >= zArr.length) {
                    break;
                } else if (zArr[i6]) {
                    canvas.save();
                    int i8 = i6;
                    float f9 = 0.0f;
                    while (true) {
                        f3 = f8;
                        f9 += this.h[i8] + bm.M(40.0f);
                        i8++;
                        boolean[] zArr2 = this.k;
                        if (i8 >= zArr2.length || this.i[i8] || !zArr2[i8]) {
                            break;
                        }
                        f8 = f3;
                    }
                    float f10 = f5 - (f9 / 2.0f);
                    canvas.translate(f10, 0.0f);
                    int i9 = ((int) f10) + M;
                    int i10 = i6;
                    while (true) {
                        TLRPC.User user = this.g[i10];
                        if (this.M.Q3()) {
                            u0 = eyb.u0(eyb.Ib, aybVar);
                        } else {
                            int f11 = tlc.f(user);
                            if (f11 < 7) {
                                u0 = eyb.u0(eyb.l8[f11], aybVar);
                            } else {
                                cj7 cj7Var = mj7.s1(glc.t0).H3;
                                if (cj7Var == null) {
                                    bj7Var = vt5Var;
                                } else {
                                    bj7Var = cj7Var.d(f11);
                                }
                                if (bj7Var != 0) {
                                    u0 = bj7Var.f();
                                } else {
                                    u0 = eyb.u0(eyb.l8[0], aybVar);
                                }
                            }
                        }
                        int i11 = this.O;
                        if (i11 >= 0 && i11 == i10) {
                            i3 = u0;
                        } else {
                            i3 = i7;
                        }
                        this.x.setColor(u0);
                        this.C.setColor(u0);
                        this.C.setAlpha(25);
                        this.a[i10].h(canvas, vt5Var);
                        CharSequence charSequence = this.f[i10];
                        int i12 = i9;
                        canvas.drawText(charSequence, 0, charSequence.length(), bm.M(30.0f), bm.M(16.0f), this.x);
                        this.G.set(0.0f, 0.0f, this.h[i10] + bm.M(40.0f), bm.M(24.0f));
                        canvas.drawRoundRect(this.G, bm.M(12.0f), bm.M(12.0f), this.C);
                        float f12 = i12;
                        this.j[i10].set(i12, v, (int) (this.G.width() + f12), bm.M(24.0f) + v);
                        canvas.translate(this.G.width() + bm.M(f3), 0.0f);
                        i9 = (int) (this.G.width() + bm.M(f3) + f12);
                        i10++;
                        boolean[] zArr3 = this.k;
                        if (i10 >= zArr3.length || this.i[i10] || !zArr3[i10]) {
                            break;
                        }
                        i7 = i3;
                        vt5Var = null;
                    }
                    canvas.restore();
                    canvas.translate(0.0f, bm.M(30.0f));
                    v += bm.M(30.0f);
                    i6 = i10;
                    i7 = i3;
                    vt5Var = null;
                    f8 = f3;
                } else {
                    i6++;
                    vt5Var = null;
                }
            }
            canvas.translate(0.0f, bm.M(f8));
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.u.draw(canvas);
            canvas.restore();
            canvas.restore();
            if (this.O >= 0) {
                if (eyb.I.o()) {
                    f2 = 0.12f;
                } else {
                    f2 = 0.1f;
                }
                int p1 = eyb.p1(f2, i7);
                if (this.K != p1) {
                    xv9 xv9Var2 = this.L;
                    this.K = p1;
                    eyb.F1(xv9Var2, p1, true);
                }
                this.L.setBounds(this.j[this.O]);
                this.L.setCallback(yd2Var);
            }
            dd6 dd6Var = this.U;
            if (dd6Var != null && dd6Var.g(canvas)) {
                yd2Var.invalidate();
            }
        }
    }

    public final void c(boolean z) {
        bb7 bb7Var = this.M;
        if (bb7Var != null && bb7Var.y3() && this.L != null) {
            dd6 dd6Var = this.U;
            if (dd6Var != null) {
                dd6Var.e(true);
            }
            xv9 xv9Var = this.L;
            yd2 yd2Var = this.c;
            if (z) {
                xv9Var.setCallback(new ko(this, (byte) 6));
                this.L.setState(this.J);
                yd2Var.invalidate();
                return;
            }
            xv9Var.setState(StateSet.NOTHING);
            yd2Var.invalidate();
        }
    }

    public final void d(int i, bb7 bb7Var) {
        boolean z;
        String str;
        float f;
        boolean z2;
        this.M = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.l = 0;
        this.m = 0;
        this.N = false;
        if (bb7Var.y3()) {
            this.M = bb7Var;
            if (this.v == null) {
                this.v = new TextPaint(1);
                this.w = new TextPaint(1);
                this.x = new TextPaint(1);
                this.y = new TextPaint(1);
                this.z = new TextPaint(1);
                this.A = new TextPaint(1);
                this.B = new Paint(1);
                this.C = new Paint(1);
                this.D = new Paint();
                this.E = new Paint();
                this.F = new RectF();
                this.G = new RectF();
                this.H = new Rect();
                this.I = new Rect();
                this.J = new int[]{16842910, 16842919};
                this.f = new CharSequence[10];
                this.g = new TLRPC.User[10];
                this.h = new float[10];
                this.i = new boolean[10];
                this.j = new Rect[10];
                ImageReceiver imageReceiver = new ImageReceiver(this.c);
                this.d = imageReceiver;
                imageReceiver.A1 = true;
                Paint paint = this.E;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTypeface(bm.o());
                this.v.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTextSize(bm.M(12.0f));
                TextPaint textPaint = this.v;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.w.setTypeface(bm.o());
                this.w.setTextSize(bm.M(12.0f));
                this.w.setTextAlign(align);
                this.w.setColor(-1);
                this.x.setTypeface(bm.o());
                this.x.setTextSize(bm.M(13.0f));
                this.A.setTextSize(bm.M(13.0f));
                this.y.setTextSize(bm.M(14.0f));
                this.z.setTextSize(bm.M(14.0f));
                this.z.setTextAlign(align);
            }
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new ad0[10];
                this.k = new boolean[10];
                int i2 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = this.a;
                    if (i2 >= imageReceiverArr.length) {
                        break;
                    }
                    imageReceiverArr[i2] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver2 = this.a[i2];
                    imageReceiver2.A1 = true;
                    imageReceiver2.q0(bm.M(12.0f));
                    this.b[i2] = new ad0((ayb) null);
                    this.b[i2].s(bm.M(18.0f));
                    this.j[i2] = new Rect();
                    i2++;
                }
            }
            this.d.v0 = false;
            eb9 eb9Var = this.e;
            if (eb9Var == null) {
                eb9Var = new eb9(2131624041, bm.M(120.0f), bm.M(120.0f));
                this.e = eb9Var;
            }
            this.d.g0(eb9Var);
            TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) bb7Var.k.media;
            int size = tL_messageMediaGiveawayResults.winners.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size);
                this.b = (ad0[]) Arrays.copyOf(this.b, size);
                this.k = Arrays.copyOf(this.k, size);
                this.f = (CharSequence[]) Arrays.copyOf(this.f, size);
                this.h = Arrays.copyOf(this.h, size);
                this.i = Arrays.copyOf(this.i, size);
                this.j = (Rect[]) Arrays.copyOf(this.j, size);
                this.g = (TLRPC.User[]) Arrays.copyOf(this.g, size);
                for (int i3 = length - 1; i3 < size; i3++) {
                    this.a[i3] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i3];
                    imageReceiver3.A1 = true;
                    imageReceiver3.q0(bm.M(12.0f));
                    this.b[i3] = new ad0((ayb) null);
                    this.b[i3].s(bm.M(18.0f));
                    this.j[i3] = new Rect();
                }
            }
            int M = bm.M(90.0f);
            int M2 = bm.M(230.0f);
            SpannableStringBuilder V2 = bm.V2(ii6.M0(2131753373, "BoostingGiveawayResultsMsgWinnersSelected"));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(V2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, V2.length(), 33);
            this.R = new SpannableStringBuilder();
            SpannableStringBuilder Q2 = bm.Q2(ii6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinnersTitle"), eyb.Rc, 0, new w35(this, bb7Var, tL_messageMediaGiveawayResults, (byte) 0), null);
            this.R.append((CharSequence) bm.J2(Q2, bm.V2("**" + tL_messageMediaGiveawayResults.winners_count + "**"), "%1$d"));
            this.R.append((CharSequence) "\n\n");
            this.R.setSpan(new RelativeSizeSpan(0.4f), this.R.length() - 1, this.R.length(), 33);
            SpannableStringBuilder V22 = bm.V2(ii6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinners"));
            this.R.append((CharSequence) V22);
            this.R.setSpan(new RelativeSizeSpan(1.05f), Q2.length() + 2, V22.length() + Q2.length() + 2, 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (tL_messageMediaGiveawayResults.winners_count != tL_messageMediaGiveawayResults.winners.size()) {
                spannableStringBuilder2.append((CharSequence) bm.V2(ii6.G(tL_messageMediaGiveawayResults.winners_count - tL_messageMediaGiveawayResults.winners.size(), "BoostingGiveawayResultsMsgAllAndMoreWinners", new Object[0])));
                spannableStringBuilder2.setSpan(new RelativeSizeSpan(1.05f), 0, spannableStringBuilder2.length(), 33);
                spannableStringBuilder2.append((CharSequence) "\n");
            }
            if ((tL_messageMediaGiveawayResults.flags & 32) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.N = z;
            if (z) {
                spannableStringBuilder2.append((CharSequence) ii6.H(' ', "BoostingStarsGiveawayResultsMsgAllWinnersReceivedLinks", (int) tL_messageMediaGiveawayResults.stars));
            } else {
                spannableStringBuilder2.append((CharSequence) ii6.M0(2131753375, null));
            }
            TextPaint textPaint2 = this.y;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.s = lab.c(spannableStringBuilder, textPaint2, M2, alignment, bm.M(2.0f), truncateAt, M2, 10, true);
            this.t = lab.c(this.R, this.y, M2, alignment, bm.M(2.0f), truncateAt, M2, 10, true);
            this.u = lab.c(spannableStringBuilder2, this.y, M2, alignment, bm.M(3.0f), truncateAt, M2, 10, true);
            int max = Math.max(i, M2);
            this.r = max - M2;
            float f2 = max;
            float f3 = M;
            float f4 = f3 / 2.0f;
            this.d.i0((f2 / 2.0f) - f4, bm.M(70.0f) - f4, f3, f3);
            StaticLayout staticLayout = this.s;
            int M3 = bm.M(5.0f) + staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
            this.n = M3;
            StaticLayout staticLayout2 = this.t;
            this.o = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M3;
            StaticLayout staticLayout3 = this.u;
            int lineBottom = this.l + this.o + staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            this.l = lineBottom;
            this.l = bm.M(128.0f) + lineBottom;
            this.m = max;
            if (this.N) {
                if (this.p == null) {
                    this.p = o40.e(a.b, 2131231129);
                }
                str = ii6.E((int) tL_messageMediaGiveawayResults.stars, ',');
                this.q = str;
            } else {
                this.p = null;
                str = "x" + tL_messageMediaGiveawayResults.winners_count;
                this.q = str;
            }
            this.v.getTextBounds(str, 0, str.length(), this.H);
            float f5 = 20.0f;
            if (this.N) {
                Rect rect = this.H;
                rect.right = bm.M(20.0f) + rect.right;
            }
            Arrays.fill(this.k, false);
            this.l = bm.M(30.0f) + this.l;
            ArrayList arrayList = new ArrayList(tL_messageMediaGiveawayResults.winners.size());
            ArrayList<Long> arrayList2 = tL_messageMediaGiveawayResults.winners;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Long l = arrayList2.get(i4);
                i4++;
                Long l2 = l;
                if (mj7.s1(glc.t0).X1(l2) != null) {
                    arrayList.add(l2);
                }
            }
            int i5 = 0;
            float f6 = 0.0f;
            while (i5 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i5);
                long longValue = l3.longValue();
                TLRPC.User X1 = mj7.s1(glc.t0).X1(l3);
                if (X1 != null) {
                    this.k[i5] = true;
                    this.g[i5] = X1;
                    f = f5;
                    this.f[i5] = TextUtils.ellipsize(ry3.m(tlc.r(X1), this.x.getFontMetricsInt(), false, null, 0), this.x, 0.8f * f2, TextUtils.TruncateAt.END);
                    float[] fArr = this.h;
                    TextPaint textPaint3 = this.x;
                    CharSequence charSequence = this.f[i5];
                    fArr[i5] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.h[i5] + bm.M(40.0f);
                    f6 += M4;
                    boolean[] zArr = this.i;
                    if (i5 > 0) {
                        if (f6 > 0.9f * f2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zArr[i5] = z2;
                        if (z2) {
                            this.l = bm.M(30.0f) + this.l;
                            f6 = M4;
                        }
                    } else {
                        zArr[i5] = false;
                    }
                    this.b[i5].q(X1);
                    this.a[i5].U(X1, this.b[i5], null);
                    this.a[i5].i0(0.0f, 0.0f, bm.M(24.0f), bm.M(24.0f));
                } else {
                    f = f5;
                    this.g[i5] = null;
                    this.k[i5] = false;
                    this.f[i5] = "";
                    this.i[i5] = false;
                    this.h[i5] = bm.M(f);
                    this.b[i5].j(longValue, "", "", null);
                }
                i5++;
                f5 = f;
            }
        }
    }
}
