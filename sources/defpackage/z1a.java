package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class z1a extends FrameLayout implements zr7 {
    public static pd I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final rtb c;
    public final r1a d;
    public final ly0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public im0 w;
    public lm0 x;
    public final Paint y;

    public z1a(Context context, e eVar, int i, long j, rtb rtbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = rtbVar;
        this.E = j;
        fa9.n(rtbVar);
        r1a r1aVar = new r1a(this, context, rtbVar, (byte) 0);
        this.d = r1aVar;
        r1aVar.setPadding(ol.M(5.66f), 0, ol.M(5.66f), 0);
        r1aVar.setClipToPadding(false);
        u86 u86Var = new u86();
        u86Var.i1(0);
        r1aVar.setLayoutManager(u86Var);
        ly0 ly0Var = new ly0(this, (byte) 9);
        this.e = ly0Var;
        r1aVar.setAdapter(ly0Var);
        r1aVar.setOverScrollMode(2);
        addView(r1aVar, sye.c(-1.0f, -1));
        r1aVar.setOnItemClickListener(new kq8(this, i, eVar, (byte) 1));
        r1aVar.setOnItemLongClickListener(new mn(this, i, eVar, rtbVar, (byte) 9));
        yd3 yd3Var = new yd3();
        yd3Var.o(j63.h);
        yd3Var.n(320L);
        r1aVar.setItemAnimator(yd3Var);
        gw6.d0(i).b1(false);
        h(false);
    }

    public static void c(Context context, int i, TLRPC.Reaction reaction, rtb rtbVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        SpannableString spannableString;
        int i2;
        e Q = LaunchActivity.Q();
        Activity X = ol.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof osa) && ((osa) Q.getFragmentView()).R() > ol.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        pd[] pdVarArr = new pd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        String J1 = yg7.s1(i).J1(reaction);
        ea9 d = ea9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ol.M(20.0f));
        if (!TextUtils.isEmpty(d.f)) {
            spannableString = sx3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        } else {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new om(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ");
        if (TextUtils.isEmpty(J1)) {
            i2 = 2131745596;
        } else {
            i2 = 2131745584;
        }
        SpannableStringBuilder append2 = append.append((CharSequence) of6.M0(i2, null));
        pd pdVar = alertDialog$Builder2.a;
        pdVar.S = append2;
        final t1a t1aVar = new t1a(context, rtbVar);
        t1aVar.setOnEditorActionListener(new u1a(t1aVar, i, reaction, pdVarArr, view));
        gw6.d0(i).O(ol.G0(), true);
        t1aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        t1aVar.setText(J1);
        int i3 = wtb.j5;
        uub.X(t1aVar, i3, rtbVar);
        uub.l(t1aVar, 34, wtb.Oi, rtbVar);
        t1aVar.setHintText(of6.M0(2131745597, null));
        t1aVar.setSingleLine(true);
        t1aVar.setFocusable(true);
        t1aVar.setInputType(16384);
        uub.F(t1aVar, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        t1aVar.setImeOptions(6);
        t1aVar.setBackgroundDrawable(null);
        t1aVar.setPadding(0, 0, ol.M(42.0f), 0);
        LinearLayout j = cn9.j(context, 1);
        TextView textView = new TextView(context);
        uub.X(textView, i3, rtbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(of6.M0(2131745595, null));
        j.addView(textView, sye.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(t1aVar, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(j);
        pdVar.a = ol.M(292.0f);
        alertDialog$Builder2.j(of6.M0(2131745661, null), new jf(t1aVar, i, reaction, (byte) 15));
        alertDialog$Builder2.g(of6.M0(2131752562, null), new cx9((byte) 16));
        if (z) {
            I = pdVar;
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new g51(view, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    t1a t1aVar2 = t1aVar;
                    switch (b) {
                        case 0:
                            t1aVar2.requestFocus();
                            ol.F3(t1aVar2);
                            return;
                        default:
                            t1aVar2.requestFocus();
                            ol.F3(t1aVar2);
                            return;
                    }
                }
            });
            I.q(250L);
        } else {
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new if8(t1aVar, (byte) 6));
            pdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    t1a t1aVar2 = t1aVar;
                    switch (b) {
                        case 0:
                            t1aVar2.requestFocus();
                            ol.F3(t1aVar2);
                            return;
                        default:
                            t1aVar2.requestFocus();
                            ol.F3(t1aVar2);
                            return;
                    }
                }
            });
            pdVarArr[0].show();
        }
        pdVarArr[0].k0 = false;
        t1aVar.setSelection(t1aVar.getText().length());
    }

    public final boolean a() {
        if (this.r.isEmpty() && !this.s) {
            return false;
        }
        return true;
    }

    public abstract void b(boolean z);

    public final void d(im0 im0Var, lm0 lm0Var) {
        this.w = im0Var;
        this.x = lm0Var;
        float O = ol.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        View view = this.f;
        if (view != null) {
            gm0 c = im0Var.c(view, null, false);
            c.q(h0e.o(this.c));
            c.t(ol.M(9.0f), ol.M(15.0f), ol.M(15.0f), ol.M(9.0f));
            c.v(ol.M(5.0f));
            c.r(ol.M(4.0f));
            view.setBackground(c);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.i3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
            }
        } else if (i == ds7.l4) {
            invalidate();
            ol.e0(this.d, new ym0((byte) 12));
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.F < 0.5f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        LinearLayout linearLayout;
        if (view == this.d && (linearLayout = this.f) != null) {
            if (linearLayout.getAlpha() >= 1.0f) {
                return false;
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.f.getAlpha()) * 255.0f), 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(ea9 ea9Var, boolean z) {
        ly0 ly0Var = this.e;
        if (ea9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            ly0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                long j = ea9Var.h;
                ea9 ea9Var2 = ((w1a) arrayList.get(i)).a;
                long j2 = ea9Var2.h;
                if (j == j2) {
                    this.h = j2;
                    if (z) {
                        f(ea9Var2);
                    }
                    ly0Var.f();
                    this.d.z0(i);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract boolean f(ea9 ea9Var);

    public final void g(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            this.H = null;
            valueAnimator.cancel();
        }
        if (z) {
            setVisibility(0);
        }
        float f2 = this.G;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new o89(this, (byte) 16));
        this.H.setInterpolator(j63.h);
        this.H.setDuration(320L);
        this.H.addListener(new zh4((byte) 28, this, z));
        this.H.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.F);
    }

    public void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        String str;
        int hashCode;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.r;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        int i3 = this.a;
        yg7 s1 = yg7.s1(i3);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i4 = 0;
            z2 = false;
            while (i4 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i4);
                ea9 d = ea9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (!hashSet.contains(Long.valueOf(d.h)) && (j == 0 || tL_savedReactionTag.count > 0)) {
                    int i5 = tL_savedReactionTag.count;
                    if (i2 != 0) {
                        str = s1.J1(tL_savedReactionTag.reaction);
                    } else {
                        str = tL_savedReactionTag.title;
                    }
                    ?? obj = new Object();
                    obj.a = d;
                    obj.b = i5;
                    obj.c = str;
                    if (str == null) {
                        hashCode = -233;
                    } else {
                        hashCode = str.hashCode();
                    }
                    obj.d = hashCode;
                    i = i4;
                    if (obj.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(obj);
                    hashSet.add(Long.valueOf(d.h));
                } else {
                    i = i4;
                }
                i4 = i + 1;
                H1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        ly0 ly0Var = this.e;
        if (z) {
            a38.a(new v1a(this), true).c(ly0Var);
        } else {
            ly0Var.f();
        }
        boolean p = xgc.h(i3).p();
        this.s = !p;
        if (!p) {
            if (this.f == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOnClickListener(new ws8(this, (byte) 17));
                this.f.setOrientation(0);
                d5f.b(this.f, 0.03f, 1.25f);
                q1a q1aVar = new q1a(this, getContext());
                int i6 = wtb.o6;
                rtb rtbVar = this.c;
                uub.X(q1aVar, i6, rtbVar);
                q1aVar.setTextSize(1, 12.0f);
                q1aVar.setTypeface(ol.o());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Drawable mutate = getContext().getResources().getDrawable(2131232251).mutate();
                int i7 = wtb.Xc;
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                mutate.setColorFilter(new PorterDuffColorFilter(i7, mode));
                mo2 mo2Var = new mo2(0, mutate);
                mo2Var.s = 0.0f;
                mo2Var.r = 0.0f;
                mo2Var.I = 0.94f;
                mo2Var.J = 0.94f;
                SpannableString spannableString = new SpannableString("l");
                spannableString.setSpan(mo2Var, 0, spannableString.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131754374, null));
                q1aVar.setText(spannableStringBuilder);
                q1aVar.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(9.0f), ol.M(4.0f));
                TextView textView = new TextView(getContext());
                uub.X(textView, i6, rtbVar);
                textView.setTextSize(1, 12.0f);
                textView.setTypeface(ol.o());
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(of6.M0(2131754373, null));
                SpannableString spannableString2 = new SpannableString(">");
                Drawable mutate2 = getContext().getResources().getDrawable(2131232067).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(i7, mode));
                mo2 mo2Var2 = new mo2(0, mutate2);
                mo2Var2.I = 0.76f;
                mo2Var2.J = 0.76f;
                mo2Var2.r = -ol.M(1.0f);
                mo2Var2.s = ol.M(1.0f);
                spannableString2.setSpan(mo2Var2, 0, spannableString2.length(), 17);
                spannableStringBuilder2.append((CharSequence) spannableString2);
                textView.setText(spannableStringBuilder2);
                textView.setPadding(ol.M(5.66f), ol.M(4.0f), ol.M(9.0f), ol.M(4.0f));
                this.f.addView(q1aVar, sye.r(-2, -2, 16));
                this.f.addView(textView, sye.r(-2, -2, 16));
                this.f.setPadding(ol.M(7.0f), 0, 0, 0);
                this.f.setClipToPadding(false);
                addView(this.f, sye.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
            }
            if (!z) {
                this.f.setVisibility(0);
                this.f.setAlpha(0.0f);
                this.f.animate().alpha(1.0f).start();
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.f;
        if (linearLayout2 != null) {
            if (z) {
                linearLayout2.animate().alpha(0.0f).withEndAction(new e1a(this, (byte) 2)).start();
                return;
            }
            linearLayout2.setAlpha(1.0f);
            this.f.setVisibility(0);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ds7.f(i).b(this, ds7.i3);
        ds7.f(i).b(this, ds7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ds7.f(i).n(this, ds7.i3);
        ds7.f(i).n(this, ds7.l4);
    }

    public void setShown(float f) {
        this.F = f;
        r1a r1aVar = this.d;
        r1aVar.setPivotX(r1aVar.getWidth() / 2.0f);
        r1aVar.setPivotY(0.0f);
        r1aVar.setScaleX(ol.S1(0.8f, 1.0f, f));
        r1aVar.setScaleY(ol.S1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
