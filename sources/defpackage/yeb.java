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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;
public final class yeb extends FrameLayout implements xsb {
    public boolean E;
    private Path F;
    public Paint G;
    public final atb a;
    public final bc0 b;
    public final ne0 c;
    public final era d;
    public final era e;
    public final qh2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public yeb(Context context, atb atbVar) {
        super(context);
        int i;
        bc0 bc0Var = new bc0((atb) null);
        this.b = bc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = atbVar;
        bc0Var.r = gl.M(40.0f);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var);
        era eraVar = new era(context);
        this.d = eraVar;
        eraVar.setTypeface(gl.o());
        eraVar.setTextSize(16);
        int i2 = etb.j5;
        cub.W(eraVar, i2, atbVar);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        eraVar.setGravity(i);
        or7.i(eraVar);
        addView(eraVar);
        era eraVar2 = new era(context);
        this.e = eraVar2;
        eraVar2.setTextSize(14);
        cub.W(eraVar2, i2, atbVar);
        eraVar2.setGravity(ue6.a0 ? 5 : 3);
        or7.i(eraVar2);
        addView(eraVar2);
        qh2 qh2Var = new qh2(21, atbVar, context);
        this.f = qh2Var;
        int i3 = etb.B5;
        int i4 = etb.j7;
        qh2Var.b(i3, i4, etb.C5);
        qh2Var.setDrawUnchecked(true);
        qh2Var.setDrawBackgroundAsArc(10);
        addView(qh2Var);
        qh2Var.a(false, false);
        qh2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(gl.M(20.0f));
        cub.O(radioButton, i4, etb.E5, atbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        era eraVar = this.e;
        era eraVar2 = this.d;
        if (charSequence == null) {
            eraVar2.setTranslationY(0.0f);
            eraVar.setVisibility(8);
            return;
        }
        eraVar2.setTranslationY(gl.M(-9.0f));
        eraVar.setTranslationY(gl.M(12.0f));
        eraVar.l(charSequence, false);
        eraVar.setVisibility(0);
    }

