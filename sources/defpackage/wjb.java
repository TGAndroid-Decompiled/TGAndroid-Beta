package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.RadioButton;
public final class wjb extends FrameLayout implements rle {
    public boolean H;
    private Path I;
    public Paint J;
    public final ule a;
    public final sd0 b;
    public final cg0 c;
    public final bwa d;
    public final bwa e;
    public final ki2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public wjb(Context context, ule uleVar) {
        super(context);
        int i;
        sd0 sd0Var = new sd0((ule) null);
        this.b = sd0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = uleVar;
        sd0Var.r = nm.M(40.0f);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(20.0f));
        addView(cg0Var);
        bwa bwaVar = new bwa(context);
        this.d = bwaVar;
        bwaVar.setTypeface(nm.o());
        bwaVar.setTextSize(16);
        int i2 = yle.d5;
        ane.W(bwaVar, i2, uleVar);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        bwaVar.setGravity(i);
        ex7.i(bwaVar);
        addView(bwaVar);
        bwa bwaVar2 = new bwa(context);
        this.e = bwaVar2;
        bwaVar2.setTextSize(14);
        ane.W(bwaVar2, i2, uleVar);
        bwaVar2.setGravity(fj6.a0 ? 5 : 3);
        ex7.i(bwaVar2);
        addView(bwaVar2);
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.f = ki2Var;
        int i3 = yle.v5;
        int i4 = yle.d7;
        ki2Var.b(i3, i4, yle.w5);
        ki2Var.setDrawUnchecked(true);
        ki2Var.setDrawBackgroundAsArc(10);
        addView(ki2Var);
        ki2Var.a(false, false);
        ki2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(nm.M(20.0f));
        ane.O(radioButton, i4, yle.y5, uleVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        bwa bwaVar = this.e;
        bwa bwaVar2 = this.d;
        if (charSequence == null) {
            bwaVar2.setTranslationY(0.0f);
            bwaVar.setVisibility(8);
            return;
        }
        bwaVar2.setTranslationY(nm.M(-9.0f));
        bwaVar.setTranslationY(nm.M(12.0f));
        bwaVar.l(charSequence, false);
        bwaVar.setVisibility(0);
    }

