package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public class zv3 extends EditTextBoldCursor implements cp4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public mqb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public xv3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final rtb a2;
    public int b2;
    public pd c2;
    public boolean d2;

    public zv3(Context context, rtb rtbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = rtbVar;
        int v0 = wtb.v0(wtb.Jd, rtbVar);
        this.b2 = v0;
        this.E = v0;
        addTextChangedListener(new b7(this, (byte) 18));
        setClipToPadding(true);
    }

    public final void B(psb psbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        gw6.f(psbVar, i, selectionEnd, getText(), this.X1);
        if (psbVar == null) {
            Editable text = getText();
            for (zl2 zl2Var : (zl2[]) text.getSpans(i, selectionEnd, zl2.class)) {
                text.removeSpan(zl2Var);
            }
            a79[] a79VarArr = (a79[]) text.getSpans(i, selectionEnd, a79.class);
            for (int i2 = 0; i2 < a79VarArr.length; i2++) {
                text.removeSpan(a79VarArr[i2]);
                text.removeSpan(a79VarArr[i2].s);
                gl glVar = a79VarArr[i2].w;
                if (glVar != null) {
                    text.removeSpan(glVar);
                }
            }
            if (a79VarArr.length > 0) {
                g(true);
            }
        }
        xv3 xv3Var = this.U1;
        if (xv3Var != null) {
            xv3Var.o();
        }
    }

    public hec C(String str) {
        return new hec(str, null);
    }

    public final void D() {
        int selectionEnd;
        int w0;
        int w02;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        Context context = getContext();
        yt3 yt3Var = new yt3(i, selectionEnd, this);
        rc rcVar = new rc((byte) 10);
        Pattern pattern = qj.a;
        if (context == null) {
            return;
        }
        rtb rtbVar = this.a2;
        int i2 = wtb.j5;
        if (rtbVar != null) {
            w0 = rtbVar.g(i2);
            w02 = rtbVar.g(wtb.h5);
            rtbVar.g(wtb.Aj);
            rtbVar.g(wtb.Ej);
            rtbVar.g(wtb.E8);
            rtbVar.g(wtb.G8);
            rtbVar.g(wtb.i6);
            rtbVar.g(wtb.Ji);
            rtbVar.g(wtb.Fi);
            rtbVar.g(wtb.Hi);
        } else {
            w0 = wtb.w0(null, i2, false);
            w02 = wtb.w0(null, wtb.h5, false);
            wtb.w0(null, wtb.Aj, false);
            wtb.w0(null, wtb.Ej, false);
            wtb.w0(null, wtb.E8, false);
            wtb.w0(null, wtb.G8, false);
            wtb.w0(null, wtb.i6, false);
            wtb.w0(null, wtb.Ji, false);
            wtb.w0(null, wtb.Fi, false);
            wtb.w0(null, wtb.Hi, false);
        }
        int i3 = w0;
        int i4 = w02;
        rfd rfdVar = new rfd(context, rtbVar);
        ((ky0) rfdVar.a).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ev7 ev7Var = new ev7(context, rtbVar);
        ev7Var.setTextColor(i3);
        ev7Var.setTextOffset(ol.M(10.0f));
        ev7Var.setItemCount(5);
        ev7Var.setMinValue(1);
        ev7Var.setMaxValue(31);
        ev7Var.setWrapSelectorWheel(false);
        ev7Var.setFormatter(new ig((byte) 14));
        ev7 ev7Var2 = new ev7(context, rtbVar);
        ev7Var2.setTextColor(i3);
        ev7Var2.setTextOffset(-ol.M(10.0f));
        ev7Var2.setItemCount(5);
        ev7Var2.setMinValue(0);
        ev7Var2.setMaxValue(239);
        ev7Var2.setValue(120);
        ev7Var2.setWrapSelectorWheel(false);
        ev7Var2.setFormatter(new dh(calendar, i5, (byte) 0));
        ev7 ev7Var3 = new ev7(context, rtbVar);
        ev7Var3.setContentDescriptionCallback(new sb((byte) 1));
        ev7Var3.setWrapSelectorWheel(true);
        ev7Var3.setAllItemsCount(24);
        ev7Var3.setItemCount(5);
        ev7Var3.setTextColor(i3);
        ev7Var3.setTextOffset(ol.M(10.0f));
        ev7Var3.setMinValue(0);
        ev7Var3.setMaxValue(23);
        ev7Var3.setFormatter(new ig((byte) 15));
        ev7 ev7Var4 = new ev7(context, rtbVar);
        ev7Var4.setContentDescriptionCallback(new sb((byte) 2));
        ev7Var4.setWrapSelectorWheel(true);
        ev7Var4.setAllItemsCount(60);
        ev7Var4.setItemCount(5);
        ev7Var4.setTextColor(i3);
        ev7Var4.setTextOffset(-ol.M(10.0f));
        ev7Var4.setMinValue(0);
        ev7Var4.setMaxValue(59);
        ev7Var4.setValue(0);
        ev7Var4.setFormatter(new ig((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        ev7Var4.setValue(calendar.get(12));
        ev7Var3.setValue(calendar.get(11));
        ev7Var.setValue(calendar.get(5));
        ev7Var2.setValue(calendar.get(2) + 120);
        mqb mqbVar = new mqb(of6.a0(null, null, 2131742327, "", "").trim(), 16.0f, null);
        mqbVar.o(ol.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mqbVar.a();
        mqbVar.l(1);
        mqbVar.m(i3);
        mqb mqbVar2 = new mqb(":", 18.0f, null);
        mqbVar2.o(ol.M(100.0f));
        mqbVar2.a();
        mqbVar2.l(1);
        mqbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ri riVar = new ri(context, ev7Var2, ev7Var, ev7Var3, ev7Var4);
        riVar.setOrientation(1);
        frameLayout.addView(riVar, sye.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        riVar.addView(frameLayout2, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131746050, null));
        textView.setTextColor(i3);
        wt2.t(textView, 1, 20.0f);
        frameLayout2.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 11));
        f7 f7Var = new f7(context, mqbVar2, ev7Var4);
        f7Var.setOrientation(0);
        f7Var.setWeightSum(1.0f);
        riVar.addView(f7Var, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        a61 a61Var = new a61(rtbVar, context, true);
        eh ehVar = new eh(a61Var, ev7Var, ev7Var2, ev7Var3, ev7Var4);
        f7Var.addView(ev7Var, sye.l(0.2f, 0, 270));
        f7Var.addView(ev7Var2, sye.l(0.4f, 0, 270));
        f7Var.addView(ev7Var3, sye.l(0.2f, 0, 270));
        f7Var.addView(ev7Var4, sye.l(0.2f, 0, 270));
        ev7Var.setOnValueChangedListener(ehVar);
        ev7Var2.setOnValueChangedListener(ehVar);
        ev7Var3.setOnValueChangedListener(ehVar);
        ev7Var4.setOnValueChangedListener(ehVar);
        boolean[] zArr = {true};
        a61Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        a61Var.f();
        riVar.addView(a61Var, sye.t(-1, 48, 83, 16, 15, 16, 16));
        a61Var.setOnClickListener(new fh(zArr, ev7Var, ev7Var2, ev7Var3, ev7Var4, yt3Var, new int[1], rfdVar));
        ky0 ky0Var = (ky0) rfdVar.a;
        ky0Var.N = frameLayout;
        ky0Var.show();
        ky0Var.setOnDismissListener(new h5(rcVar, zArr, (byte) 4));
        ky0Var.o0(i4);
        ky0Var.H(i4);
        qj.c(a61Var, ev7Var, ev7Var2, ev7Var3, ev7Var4);
    }

    public final void E(b92 b92Var) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(of6.M0(2131751701, null), of6.M0(2131743558, null), "http://", true, this.d2, new c01(this, i, selectionEnd, b92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        rtb rtbVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new psb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new psb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new psb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new psb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new psb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new psb(obj6, 0));
            h();
            return true;
        } else if (i == 2131296504) {
            int i2 = this.V1;
            if (i2 >= 0 && (selectionEnd2 = this.W1) >= 0) {
                this.W1 = -1;
                this.V1 = -1;
            } else {
                i2 = getSelectionStart();
                selectionEnd2 = getSelectionEnd();
            }
            int e = a79.e(getText(), i2, selectionEnd2, false);
            if (e >= 0) {
                setSelection(e);
                float textSize = getTextSize();
                setTextSize(0, 1.0f + textSize);
                setTextSize(0, textSize);
            }
            g(true);
            h();
            return true;
        } else if (i == 2131296495) {
            D();
            return true;
        } else if (i != 2131296513) {
            return false;
        } else {
            int i3 = this.V1;
            if (i3 >= 0 && (selectionEnd = this.W1) >= 0) {
                this.W1 = -1;
                this.V1 = -1;
            } else {
                i3 = getSelectionStart();
                selectionEnd = getSelectionEnd();
            }
            CharSequence subSequence = getText().subSequence(i3, selectionEnd);
            e S = LaunchActivity.S();
            Context context = getContext();
            if (S != null) {
                rtbVar = S.getResourceProvider();
            } else {
                rtbVar = null;
            }
            ?? lz0Var = new lz0(context, null, false, false, 2, rtbVar);
            rtb rtbVar2 = rtbVar;
            lz0Var.X1 = 1;
            lz0Var.Y1 = new String[]{"formal", "neutral", "casual"};
            lz0Var.Z1 = new String[]{"Formal", "Neutral", "Casual"};
            lz0Var.b2 = true;
            lz0Var.c2 = -1;
            ImageView imageView = new ImageView(context);
            lz0Var.O1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231275);
            int i4 = wtb.G6;
            uub.s(imageView, i4, rtbVar2, PorterDuff.Mode.SRC_ATOP);
            eg0 f0 = wtb.f0(wtb.p1(0.1f, wtb.v0(i4, lz0Var.H0)), 1, -1);
            qub K = uub.K(0.1f, i4);
            imageView.setBackground(f0);
            uub.j(imageView, f0, null, K, rtbVar2);
            lz0Var.k1.addView(imageView, sye.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            d5f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new q9c(lz0Var, (byte) 2));
            String B0 = o9c.B0();
            lz0Var.W1 = B0;
            if (B0 == null) {
                lz0Var.W1 = yac.i();
            }
            lz0Var.B1 = false;
            lz0Var.A1 = ol.M(12.0f);
            int i5 = wtb.a7;
            lz0Var.o0(wtb.v0(i5, lz0Var.H0));
            FrameLayout frameLayout = new FrameLayout(context);
            lz0Var.P1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, wtb.v0(i5, lz0Var.H0)), wtb.v0(i5, lz0Var.H0), wtb.v0(i5, lz0Var.H0)}));
            a61 a61Var = new a61(rtbVar2, context, true);
            a61Var.setRoundRadius(24);
            lz0Var.Q1 = a61Var;
            a61Var.setText(of6.M0(2131747545, null));
            FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = lz0Var.s0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(a61Var, d);
            lz0Var.b.addView(frameLayout, sye.e(-1, -2, 80));
            int i8 = lz0Var.s0;
            int M = ol.M(66.0f);
            lc9 lc9Var = lz0Var.j1;
            lc9Var.setPadding(i8, 0, i8, M);
            lc9Var.setClipToPadding(false);
            lc9Var.y1();
            lc9Var.setOnItemClickListener(new l0(lz0Var, rtbVar2, (byte) 23));
            yd3 yd3Var = new yd3();
            yd3Var.m = false;
            yd3Var.C = false;
            yd3Var.o(j63.h);
            yd3Var.n(350L);
            lc9Var.setItemAnimator(yd3Var);
            lz0Var.a2.O(false);
            lz0Var.R1 = subSequence;
            jye.b(subSequence.toString(), new dzb(lz0Var, (byte) 2), new jnb((byte) 18), false);
            lz0Var.U1 = new uv3(this, i3, selectionEnd);
            lz0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, yv3 yv3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        rtb rtbVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        pd pdVar = alertDialog$Builder2.a;
        pdVar.S = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final vt0 vt0Var = new vt0(getContext(), (byte) 3);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        vt0Var.setTextSize(1, 18.0f);
        vt0Var.setText(str4);
        uub.X(vt0Var, wtb.j5, rtbVar);
        vt0Var.setHintText(str2);
        uub.l(vt0Var, 35, wtb.L6, rtbVar);
        vt0Var.setSingleLine(true);
        vt0Var.setFocusable(true);
        vt0Var.setTransformHintToHeader(true);
        uub.F(vt0Var, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        vt0Var.setImeOptions(6);
        vt0Var.setBackgroundDrawable(null);
        vt0Var.requestFocus();
        vt0Var.setPadding(0, 0, 0, 0);
        uub.C(vt0Var, wtb.lg, rtbVar);
        uub.l(vt0Var, 36, wtb.mg, rtbVar);
        frameLayout.addView(vt0Var, sye.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(ol.o());
        textView.setText(of6.M0(2131747149, null));
        textView.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = wtb.o6;
        int v0 = wtb.v0(i2, rtbVar);
        uub.X(textView, i2, rtbVar);
        int M = ol.M(6.0f);
        int p1 = wtb.p1(0.12f, v0);
        int p12 = wtb.p1(0.15f, v0);
        eg0 i0 = wtb.i0(M, M, M, M, p1, p12, p12);
        qub K = uub.K(0.12f, i2);
        qub K2 = uub.K(0.15f, i2);
        textView.setBackground(i0);
        uub.j(textView, i0, K, K2, rtbVar);
        d5f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, sye.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        ye7 ye7Var = new ye7(this, z, vt0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, vt0Var, ye7Var, (byte) 27));
        vt0Var.addTextChangedListener(new b7(ye7Var, (byte) 19));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                ue4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                vt0Var.setText(charSequence);
                vt0Var.setSelection(0, vt0Var.getText().length());
            }
        }
        ye7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(of6.M0(2131747545, null), new e92(yv3Var, vt0Var, (byte) 28));
        alertDialog$Builder2.g(of6.M0(2131752562, null), null);
        if (z2) {
            this.c2 = pdVar;
            pdVar.setOnDismissListener(new o1(this, (byte) 19));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    vt0 vt0Var2 = vt0Var;
                    switch (b) {
                        case 0:
                            vt0Var2.requestFocus();
                            ol.F3(vt0Var2);
                            return;
                        default:
                            vt0Var2.requestFocus();
                            ol.F3(vt0Var2);
                            return;
                    }
                }
            });
            this.c2.q(250L);
        } else {
            alertDialog$Builder2.o().setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    vt0 vt0Var2 = vt0Var;
                    switch (b) {
                        case 0:
                            vt0Var2.requestFocus();
                            ol.F3(vt0Var2);
                            return;
                        default:
                            vt0Var2.requestFocus();
                            ol.F3(vt0Var2);
                            return;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vt0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = ol.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = ol.M(36.0f);
            vt0Var.setLayoutParams(marginLayoutParams);
        }
        vt0Var.setSelection(0, vt0Var.getText().length());
    }

    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            gw6.f(new psb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            xv3 xv3Var = this.U1;
            if (xv3Var != null) {
                xv3Var.o();
            }
        }
    }

    public void b(int i, int i2, int i3) {
        psb[] psbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (psb psbVar : (psb[]) text.getSpans(i2, min, psb.class)) {
                osb osbVar = psbVar.b;
                int i5 = osbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(psbVar);
                    int spanEnd = text.getSpanEnd(psbVar);
                    text.removeSpan(psbVar);
                    if (spanStart < i2) {
                        text.setSpan(new psb(new osb(osbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new psb(new osb(osbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        osb osbVar2 = new osb(osbVar);
                        osbVar2.a = i6;
                        text.setSpan(new psb(osbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            xv3 xv3Var = this.U1;
            if (xv3Var != null) {
                xv3Var.o();
            }
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                psb[] psbVarArr = (psb[]) text.getSpans(max, min, psb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < psbVarArr.length; i7++) {
                            psb psbVar = psbVarArr[i7];
                            int i8 = psbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(psbVar);
                                int spanEnd = text.getSpanEnd(psbVarArr[i7]);
                                if (spanStart <= i6 && spanEnd > i6) {
                                    z = true;
                                    i6 = spanEnd;
                                }
                            }
                        }
                    }
                    if (i6 >= min) {
                        i3 |= i5;
                    }
                }
                return i3;
            }
        }
        return 0;
    }

    public boolean getAllowTextEntitiesIntersection() {
        return this.X1;
    }

    public String getCaption() {
        return this.N1;
    }

    @Override
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Layout layout;
        if (this.E == this.b2) {
            int v0 = wtb.v0(wtb.Jd, this.a2);
            this.b2 = v0;
            this.E = v0;
        }
        canvas.save();
        canvas.translate(0.0f, this.P);
        super.onDraw(canvas);
        try {
            if (this.O1 != null && this.Q1 == length()) {
                TextPaint paint = getPaint();
                int color = getPaint().getColor();
                paint.setColor(this.T1);
                canvas.save();
                canvas.translate(this.R1, this.S1);
                this.O1.draw(canvas);
                canvas.restore();
                paint.setColor(color);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        if (this.P1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + ol.M(1.0f), 1.0f, this.T1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        v4 v4Var = new v4(accessibilityNodeInfo);
        if (!TextUtils.isEmpty(this.N1)) {
            v4Var.l(this.N1);
        }
        ArrayList d = v4Var.d();
        int size = d.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            s4 s4Var = (s4) d.get(i);
            if (s4Var.a() == 268435456) {
                v4Var.a.removeAction((AccessibilityNodeInfo.AccessibilityAction) s4Var.a);
                break;
            }
            i++;
        }
        if (hasSelection()) {
            v4Var.b(new s4(2131296510, of6.M0(2131744905, null)));
            v4Var.b(new s4(2131296493, of6.M0(2131753656, null)));
            v4Var.b(new s4(2131296499, of6.M0(2131748833, null)));
            v4Var.b(new s4(2131296501, of6.M0(2131748093, null)));
            v4Var.b(new s4(2131296511, of6.M0(2131744076, null)));
            v4Var.b(new s4(2131296514, of6.M0(2131743530, null)));
            v4Var.b(new s4(2131296500, of6.M0(2131751701, null)));
            v4Var.b(new s4(2131296505, of6.M0(2131746051, null)));
            v4Var.b(new s4(2131296495, of6.M0(2131750542, null)));
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        int indexOf;
        int i3;
        boolean z;
        try {
            if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
                z = true;
            } else {
                z = false;
            }
            this.Z1 = z;
            super.onMeasure(i, i2);
            if (this.Z1) {
                this.Y1 = getLineCount();
            }
            this.Z1 = false;
        } catch (Exception e) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(51.0f));
            ue4.g(e, true);
        }
        this.O1 = null;
        String str = this.N1;
        if (str != null && str.length() > 0) {
            Editable text = getText();
            if (text.length() > 1 && text.charAt(0) == '@' && (indexOf = TextUtils.indexOf((CharSequence) text, ' ')) != -1) {
                TextPaint paint = getPaint();
                CharSequence subSequence = text.subSequence(0, indexOf + 1);
                int ceil = (int) Math.ceil(paint.measureText(text, 0, i3));
                this.Q1 = subSequence.length();
                int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ceil;
                CharSequence ellipsize = TextUtils.ellipsize(this.N1, paint, measuredWidth, TextUtils.TruncateAt.END);
                this.R1 = ceil;
                try {
                    StaticLayout staticLayout = new StaticLayout(ellipsize, getPaint(), measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.O1 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        this.R1 = (int) (this.R1 + (-this.O1.getLineLeft(0)));
                    }
                    this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + ol.M(0.5f);
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
            }
        }
    }

    @Override
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ez2.a(primaryClip.getItemAt(0).getHtmlText()));
                    sx3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    om[] omVarArr = (om[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), om.class);
                    if (omVarArr != null) {
                        for (om omVar : omVarArr) {
                            omVar.applyFontMetrics(getPaint().getFontMetricsInt(), dm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    z69[] z69VarArr = (z69[]) getText().getSpans(max, min, z69.class);
                    if (z69VarArr != null && z69VarArr.length > 0) {
                        z69[] z69VarArr2 = (z69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), z69.class);
                        for (int i2 = 0; i2 < z69VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(z69VarArr2[i2]);
                            spannableStringBuilder.removeSpan(z69VarArr2[i2].a);
                        }
                    } else {
                        a79.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    ol.g(getText().subSequence(max2, min2));
                    ol.X(getContext()).closeContextMenu();
                    tn4 tn4Var = this.Z0;
                    if (tn4Var != null) {
                        tn4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    ol.g(getText().subSequence(max3, min3));
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (max3 != 0) {
                        spannableStringBuilder2.append(getText().subSequence(0, max3));
                    }
                    if (min3 != getText().length()) {
                        spannableStringBuilder2.append(getText().subSequence(min3, getText().length()));
                    }
                    setText(spannableStringBuilder2);
                    setSelection(max3, max3);
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        try {
            super.onWindowFocusChanged(z);
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!I(i) && !super.performAccessibilityAction(i, bundle)) {
            return false;
        }
        return true;
    }

    public void setAllowTextEntitiesIntersection(boolean z) {
        this.X1 = z;
    }

    public void setCaption(String str) {
        String str2 = this.N1;
        if ((str2 != null && str2.length() != 0) || (str != null && str.length() != 0)) {
            String str3 = this.N1;
            if (str3 == null || !str3.equals(str)) {
                this.N1 = str;
                if (str != null) {
                    this.N1 = str.replace('\n', ' ');
                }
                requestLayout();
            }
        }
    }

    public void setDelegate(xv3 xv3Var) {
        this.U1 = xv3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new mqb(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new tv3(new wv3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new tv3(new wv3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