    public final void a(int i, TLRPC.Chat chat) {
        long j;
        float f;
        String lowerCase;
        int i2;
        int i3;
        float f2;
        int i4;
        if (chat == null) {
            j = 0;
        } else {
            j = -chat.id;
        }
        this.y = j;
        bc0 bc0Var = this.b;
        bc0Var.p(chat);
        if (ae2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = gl.M(f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M);
        ne0Var.g(chat, bc0Var);
        String str = chat.title;
        era eraVar = this.d;
        eraVar.l(m00.f(eraVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = ae2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = ue6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751347;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = ue6.M0(i4, null);
            }
        } else if (ae2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = ue6.H(',', "Subscribers", i - 1);
            } else if (!ae2.t0(chat)) {
                lowerCase = ue6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = ue6.M0(2131752280, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = ue6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = ue6.M0(2131748388, null);
        } else if (!ae2.t0(chat)) {
            lowerCase = ue6.M0(2131748387, null).toLowerCase();
        } else {
            lowerCase = ue6.M0(2131748384, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = etb.n5;
        } else {
            i2 = etb.r5;
        }
        cub.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(etb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        qh2 qh2Var = this.f;
        if (z) {
            if (Math.abs(qh2Var.getAlpha() - f) > 0.1d) {
                qh2Var.animate().cancel();
                qh2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        qh2Var.animate().cancel();
        qh2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        qh2 qh2Var = this.f;
        if (qh2Var.getVisibility() == 0) {
            qh2Var.a(z, z2);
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
        if (!this.E && (this.s || !this.r)) {
            z3 = true;
        } else {
            z3 = false;
        }
        setWillNotDraw(z3);
    }

    public final void e(int i, int i2, TLRPC.User user) {
        atb atbVar = this.a;
        era eraVar = this.d;
        era eraVar2 = this.e;
        bc0 bc0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            eraVar.l(ue6.M0(2131744172, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(m00.f(eraVar2, ue6.a0(null, null, 2131744168, rgc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ue6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ue6.M0(2131744173, null)));
            }
            cub.W(eraVar2, etb.n5, atbVar);
            bc0Var.f(7);
            bc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            eraVar.l(ue6.M0(2131744174, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(m00.f(eraVar2, ue6.a0(null, null, 2131744168, rgc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ue6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ue6.M0(2131744173, null)));
            }
            cub.W(eraVar2, etb.n5, atbVar);
            bc0Var.f(4);
            bc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            eraVar.l(ue6.M0(2131744176, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(m00.f(eraVar2, rgc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ue6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ue6.M0(2131744175, null)));
            }
            cub.W(eraVar2, etb.n5, atbVar);
            bc0Var.f(15);
            bc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            eraVar.l(ue6.M0(2131744164, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(m00.f(eraVar2, rgc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ue6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ue6.M0(2131744163, null)));
            }
            cub.W(eraVar2, etb.n5, atbVar);
            bc0Var.f(6);
            bc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        ne0 ne0Var = this.c;
        ne0Var.setImageDrawable(bc0Var);
        ne0Var.setRoundRadius(gl.M(20.0f));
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
        if (ue6.a0) {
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
        this.c.setLayoutParams(vxe.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = ue6.a0;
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
        this.d.setLayoutParams(vxe.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = ue6.a0;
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
        this.e.setLayoutParams(vxe.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (ue6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(vxe.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (ue6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(vxe.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230878);
        zn2 zn2Var = new zn2(2, drawable);
        drawable.setBounds(0, gl.M(1.0f), gl.M(11.0f), gl.M(12.0f));
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.E) {
            int v0 = etb.v0(etb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (ue6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(gl.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.F;
        if (path != null && (paint = this.G) != null && !this.s && this.r && this.w) {
            canvas2.drawPath(path, paint);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yeb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.F;
            if (path == null) {
                this.F = new Path();
            } else {
                path.rewind();
            }
            if (ue6.a0) {
                measuredWidth = gl.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - gl.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (ue6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.F.moveTo(f3, measuredHeight - gl.M(6.0f));
            this.F.lineTo((f2 * gl.M(6.0f)) + f3, measuredHeight);
            this.F.lineTo(f3, measuredHeight + gl.M(6.0f));
            if (this.G == null) {
                Paint paint = new Paint(1);
                this.G = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.G.setStrokeCap(Paint.Cap.ROUND);
            }
            this.G.setStrokeWidth(gl.O(1.86f));
            this.G.setColor(etb.p1(0.3f, etb.v0(etb.G6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        era eraVar = this.d;
        if (z) {
            eraVar.setTypeface(gl.o());
            eraVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            eraVar.setTypeface(gl.o());
            eraVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            eraVar.setTypeface(null);
            int i2 = -gl.M(52.0f);
            if (ue6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            eraVar.setTranslationX(i2 * i);
            eraVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        boolean z2;
        this.E = z;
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
            i = etb.nk;
        } else {
            i = etb.B5;
        }
        this.f.b(i, etb.j7, etb.C5);
    }

    public void setUser(TLRPC.User user) {
        long j;
        int i;
        if (user == null) {
            j = 0;
        } else {
            j = user.id;
        }
        this.y = j;
        bc0 bc0Var = this.b;
        bc0Var.q(user);
        int M = gl.M(20.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M);
        ne0Var.g(user, bc0Var);
        String r = rgc.r(user);
        era eraVar = this.d;
        int i2 = 0;
        eraVar.l(m00.f(eraVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        atb atbVar = this.a;
        era eraVar2 = this.e;
        if (z) {
            setSubtitle(ue6.M0(2131742991, null));
            cub.W(eraVar2, etb.r5, atbVar);
        } else {
            setSubtitle(ue6.d0(dgc.t0, user, zArr, null));
            if (zArr[0]) {
                i = etb.n5;
            } else {
                i = etb.r5;
            }
            cub.W(eraVar2, i, atbVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        qh2 qh2Var = this.f;
        qh2Var.setVisibility(i2);
        qh2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(etb.p1(0.3f, etb.v0(etb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
