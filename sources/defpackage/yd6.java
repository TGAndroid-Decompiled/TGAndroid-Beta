package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class yd6 extends FrameLayout implements ry5 {
    public final hxa E;
    public final TextView F;
    public final TextView G;
    public final ro2[] H;
    public final ro2[] I;
    public int J;
    public ValueAnimator K;
    public de6 L;
    public final Paint M;
    public boolean a;
    public boolean b;
    public final int c;
    public final boolean d;
    public Drawable e;
    public float f;
    public final td6 h;
    public final LinearLayout n;
    public final hxa r;
    public final hxa s;
    public CharSequence w;
    public final gf0 x;
    public final uc0 y;

    public yd6(int i, Context context, boolean z) {
        super(context);
        this.a = false;
        this.b = true;
        this.f = 0.5f;
        this.H = new ro2[1];
        this.I = new ro2[1];
        this.M = new Paint(1);
        this.c = i;
        this.d = z;
        td6 td6Var = new td6(this, context);
        this.h = td6Var;
        td6Var.setOrientation(0);
        addView(td6Var, n0f.d(-2, -2.0f, 51, 0.0f, 0.5f, 0.0f, 0.5f));
        this.y = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.x = gf0Var;
        gf0Var.setRoundRadius(ul.M(11.0f));
        td6Var.addView(gf0Var, n0f.q(22, 22, 0.0f, 51, 3, 2, 3, 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        td6Var.addView(linearLayout, n0f.q(-2, -2, 1.0f, 51, 4, 3, 7, 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.n = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setVisibility(8);
        linearLayout.addView(linearLayout2, n0f.o(-2, -2));
        hxa hxaVar = new hxa(context);
        this.r = hxaVar;
        hxaVar.setTextColor(-1);
        hxaVar.setTextSize(1, 14.0f);
        hxaVar.setGravity(3);
        hxaVar.setTypeface(ul.o());
        linearLayout2.addView(hxaVar, n0f.q(-2, -2, 1.0f, 51, 0, 0, 16, 0));
        hxa hxaVar2 = new hxa(context);
        this.s = hxaVar2;
        hxaVar2.setTextColor(svb.r1(0.55f, -1));
        hxaVar2.setTextSize(1, 12.0f);
        hxaVar2.setGravity(5);
        linearLayout2.addView(hxaVar2, n0f.q(-2, -2, 0.0f, 53, 0, 0, 0, 0));
        hxa hxaVar3 = new hxa(context);
        this.E = hxaVar3;
        hxaVar3.setTextColor(-1);
        hxaVar3.setTextSize(1, 14.0f);
        hxaVar3.setShadowLayer(ul.M(2.5f), 0.0f, ul.M(1.5f), svb.r1(0.6f, -16777216));
        yt7.i(hxaVar3);
        linearLayout.addView(hxaVar3, n0f.o(-2, -2));
        TextView textView = new TextView(context);
        this.F = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ul.M(4.66f), 0, ul.M(4.66f), 0);
        textView.setVisibility(8);
        td6Var.addView(textView, n0f.q(-2, 16, 0.0f, 21, -3, 0, 6, 0));
        TextView textView2 = new TextView(context);
        this.G = textView2;
        textView2.setTextColor(-1);
        textView2.setAlpha(0.65f);
        textView2.setTextSize(1, 11.0f);
        textView2.setVisibility(8);
        td6Var.addView(textView2, n0f.q(-2, -2, 0.0f, 85, 0, 3, 10, 0));
    }

    public final void a() {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                this.h.invalidate();
            }
        }
        de6 de6Var = this.L;
        if (de6Var != null && this.e != null) {
            this.J = de6Var.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new dc4(this, (byte) 29));
            this.K.addListener(new xw4(this, (byte) 17));
            this.K.setDuration(350L);
            this.K.setInterpolator(n63.h);
            this.K.start();
        }
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void e(Canvas canvas, float f) {
        td6 td6Var = this.h;
        if (td6Var.getBackground() == null) {
            int r1 = svb.r1(f * 0.5f, -16777216);
            Paint paint = this.M;
            paint.setColor(r1);
            RectF rectF = ul.P;
            rectF.set(td6Var.getX(), td6Var.getY(), td6Var.getX() + td6Var.getWidth(), td6Var.getY() + td6Var.getHeight());
            canvas.drawRoundRect(rectF, ul.M(13.0f), ul.M(13.0f), paint);
        }
        draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotX(0.0f);
        setPivotY(getMeasuredHeight());
    }

    public void set(de6 de6Var) {
        ValueAnimator valueAnimator;
        String str;
        boolean z;
        int i;
        boolean z2;
        String str2;
        int i2;
        boolean z3;
        int i3;
        CharSequence subSequence;
        int i4;
        this.L = de6Var;
        td6 td6Var = this.h;
        if ((de6Var == null || this.J != de6Var.a) && (valueAnimator = this.K) != null) {
            valueAnimator.cancel();
            this.K = null;
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setAlpha((int) (this.f * 255.0f));
                td6Var.invalidate();
            }
        }
        int i5 = (de6Var.c > 0L ? 1 : (de6Var.c == 0L ? 0 : -1));
        gf0 gf0Var = this.x;
        uc0 uc0Var = this.y;
        int i6 = this.c;
        if (i5 >= 0) {
            TLRPC.User X1 = qh7.s1(i6).X1(Long.valueOf(de6Var.c));
            uc0Var.q(X1);
            gf0Var.g(X1, uc0Var);
            str = ijc.l(X1);
        } else {
            TLRPC.Chat M0 = qh7.s1(i6).M0(Long.valueOf(-de6Var.c));
            uc0Var.p(M0);
            gf0Var.g(M0, uc0Var);
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
        }
        int b = nk5.b(i6, (int) de6Var.g, 3);
        int b2 = nk5.b(i6, (int) de6Var.g, 4);
        int b3 = nk5.b(i6, (int) de6Var.g, 5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z4 = de6Var.b;
        String str3 = " ";
        boolean z5 = this.d;
        float f = 1.0f;
        hxa hxaVar = this.E;
        if (z4 && de6Var.g <= 0) {
            z = z5;
        } else {
            if (de6Var.h > 0) {
                spannableStringBuilder.append((CharSequence) ("#" + de6Var.h));
                z = z5;
                ro2 ro2Var = new ro2(0, new lf1(getContext(), de6Var.h));
                ro2Var.s = ul.M(1.0f);
                spannableStringBuilder.setSpan(ro2Var, 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "\u2009");
            } else {
                z = z5;
            }
            spannableStringBuilder.append(TextUtils.ellipsize(str, hxaVar.getPaint(), ul.M(100.0f), TextUtils.TruncateAt.END));
            if (z) {
                i = 33;
                spannableStringBuilder.setSpan(new wd6(), 0, spannableStringBuilder.length(), 33);
            } else {
                i = 33;
            }
            spannableStringBuilder.setSpan(new vfc(ul.o()), 0, spannableStringBuilder.length(), i);
            spannableStringBuilder.append((CharSequence) " ");
        }
        int b4 = nk5.b(i6, (int) de6Var.g, 1);
        int b5 = nk5.b(i6, (int) de6Var.g, 2);
        TLRPC.TL_textWithEntities tL_textWithEntities = de6Var.f;
        if (tL_textWithEntities != null) {
            CharSequence j0 = k97.j0(tL_textWithEntities, false, false, hxaVar.getPaint());
            this.w = j0;
            Typeface typeface = ul.a;
            if (j0 == null) {
                z2 = true;
                str2 = " ";
                subSequence = null;
            } else {
                int length = j0.length();
                z2 = true;
                int i7 = 0;
                while (true) {
                    if (i7 < length) {
                        char charAt = j0.charAt(i7);
                        if (!Character.isWhitespace(charAt)) {
                            i3 = length;
                            if (charAt != 10240 && charAt != 12644 && charAt != 65440) {
                                break;
                            }
                        } else {
                            i3 = length;
                        }
                        i7++;
                        length = i3;
                    } else {
                        i3 = length;
                        break;
                    }
                }
                int i8 = i3;
                while (true) {
                    if (i7 < i8) {
                        char charAt2 = j0.charAt(i8 - 1);
                        if (!Character.isWhitespace(charAt2)) {
                            str2 = str3;
                            if (charAt2 != 10240 && charAt2 != 12644 && charAt2 != 65440) {
                                break;
                            }
                        } else {
                            str2 = str3;
                        }
                        i8--;
                        str3 = str2;
                    } else {
                        str2 = str3;
                        break;
                    }
                }
                if (i7 <= 0 && i8 >= j0.length()) {
                    subSequence = j0;
                } else {
                    subSequence = j0.subSequence(i7, i8);
                }
            }
            this.w = subSequence;
            if (subSequence.length() > b4 && !de6Var.b) {
                i4 = 0;
                this.w = this.w.subSequence(0, b4);
            } else {
                i4 = 0;
            }
            CharSequence charSequence = this.w;
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                um[] umVarArr = (um[]) spannable.getSpans(i4, charSequence.length(), um.class);
                vx3[] vx3VarArr = (vx3[]) spannable.getSpans(i4, this.w.length(), vx3.class);
                if (umVarArr.length + vx3VarArr.length > b5 && !de6Var.b) {
                    ArrayList arrayList = new ArrayList();
                    int i9 = 0;
                    while (i9 < umVarArr.length) {
                        um[] umVarArr2 = umVarArr;
                        int i10 = i9;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(umVarArr2[i9])), Integer.valueOf(spannable.getSpanEnd(umVarArr2[i10]))));
                        i9 = i10 + 1;
                        umVarArr = umVarArr2;
                    }
                    int i11 = 0;
                    while (i11 < vx3VarArr.length) {
                        int i12 = i11;
                        arrayList.add(new Pair(Integer.valueOf(spannable.getSpanStart(vx3VarArr[i11])), Integer.valueOf(spannable.getSpanEnd(vx3VarArr[i12]))));
                        i11 = i12 + 1;
                    }
                    Collections.sort(arrayList, new sd6((byte) 0));
                    if (!(this.w instanceof SpannableStringBuilder)) {
                        this.w = new SpannableStringBuilder(this.w);
                    }
                    for (int size = arrayList.size() - 1; size >= b5; size--) {
                        Pair pair = (Pair) arrayList.get(size);
                        ((SpannableStringBuilder) this.w).replace(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), (CharSequence) "");
                    }
                }
            }
            if (!de6Var.b) {
                this.w = ul.L2(this.w);
            }
            spannableStringBuilder.append(this.w);
        } else {
            z2 = true;
            str2 = " ";
            this.w = "";
        }
        hxaVar.setText(yx3.m(spannableStringBuilder, hxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        this.e = null;
        if (de6Var.b && de6Var.g <= 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.n.setVisibility(i2);
        long j = de6Var.g;
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TextView textView = this.G;
        TextView textView2 = this.F;
        if (i13 > 0) {
            if (j >= 250) {
                z3 = z2;
            } else {
                z3 = false;
            }
            this.a = z3;
            td6Var.setWillNotDraw(!z3);
            td6Var.invalidate();
            hxaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            int M = ul.M(13.0f);
            int i14 = svb.a;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{b, b2});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(M);
            this.e = gradientDrawable;
            td6Var.setBackground(gradientDrawable);
            Drawable drawable2 = this.e;
            if (!z) {
                f = 0.65f;
            }
            float f2 = f;
            this.f = f2;
            drawable2.setAlpha((int) (f2 * 255.0f));
            if (!de6Var.e) {
                textView.setVisibility(0);
                textView.setText(c7b.Y0(false, "⭐️ ".concat(fg6.E(de6Var.g, ',')), 0.75f, this.I, 0.0f, 1.0f));
                textView2.setVisibility(8);
                textView2.setText("");
            } else {
                textView.setVisibility(8);
                textView.setText("");
                textView2.setVisibility(0);
                textView2.setBackground(svb.b0(ul.M(13.0f), svb.r1(0.25f, b3)));
                textView2.setText(c7b.Y0(false, "⭐️ ".concat(fg6.E(de6Var.g, ',')), 0.75f, this.H, ul.M(0.66f), 1.0f));
                ro2 ro2Var2 = this.H[0];
                if (ro2Var2 != null) {
                    ro2Var2.a = this.b;
                }
            }
        } else if (de6Var.b) {
            this.a = false;
            td6Var.setWillNotDraw(z2);
            ShapeDrawable b0 = svb.b0(ul.M(13.0f), -16777216);
            this.e = b0;
            td6Var.setBackground(b0);
            Drawable drawable3 = this.e;
            this.f = 0.5f;
            drawable3.setAlpha(127);
            hxaVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) ai3.k(i6, de6Var.c));
            spannableStringBuilder2.append((CharSequence) str2);
            int length2 = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) fg6.M0(2131748569, null));
            spannableStringBuilder2.setSpan(new vd6((byte) 0), length2, spannableStringBuilder2.length(), 33);
            this.r.setText(spannableStringBuilder2);
            this.s.setText(fg6.M0(2131748572, null));
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            this.a = false;
            td6Var.setWillNotDraw(true);
            hxaVar.setShadowLayer(ul.M(2.5f), 0.0f, ul.M(1.5f), svb.r1(0.6f, -16777216));
            this.e = null;
            td6Var.setBackground(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
        }
        td6Var.invalidate();
    }

    public void setDrawStar(boolean z) {
        this.b = z;
        ro2 ro2Var = this.H[0];
        if (ro2Var != null && ro2Var.a != z) {
            ro2Var.a = z;
            this.F.invalidate();
        }
    }

    @Override
    public void setScrimHidden(boolean z) {
        xg4.a(this, z);
    }
}
