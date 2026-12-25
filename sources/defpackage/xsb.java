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
public final class xsb extends FrameLayout implements w6c {
    public boolean H;
    private Path I;
    public Paint J;
    public final z6c a;
    public final le0 b;
    public final yg0 c;
    public final q4b d;
    public final q4b e;
    public final dl2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public xsb(Context context, z6c z6cVar) {
        super(context);
        int i;
        le0 le0Var = new le0((z6c) null);
        this.b = le0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = z6cVar;
        le0Var.r = cn.M(40.0f);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var);
        q4b q4bVar = new q4b(context);
        this.d = q4bVar;
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(16);
        int i2 = d7c.d5;
        f8c.W(q4bVar, i2, z6cVar);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        q4bVar.setGravity(i);
        v28.i(q4bVar);
        addView(q4bVar);
        q4b q4bVar2 = new q4b(context);
        this.e = q4bVar2;
        q4bVar2.setTextSize(14);
        f8c.W(q4bVar2, i2, z6cVar);
        q4bVar2.setGravity(uo6.a0 ? 5 : 3);
        v28.i(q4bVar2);
        addView(q4bVar2);
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.f = dl2Var;
        int i3 = d7c.v5;
        int i4 = d7c.d7;
        dl2Var.b(i3, i4, d7c.w5);
        dl2Var.setDrawUnchecked(true);
        dl2Var.setDrawBackgroundAsArc(10);
        addView(dl2Var);
        dl2Var.a(false, false);
        dl2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(cn.M(20.0f));
        f8c.O(radioButton, i4, d7c.y5, z6cVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        q4b q4bVar = this.e;
        q4b q4bVar2 = this.d;
        if (charSequence == null) {
            q4bVar2.setTranslationY(0.0f);
            q4bVar.setVisibility(8);
            return;
        }
        q4bVar2.setTranslationY(cn.M(-9.0f));
        q4bVar.setTranslationY(cn.M(12.0f));
        q4bVar.l(charSequence, false);
        q4bVar.setVisibility(0);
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
        le0 le0Var = this.b;
        le0Var.p(chat);
        if (fh2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = cn.M(f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(chat, le0Var);
        String str = chat.title;
        q4b q4bVar = this.d;
        q4bVar.l(y50.f(q4bVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        String str2 = "Members";
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = fh2.V(chat);
            if (i >= 1) {
                if (V) {
                    str2 = "Subscribers";
                }
                lowerCase = uo6.G(i, str2, new Object[0]);
            } else {
                if (V) {
                    i4 = 2131751313;
                } else {
                    i4 = 2131754872;
                }
                lowerCase = uo6.M0(i4, null);
            }
        } else if (fh2.T(chat) && !chat.megagroup) {
            if (i >= 1) {
                lowerCase = uo6.H(',', "Subscribers", i - 1);
            } else if (!fh2.t0(chat)) {
                lowerCase = uo6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = uo6.M0(2131752247, null).toLowerCase();
            }
        } else if (i >= 1) {
            lowerCase = uo6.H(',', "Members", i - 1);
        } else if (chat.has_geo) {
            lowerCase = uo6.M0(2131748281, null);
        } else if (!fh2.t0(chat)) {
            lowerCase = uo6.M0(2131748280, null).toLowerCase();
        } else {
            lowerCase = uo6.M0(2131748277, null).toLowerCase();
        }
        setSubtitle(lowerCase);
        if (zArr[0]) {
            i2 = d7c.h5;
        } else {
            i2 = d7c.l5;
        }
        f8c.W(this.e, i2, this.a);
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
        hashSet.add(Integer.valueOf(d7c.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        dl2 dl2Var = this.f;
        if (z) {
            if (Math.abs(dl2Var.getAlpha() - f) > 0.1d) {
                dl2Var.animate().cancel();
                dl2Var.animate().alpha(f).start();
            }
            if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
                radioButton.animate().cancel();
                radioButton.animate().alpha(f).start();
                return;
            }
            return;
        }
        dl2Var.animate().cancel();
        dl2Var.setAlpha(f);
        radioButton.animate().cancel();
        radioButton.setAlpha(f);
    }

    public final void c(boolean z, boolean z2) {
        dl2 dl2Var = this.f;
        if (dl2Var.getVisibility() == 0) {
            dl2Var.a(z, z2);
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

    public final void e(int i, int i2, TLRPC.User user) {
        z6c z6cVar = this.a;
        q4b q4bVar = this.d;
        q4b q4bVar2 = this.e;
        le0 le0Var = this.b;
        int i3 = 0;
        if (i == 4) {
            q4bVar.l(uo6.M0(2131743978, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(q4bVar2, uo6.a0(null, null, 2131743974, lvc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(uo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(uo6.M0(2131743979, null)));
            }
            f8c.W(q4bVar2, d7c.h5, z6cVar);
            le0Var.f(7);
            le0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            q4bVar.l(uo6.M0(2131743980, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(q4bVar2, uo6.a0(null, null, 2131743974, lvc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(uo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(uo6.M0(2131743979, null)));
            }
            f8c.W(q4bVar2, d7c.h5, z6cVar);
            le0Var.f(4);
            le0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            q4bVar.l(uo6.M0(2131743982, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(q4bVar2, lvc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(uo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(uo6.M0(2131743981, null)));
            }
            f8c.W(q4bVar2, d7c.h5, z6cVar);
            le0Var.f(15);
            le0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            q4bVar.l(uo6.M0(2131743970, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(q4bVar2, lvc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(uo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(uo6.M0(2131743969, null)));
            }
            f8c.W(q4bVar2, d7c.h5, z6cVar);
            le0Var.f(6);
            le0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        if (!this.s) {
            i3 = 8;
        }
        this.h.setVisibility(i3);
        yg0 yg0Var = this.c;
        yg0Var.setImageDrawable(le0Var);
        yg0Var.setRoundRadius(cn.M(20.0f));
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
        if (uo6.a0) {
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
        this.c.setLayoutParams(eff.d(40, 40.0f, i9, f, 0.0f, f2, 0.0f));
        boolean z2 = uo6.a0;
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
        this.d.setLayoutParams(eff.d(-1, -2.0f, i10, f3, 0.0f, f4, 0.0f));
        boolean z3 = uo6.a0;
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
        this.e.setLayoutParams(eff.d(-1, -2.0f, i12, f5, 0.0f, f6, 0.0f));
        if (uo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        this.f.setLayoutParams(eff.d(24, 24.0f, i6 | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        if (uo6.a0) {
            i8 = 5;
        }
        this.h.setLayoutParams(eff.d(22, 22.0f, i8 | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(2131230879);
        nr2 nr2Var = new nr2(2, drawable);
        drawable.setBounds(0, cn.M(1.0f), cn.M(11.0f), cn.M(12.0f));
        spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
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
            int u0 = d7c.u0(d7c.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (uo6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - cn.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(cn.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xsb.onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo):void");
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(f), 1073741824));
        if (!this.s && this.r) {
            Path path = this.I;
            if (path == null) {
                this.I = new Path();
            } else {
                path.rewind();
            }
            if (uo6.a0) {
                measuredWidth = cn.M(31.0f);
            } else {
                measuredWidth = getMeasuredWidth() - cn.M(31.0f);
            }
            float f3 = measuredWidth;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            if (uo6.a0) {
                f2 = -1.0f;
            } else {
                f2 = 1.0f;
            }
            this.I.moveTo(f3, measuredHeight - cn.M(6.0f));
            this.I.lineTo((f2 * cn.M(6.0f)) + f3, measuredHeight);
            this.I.lineTo(f3, measuredHeight + cn.M(6.0f));
            if (this.J == null) {
                Paint paint = new Paint(1);
                this.J = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.J.setStrokeCap(Paint.Cap.ROUND);
            }
            this.J.setStrokeWidth(cn.O(1.86f));
            this.J.setColor(d7c.q1(0.3f, d7c.u0(d7c.A6, this.a)));
        }
    }

    public void set(Object obj) {
        int i;
        boolean z = obj instanceof TLRPC.User;
        q4b q4bVar = this.d;
        if (z) {
            q4bVar.setTypeface(cn.o());
            q4bVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            q4bVar.setTypeface(cn.o());
            q4bVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            q4bVar.setTypeface(null);
            int i2 = -cn.M(52.0f);
            if (uo6.a0) {
                i = -1;
            } else {
                i = 1;
            }
            q4bVar.setTranslationX(i2 * i);
            q4bVar.l((String) obj, false);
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
            i = d7c.fk;
        } else {
            i = d7c.v5;
        }
        this.f.b(i, d7c.d7, d7c.w5);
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
        le0 le0Var = this.b;
        le0Var.q(user);
        int M = cn.M(20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(user, le0Var);
        String r = lvc.r(user);
        q4b q4bVar = this.d;
        int i2 = 0;
        q4bVar.l(y50.f(q4bVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        z6c z6cVar = this.a;
        q4b q4bVar2 = this.e;
        if (z) {
            setSubtitle(uo6.M0(2131742794, null));
            f8c.W(q4bVar2, d7c.l5, z6cVar);
        } else {
            setSubtitle(uo6.d0(yuc.w0, user, zArr, null));
            if (zArr[0]) {
                i = d7c.h5;
            } else {
                i = d7c.l5;
            }
            f8c.W(q4bVar2, i, z6cVar);
        }
        if (!this.s) {
            i2 = 8;
        }
        dl2 dl2Var = this.f;
        dl2Var.setVisibility(i2);
        dl2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(d7c.q1(0.3f, d7c.u0(d7c.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