    public final void a(int i, bxb bxbVar) {
        long j;
        float f;
        String lowerCase;
        int i2;
        int i3;
        float f2;
        int i4;
        if (bxbVar == null) {
            j = 0;
        } else {
            j = -bxbVar.id;
        }
        this.y = j;
        sd0 sd0Var = this.b;
        sd0Var.o(bxbVar);
        if (qe2.c0(bxbVar)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = nm.M(f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(bxbVar, sd0Var);
        String str = bxbVar.title;
        bwa bwaVar = this.d;
        bwaVar.l(h50.f(bwaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = bxbVar.participants_count;
            }
            boolean V = qe2.V(bxbVar);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = fj6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751313;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = fj6.M0(i4, null);
            }
        } else if (qe2.T(bxbVar) && !bxbVar.megagroup) {
            if (i >= 1) {
                lowerCase = fj6.H(',', "Subscribers", i - 1);
            } else if (!qe2.t0(bxbVar)) {
                lowerCase = fj6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = fj6.M0(2131752247, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = fj6.H(',', "Members", i - 1);
        } else if (bxbVar.has_geo) {
            lowerCase = fj6.M0(2131748248, null);
        } else if (!qe2.t0(bxbVar)) {
            lowerCase = fj6.M0(2131748247, null).toLowerCase();
        } else {
            lowerCase = fj6.M0(2131748244, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = yle.h5;
        } else {
            i2 = yle.l5;
        }
        ane.W(this.e, i2, this.a);
        if (this.s) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.f.setVisibility(i3);
        this.h.setVisibility(8);
        if (i > 200) {
            f2 = 0.3f;
        } else {
            f2 = 1.0f;
        }
        b(false, f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        ki2 ki2Var = this.f;
        if (z) {
            if (Math.abs(ki2Var.getAlpha() - f) > 0.1d) {
                ki2Var.animate().cancel();
                ki2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        ki2Var.animate().cancel();
        ki2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.f;
        if (ki2Var.getVisibility() == 0) {
            ki2Var.a(z, z2);
        }
        RadioButton radioButton = this.h;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, z2);
        }
    }

    public final void d(boolean z, boolean z2) {
        boolean z3;
        this.r = z;
        if (z2 != this.s) {
            this.s = z2;
            f();
        }
        if (!this.s) {
            this.h.setVisibility(8);
            this.f.setVisibility(8);
        }
        if (!this.H && (this.s || !this.r)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setWillNotDraw(z3);
    }

    public final void e(int i, int i2, k2d k2dVar) {
        ule uleVar = this.a;
        bwa bwaVar = this.d;
        bwa bwaVar2 = this.e;
        sd0 sd0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            bwaVar.l(fj6.M0(2131743944, null), false);
            if (i2 == 1 && k2dVar != null) {
                setSubtitle(g(h50.f(bwaVar2, fj6.a0(null, null, 2131743940, faf.r(k2dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fj6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fj6.M0(2131743945, null)));
            }
            ane.W(bwaVar2, yle.h5, uleVar);
            sd0Var.f(7);
            sd0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            bwaVar.l(fj6.M0(2131743946, null), false);
            if (i2 == 1 && k2dVar != null) {
                setSubtitle(g(h50.f(bwaVar2, fj6.a0(null, null, 2131743940, faf.r(k2dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fj6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fj6.M0(2131743945, null)));
            }
            ane.W(bwaVar2, yle.h5, uleVar);
            sd0Var.f(4);
            sd0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            bwaVar.l(fj6.M0(2131743948, null), false);
            if (i2 == 1 && k2dVar != null) {
                setSubtitle(g(h50.f(bwaVar2, faf.r(k2dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fj6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fj6.M0(2131743947, null)));
            }
            ane.W(bwaVar2, yle.h5, uleVar);
            sd0Var.f(15);
            sd0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            bwaVar.l(fj6.M0(2131743936, null), false);
            if (i2 == 1 && k2dVar != null) {
                setSubtitle(g(h50.f(bwaVar2, faf.r(k2dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fj6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fj6.M0(2131743935, null)));
            }
            ane.W(bwaVar2, yle.h5, uleVar);
            sd0Var.f(6);
            sd0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        cg0 cg0Var = this.c;
        cg0Var.setImageDrawable(sd0Var);
        cg0Var.setRoundRadius(nm.M(20.0f));
    }

    public final void f() {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        int i6;
        int i7;
        int i8 = 3;
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        int i9 = i | 16;
        boolean z = this.s;
        if (z) {
            f = 53.0f;
        } else {
            f = 16.0f;
        }
        if (z) {
            f2 = 53.0f;
        } else {
            f2 = 16.0f;
        }
        this.c.setLayoutParams(euh.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = fj6.a0;
        if (z2) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i10 = i2 | 16;
        int i11 = 68;
        float f6 = 20.0f;
        if (z2) {
            f3 = 20.0f;
        } else {
            if (this.s) {
                i3 = 105;
            } else {
                i3 = 68;
            }
            f3 = i3;
        }
        if (z2) {
            if (this.s) {
                i7 = 105;
            } else {
                i7 = 68;
            }
            f4 = i7;
        } else {
            f4 = 20.0f;
        }
        this.d.setLayoutParams(euh.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = fj6.a0;
        if (z3) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i12 = i4 | 16;
        if (z3) {
            f5 = 20.0f;
        } else {
            if (this.s) {
                i5 = 105;
            } else {
                i5 = 68;
            }
            f5 = i5;
        }
        if (z3) {
            if (this.s) {
                i11 = 105;
            }
            f6 = i11;
        }
        this.e.setLayoutParams(euh.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (fj6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(euh.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (fj6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(euh.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230879);
        to2 to2Var = new to2(2, drawable);
        drawable.setBounds(0, nm.M(1.0f), nm.M(11.0f), nm.M(12.0f));
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.H) {
            int u0 = yle.u0(yle.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (fj6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(nm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.I;
        if (path != null && (paint = this.J) != null && !this.s && this.r && this.w) {
            canvas2.drawPath(path, paint);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wjb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int measuredWidth;
        float f2;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.r && !this.s) {
            f = 62.0f;
        } else {
            f = 56.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(nm.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.I;
            if (path == null) {
                this.I = new Path();
            } else {
                path.rewind();
            }
            if (fj6.a0) {
                measuredWidth = nm.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - nm.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (fj6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.I.moveTo(f3, measuredHeight - nm.M(6.0f));
            this.I.lineTo((f2 * nm.M(6.0f)) + f3, measuredHeight);
            this.I.lineTo(f3, measuredHeight + nm.M(6.0f));
            if (this.J == null) {
                Paint paint = new Paint(1);
                this.J = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.J.setStrokeCap(Paint.Cap.ROUND);
            }
            this.J.setStrokeWidth(nm.O(1.86f));
            this.J.setColor(yle.q1(0.3f, yle.u0(yle.A6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof k2d;
        bwa bwaVar = this.d;
        if (z) {
            bwaVar.setTypeface(nm.o());
            bwaVar.setTranslationX(0.0f);
            setUser((k2d) obj);
        } else if (obj instanceof bxb) {
            bwaVar.setTypeface(nm.o());
            bwaVar.setTranslationX(0.0f);
            a(0, (bxb) obj);
        } else if (obj instanceof String) {
            bwaVar.setTypeface(null);
            int i2 = -nm.M(52.0f);
            if (fj6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            bwaVar.setTranslationX(i2 * i);
            bwaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        boolean z2;
        this.H = z;
        if (!z && (this.s || !this.r)) {
            z2 = true;
        } else {
            z2 = false;
        }
        setWillNotDraw(z2);
    }

    public void setRedCheckbox(boolean z) {
        int i;
        if (z) {
            i = yle.fk;
        } else {
            i = yle.v5;
        }
        this.f.b(i, yle.d7, yle.w5);
    }

    public void setUser(k2d k2dVar) {
        long j;
        int i;
        if (k2dVar == null) {
            j = 0;
        } else {
            j = k2dVar.id;
        }
        this.y = j;
        sd0 sd0Var = this.b;
        sd0Var.p(k2dVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(k2dVar, sd0Var);
        String r = faf.r(k2dVar);
        bwa bwaVar = this.d;
        int i2 = 0;
        bwaVar.l(h50.f(bwaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        ule uleVar = this.a;
        bwa bwaVar2 = this.e;
        if (z) {
            setSubtitle(fj6.M0(2131742759, null));
            ane.W(bwaVar2, yle.l5, uleVar);
        } else {
            setSubtitle(fj6.d0(t9f.w0, k2dVar, zArr, null));
            if (zArr[0]) {
                i = yle.h5;
            } else {
                i = yle.l5;
            }
            ane.W(bwaVar2, i, uleVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        ki2 ki2Var = this.f;
        ki2Var.setVisibility(i2);
        ki2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(yle.q1(0.3f, yle.u0(yle.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
