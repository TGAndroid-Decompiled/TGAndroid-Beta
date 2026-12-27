package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.LinearInterpolator;
public final class zod implements wg7 {
    public final float A;
    public final rx1 B;
    public final LinearGradient C;
    public final float D;
    public final pp E;
    public final sh7 F;
    public final NinePatchDrawable G;
    public final eu1 H;
    public final wn I;
    public float J;
    public float K;
    public final float L;
    public final int M;
    public final int N;
    public final krd O;
    public final PointF P;
    public final RectF Q;
    public final RectF R;
    private Path S;
    public float[] T;
    public final float U;
    public float a;
    public final Paint b;
    public final boolean c;
    public final ValueAnimator d;
    public final float e;
    public final float f;
    public final float g;
    public final int h;
    public final int i;
    public final float j;
    public final vh7 k;
    public final float l;
    public final float m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final StaticLayout q;
    public final StaticLayout r;
    public final wf2 s;
    public final oo9 t;
    public final xg7 u;
    public final Matrix v;
    public final Paint w;
    public final int x;
    public final float y;
    public final float z;

    public zod(wf2 wf2Var, rx1 rx1Var, oo9 oo9Var, xg7 xg7Var, krd krdVar) {
        boolean z;
        boolean z2;
        int i;
        StaticLayout staticLayout;
        int i2;
        int i3;
        boolean z3;
        vg7 S1;
        Object[] spans;
        boolean z4;
        Paint paint = new Paint(1);
        this.b = paint;
        this.E = new pp((int[]) null);
        PointF pointF = new PointF();
        this.P = pointF;
        this.Q = new RectF();
        this.R = new RectF();
        this.O = krdVar;
        if (wf2Var.getMessageObject().C2 != null && wf2Var.getMessageObject().C2.size() <= 1 && !wf2Var.getMessageObject().C2.isEmpty() && ((sh7) wf2Var.getMessageObject().C2.get(0)).e.getLineCount() <= 10) {
            this.s = wf2Var;
            this.t = oo9Var;
            this.u = xg7Var;
            this.B = rx1Var;
            eu1 eu1Var = rx1Var.e0;
            this.H = eu1Var;
            if (eu1Var != null && eu1Var.getEditField() != null && eu1Var.getEditField().getLayout() != null) {
                eu1Var.getRecordCircle();
                paint.setFilterBitmap(true);
                this.k = wf2Var.getMessageObject();
                if (!wf2Var.getTransitionParams().w0) {
                    wf2Var.draw(new Canvas());
                }
                wf2Var.setEnterTransitionInProgress(true);
                Editable editText = eu1Var.getEditText();
                CharSequence charSequence = wf2Var.getMessageObject().v;
                this.n = false;
                if (eu1Var.G6 != 0 && SystemClock.uptimeMillis() - eu1Var.G6 < 1500) {
                    z = true;
                } else {
                    z = false;
                }
                this.o = z;
                eu1Var.getEditField().getLayout().getHeight();
                TextPaint textPaint = ord.i2;
                Typeface typeface = an.a;
                if (wf2Var.getMessageObject().P1 != 0) {
                    if (wf2Var.getMessageObject().P1 == wf2Var.getMessageObject().Q1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    switch (Math.max(wf2Var.getMessageObject().P1, wf2Var.getMessageObject().Q1)) {
                        case 0:
                        case 1:
                        case 2:
                            if (z4) {
                                textPaint = ord.s2[0];
                                break;
                            } else {
                                textPaint = ord.s2[2];
                                break;
                            }
                        case 3:
                            if (z4) {
                                textPaint = ord.s2[1];
                                break;
                            } else {
                                textPaint = ord.s2[3];
                                break;
                            }
                        case 4:
                            if (z4) {
                                textPaint = ord.s2[2];
                                break;
                            } else {
                                textPaint = ord.s2[4];
                                break;
                            }
                        case 5:
                            if (z4) {
                                textPaint = ord.s2[3];
                                break;
                            } else {
                                textPaint = ord.s2[5];
                                break;
                            }
                        case 6:
                            if (z4) {
                                textPaint = ord.s2[4];
                                break;
                            } else {
                                textPaint = ord.s2[5];
                                break;
                            }
                        default:
                            textPaint = ord.s2[5];
                            break;
                    }
                    if (textPaint != null) {
                        textPaint.getTextSize();
                    }
                }
                if ((charSequence instanceof Spannable) && (spans = ((Spannable) charSequence).getSpans(0, charSequence.length(), Object.class)) != null && spans.length > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (editText.length() == charSequence.length() && !z2) {
                    i = 0;
                } else {
                    this.n = true;
                    int[] iArr = new int[1];
                    CharSequence O3 = an.O3(editText, iArr);
                    if (iArr[0] > 0) {
                        i = eu1Var.getEditField().getLayout().getLineTop(eu1Var.getEditField().getLayout().getLineForOffset(iArr[0]));
                        eu1Var.getEditField().getLayout().getLineBottom(eu1Var.getEditField().getLayout().getLineForOffset(O3.length() + iArr[0]));
                    } else {
                        i = 0;
                    }
                    ao.cloneSpans(charSequence);
                    charSequence = p24.m(editText, textPaint.getFontMetricsInt(), false, null, 0);
                }
                float textSize = eu1Var.getEditField().getTextSize() / textPaint.getTextSize();
                this.D = textSize;
                int lineCount = eu1Var.getEditField().getLayout().getLineCount();
                int width = (int) (eu1Var.getEditField().getLayout().getWidth() / textSize);
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
                    this.q = staticLayout;
                } else {
                    StaticLayout staticLayout2 = new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.q = staticLayout2;
                    staticLayout = staticLayout2;
                }
                this.I = ao.update(2, (View) null, this.I, staticLayout);
                ipe.b(eu1Var.getEditField(), rx1Var.q1, pointF);
                float f = pointF.y;
                this.z = pointF.x;
                this.A = ((an.M(10.0f) + f) - eu1Var.getEditField().getScrollY()) + i;
                this.l = 0.0f;
                float f2 = Float.MAX_VALUE;
                for (int i4 = 0; i4 < this.q.getLineCount(); i4++) {
                    float lineLeft = this.q.getLineLeft(i4);
                    if (lineLeft < f2) {
                        f2 = lineLeft;
                    }
                }
                if (f2 != Float.MAX_VALUE) {
                    this.l = f2;
                }
                this.q.getHeight();
                float M = an.M(4.0f) + f;
                this.j = M;
                if (this.H.g1()) {
                    this.j = M - an.M(12.0f);
                }
                this.y = f + eu1Var.getEditField().getMeasuredHeight();
                sh7 sh7Var = (sh7) wf2Var.getMessageObject().C2.get(0);
                this.F = sh7Var;
                StaticLayout staticLayout3 = sh7Var.e;
                int i5 = ord.Qc;
                double h = gr2.h(ord.u0(i5, this.O));
                int i6 = ord.Fe;
                if (Math.abs(h - gr2.h(ord.u0(i6, this.O))) > 0.20000000298023224d) {
                    this.n = true;
                    this.p = true;
                }
                this.M = ord.u0(i6, this.O);
                this.N = ord.u0(i5, this.O);
                if (staticLayout3.getLineCount() == this.q.getLineCount()) {
                    lineCount = staticLayout3.getLineCount();
                    int i7 = 0;
                    int i8 = 0;
                    i2 = 0;
                    while (true) {
                        if (i7 < lineCount) {
                            StaticLayout staticLayout4 = this.q;
                            int i9 = i8;
                            if (staticLayout4.getLineRight(i7) == staticLayout4.getWidth() && staticLayout4.getLineLeft(i7) != 0.0f) {
                                i2++;
                                i8 = i9;
                            } else {
                                i8 = i9 + 1;
                            }
                            if (staticLayout3.getLineEnd(i7) != this.q.getLineEnd(i7)) {
                                this.n = true;
                            } else {
                                i7++;
                            }
                        }
                    }
                    i3 = i8;
                } else {
                    this.n = true;
                    i2 = 0;
                    i3 = 0;
                }
                if (!this.n && i2 > 0 && i3 > 0) {
                    SpannableString spannableString = new SpannableString(charSequence);
                    SpannableString spannableString2 = new SpannableString(charSequence);
                    float f3 = Float.MAX_VALUE;
                    for (int i10 = 0; i10 < lineCount; i10++) {
                        StaticLayout staticLayout5 = this.q;
                        if (staticLayout5.getLineRight(i10) == staticLayout5.getWidth() && staticLayout5.getLineLeft(i10) != 0.0f) {
                            spannableString.setSpan(new v23((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                            float lineLeft2 = this.q.getLineLeft(i10);
                            if (lineLeft2 < f3) {
                                f3 = lineLeft2;
                            }
                        } else {
                            spannableString2.setSpan(new v23((byte) 1), this.q.getLineStart(i10), this.q.getLineEnd(i10), 0);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0);
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        this.q = hyphenationFrequency.setAlignment(alignment).build();
                        this.r = StaticLayout.Builder.obtain(spannableString2, 0, spannableString2.length(), textPaint, width).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(alignment).build();
                    } else {
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                        TextPaint textPaint2 = textPaint;
                        this.q = new StaticLayout(spannableString, textPaint2, width, alignment2, 1.0f, 0.0f, false);
                        this.r = new StaticLayout(spannableString2, textPaint2, width, alignment2, 1.0f, 0.0f, false);
                    }
                }
                this.m = this.q.getWidth() - ((sh7) wf2Var.getMessageObject().C2.get(0)).e.getWidth();
                if (wf2Var.getMessageObject().R1() != 0 && wf2Var.Y7 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.c = z3;
                if (z3) {
                    i5b i5bVar = ((kh2[]) rx1Var.g0.b)[0].c;
                    ipe.b(i5bVar, rx1Var.q1, this.P);
                    PointF pointF2 = this.P;
                    this.e = pointF2.x;
                    this.g = pointF2.y;
                    this.f = ((View) i5bVar.getParent()).getWidth();
                    i5b i5bVar2 = ((kh2[]) rx1Var.g0.b)[0].d;
                    ipe.b(i5bVar2, rx1Var.q1, this.P);
                    float f4 = this.P.y;
                    this.h = i5bVar.getTextColor();
                    this.i = i5bVar2.getTextColor();
                    this.j -= an.M(46.0f);
                }
                this.U = oo9Var.getPaddingBottom() - (rx1Var.Jd - eu1Var.getRestingFieldHeight());
                this.v = new Matrix();
                Paint paint2 = new Paint(1);
                this.w = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                LinearGradient linearGradient = new LinearGradient(0.0f, an.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP);
                this.C = linearGradient;
                paint2.setShader(linearGradient);
                this.x = wf2Var.getMessageObject().m1;
                eu1Var.getEditField().setAlpha(0.0f);
                eu1Var.setTextTransitionIsRunning(true);
                StaticLayout staticLayout6 = wf2Var.Y7;
                if (staticLayout6 != null && staticLayout6.getText().length() > 1 && wf2Var.Y7.getPrimaryHorizontal(0) != 0.0f) {
                    this.L = wf2Var.Y7.getWidth() - wf2Var.Y7.getLineWidth(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.d = ofFloat;
                ofFloat.addUpdateListener(new gm(this, eu1Var, xg7Var, (byte) 6));
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.setDuration(250L);
                xg7Var.a.add(this);
                xg7Var.a();
                xg7Var.c.invalidate();
                this.E.d();
                ofFloat.addListener(new qm5(this, xg7Var, wf2Var, eu1Var, rx1Var));
                if (pxa.o() == 2 && (S1 = wf2Var.S1(true)) != null) {
                    int u0 = ord.u0(ord.De, this.O);
                    Rect rect = S1.o;
                    if (S1.F == null) {
                        Bitmap createBitmap = Bitmap.createBitmap(S1.b(50.0f), S1.b(40.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        rect.set(S1.getBounds());
                        Paint paint3 = new Paint(1);
                        paint3.setColor(-1);
                        S1.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                        S1.c(canvas, paint3);
                        S1.F = new NinePatchDrawable(createBitmap, m2h.c((createBitmap.getWidth() / 2) - 1, (createBitmap.getWidth() / 2) + 1, (createBitmap.getHeight() / 2) - 1, (createBitmap.getHeight() / 2) + 1, 0, 0, 0, 0, -1).array(), new Rect(), null);
                        S1.setBounds(rect);
                    }
                    if (S1.G != u0) {
                        S1.G = u0;
                        S1.F.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                    }
                    this.G = S1.F;
                }
            }
        }
    }

    @Override
    public final void a(android.graphics.Canvas r63) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zod.a(android.graphics.Canvas):void");
    }

    public final int b(int i) {
        return ord.u0(i, this.O);
    }
}
