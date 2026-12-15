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
public class yw3 extends EditTextBoldCursor implements iq4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public xub P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public ww3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final cyb a2;
    public int b2;
    public de c2;
    public boolean d2;

    public yw3(Context context, cyb cybVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = cybVar;
        int u0 = gyb.u0(gyb.Dd, cybVar);
        this.b2 = u0;
        this.E = u0;
        addTextChangedListener(new d7(this, (byte) 17));
        setClipToPadding(true);
    }

    public final void B(axb axbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        sy6.f(axbVar, i, selectionEnd, getText(), this.X1);
        if (axbVar == null) {
            Editable text = getText();
            for (um2 um2Var : (um2[]) text.getSpans(i, selectionEnd, um2.class)) {
                text.removeSpan(um2Var);
            }
            wa9[] wa9VarArr = (wa9[]) text.getSpans(i, selectionEnd, wa9.class);
            for (int i2 = 0; i2 < wa9VarArr.length; i2++) {
                text.removeSpan(wa9VarArr[i2]);
                text.removeSpan(wa9VarArr[i2].s);
                tl tlVar = wa9VarArr[i2].w;
                if (tlVar != null) {
                    text.removeSpan(tlVar);
                }
            }
            if (wa9VarArr.length > 0) {
                g(true);
            }
        }
        ww3 ww3Var = this.U1;
        if (ww3Var != null) {
            ww3Var.e();
        }
    }

    public qic C(String str) {
        return new qic(str, null);
    }

    public final void D() {
        int selectionEnd;
        int v0;
        int v02;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        Context context = getContext();
        xu3 xu3Var = new xu3(i, selectionEnd, this);
        vc vcVar = new vc((byte) 10);
        Pattern pattern = dk.a;
        if (context == null) {
            return;
        }
        cyb cybVar = this.a2;
        int i2 = gyb.d5;
        if (cybVar != null) {
            v0 = cybVar.f(i2);
            v02 = cybVar.f(gyb.b5);
            cybVar.f(gyb.sj);
            cybVar.f(gyb.wj);
            cybVar.f(gyb.y8);
            cybVar.f(gyb.A8);
            cybVar.f(gyb.c6);
            cybVar.f(gyb.Bi);
            cybVar.f(gyb.xi);
            cybVar.f(gyb.zi);
        } else {
            v0 = gyb.v0(null, i2, false);
            v02 = gyb.v0(null, gyb.b5, false);
            gyb.v0(null, gyb.sj, false);
            gyb.v0(null, gyb.wj, false);
            gyb.v0(null, gyb.y8, false);
            gyb.v0(null, gyb.A8, false);
            gyb.v0(null, gyb.c6, false);
            gyb.v0(null, gyb.Bi, false);
            gyb.v0(null, gyb.xi, false);
            gyb.v0(null, gyb.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        ekd ekdVar = new ekd(context, cybVar);
        Object obj = ekdVar.a;
        ((vy0) obj).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ry7 ry7Var = new ry7(context, cybVar);
        ry7Var.setTextColor(i3);
        ry7Var.setTextOffset(bm.M(10.0f));
        ry7Var.setItemCount(5);
        ry7Var.setMinValue(1);
        ry7Var.setMaxValue(31);
        ry7Var.setWrapSelectorWheel(false);
        ry7Var.setFormatter(new vg((byte) 14));
        ry7 ry7Var2 = new ry7(context, cybVar);
        ry7Var2.setTextColor(i3);
        ry7Var2.setTextOffset(-bm.M(10.0f));
        ry7Var2.setItemCount(5);
        ry7Var2.setMinValue(0);
        ry7Var2.setMaxValue(239);
        ry7Var2.setValue(120);
        ry7Var2.setWrapSelectorWheel(false);
        ry7Var2.setFormatter(new qh(calendar, i5, (byte) 0));
        ry7 ry7Var3 = new ry7(context, cybVar);
        ry7Var3.setContentDescriptionCallback(new vb((byte) 1));
        ry7Var3.setWrapSelectorWheel(true);
        ry7Var3.setAllItemsCount(24);
        ry7Var3.setItemCount(5);
        ry7Var3.setTextColor(i3);
        ry7Var3.setTextOffset(bm.M(10.0f));
        ry7Var3.setMinValue(0);
        ry7Var3.setMaxValue(23);
        ry7Var3.setFormatter(new vg((byte) 15));
        ry7 ry7Var4 = new ry7(context, cybVar);
        ry7Var4.setContentDescriptionCallback(new vb((byte) 2));
        ry7Var4.setWrapSelectorWheel(true);
        ry7Var4.setAllItemsCount(60);
        ry7Var4.setItemCount(5);
        ry7Var4.setTextColor(i3);
        ry7Var4.setTextOffset(-bm.M(10.0f));
        ry7Var4.setMinValue(0);
        ry7Var4.setMaxValue(59);
        ry7Var4.setValue(0);
        ry7Var4.setFormatter(new vg((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        ry7Var4.setValue(calendar.get(12));
        ry7Var3.setValue(calendar.get(11));
        ry7Var.setValue(calendar.get(5));
        ry7Var2.setValue(calendar.get(2) + 120);
        xub xubVar = new xub(ki6.a0(null, null, 2131742240, "", "").trim(), 16.0f, null);
        xubVar.o(bm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        xubVar.a();
        xubVar.l(1);
        xubVar.m(i3);
        xub xubVar2 = new xub(":", 18.0f, null);
        xubVar2.o(bm.M(100.0f));
        xubVar2.a();
        xubVar2.l(1);
        xubVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ej ejVar = new ej(context, ry7Var2, ry7Var, ry7Var3, ry7Var4);
        ejVar.setOrientation(1);
        frameLayout.addView(ejVar, l3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ejVar.addView(frameLayout2, l3f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131745978, null));
        textView.setTextColor(i3);
        zu2.r(textView, 1, 20.0f);
        frameLayout2.addView(textView, l3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, xubVar2, ry7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        ejVar.addView(h7Var, l3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o61 o61Var = new o61(cybVar, context, true);
        rh rhVar = new rh(o61Var, ry7Var, ry7Var2, ry7Var3, ry7Var4);
        h7Var.addView(ry7Var, l3f.l(0.2f, 0, 270));
        h7Var.addView(ry7Var2, l3f.l(0.4f, 0, 270));
        h7Var.addView(ry7Var3, l3f.l(0.2f, 0, 270));
        h7Var.addView(ry7Var4, l3f.l(0.2f, 0, 270));
        ry7Var.setOnValueChangedListener(rhVar);
        ry7Var2.setOnValueChangedListener(rhVar);
        ry7Var3.setOnValueChangedListener(rhVar);
        ry7Var4.setOnValueChangedListener(rhVar);
        boolean[] zArr = {true};
        o61Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        o61Var.f();
        ejVar.addView(o61Var, l3f.t(-1, 48, 83, 16, 15, 16, 16));
        o61Var.setOnClickListener(new sh(zArr, ry7Var, ry7Var2, ry7Var3, ry7Var4, xu3Var, new int[1], ekdVar));
        vy0 vy0Var = (vy0) obj;
        vy0Var.N = frameLayout;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(vcVar, zArr, (byte) 4));
        vy0Var.o0(i4);
        vy0Var.H(i4);
        dk.c(o61Var, ry7Var, ry7Var2, ry7Var3, ry7Var4);
    }

    public final void E(i92 i92Var) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(ki6.M0(2131751703, null), ki6.M0(2131743475, null), "http://", true, this.d2, new n01(this, i, selectionEnd, i92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        cyb cybVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new axb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new axb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new axb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new axb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new axb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new axb(obj6, 0));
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
            int e = wa9.e(getText(), i2, selectionEnd2, false);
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
                cybVar = S.getResourceProvider();
            } else {
                cybVar = null;
            }
            ?? wz0Var = new wz0(context, null, false, false, 2, cybVar);
            cyb cybVar2 = cybVar;
            wz0Var.X1 = 1;
            wz0Var.Y1 = new String[]{"formal", "neutral", "casual"};
            wz0Var.Z1 = new String[]{"Formal", "Neutral", "Casual"};
            wz0Var.b2 = true;
            wz0Var.c2 = -1;
            ImageView imageView = new ImageView(context);
            wz0Var.O1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231275);
            int i4 = gyb.A6;
            izb.s(imageView, i4, cybVar2, PorterDuff.Mode.SRC_ATOP);
            zv9 c0 = gyb.c0(gyb.p1(0.1f, gyb.u0(i4, wz0Var.H0)), 1, -1);
            ezb K = izb.K(0.1f, i4);
            imageView.setBackground(c0);
            izb.j(imageView, c0, null, K, cybVar2);
            wz0Var.k1.addView(imageView, l3f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            v9f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new dec(wz0Var, (byte) 2));
            String C0 = bec.C0();
            wz0Var.W1 = C0;
            if (C0 == null) {
                wz0Var.W1 = lfc.j();
            }
            wz0Var.B1 = false;
            wz0Var.A1 = bm.M(12.0f);
            int i5 = gyb.U6;
            wz0Var.o0(gyb.u0(i5, wz0Var.H0));
            FrameLayout frameLayout = new FrameLayout(context);
            wz0Var.P1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gyb.p1(0.0f, gyb.u0(i5, wz0Var.H0)), gyb.u0(i5, wz0Var.H0), gyb.u0(i5, wz0Var.H0)}));
            o61 o61Var = new o61(cybVar2, context, true);
            o61Var.setRoundRadius(24);
            wz0Var.Q1 = o61Var;
            o61Var.setText(ki6.M0(2131747473, null));
            FrameLayout.LayoutParams d = l3f.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = wz0Var.s0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(o61Var, d);
            wz0Var.b.addView(frameLayout, l3f.e(-1, -2, 80));
            int i8 = wz0Var.s0;
            int M = bm.M(66.0f);
            gg9 gg9Var = wz0Var.j1;
            gg9Var.setPadding(i8, 0, i8, M);
            gg9Var.setClipToPadding(false);
            gg9Var.y1();
            gg9Var.setOnItemClickListener(new l0(wz0Var, cybVar2, (byte) 23));
            ve3 ve3Var = new ve3();
            ve3Var.m = false;
            ve3Var.C = false;
            ve3Var.o(f73.h);
            ve3Var.n(350L);
            gg9Var.setItemAnimator(ve3Var);
            wz0Var.a2.O(false);
            wz0Var.R1 = subSequence;
            e3f.b(subSequence.toString(), new h3c(wz0Var, (byte) 3), new vrb((byte) 28), false);
            wz0Var.U1 = new tw3(this, i3, selectionEnd);
            wz0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, xw3 xw3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        cyb cybVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        de deVar = alertDialog$Builder2.a;
        deVar.S = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final gu0 gu0Var = new gu0(getContext(), (byte) 3);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        gu0Var.setTextSize(1, 18.0f);
        gu0Var.setText(str4);
        izb.X(gu0Var, gyb.d5, cybVar);
        gu0Var.setHintText(str2);
        izb.l(gu0Var, 35, gyb.F6, cybVar);
        gu0Var.setSingleLine(true);
        gu0Var.setFocusable(true);
        gu0Var.setTransformHintToHeader(true);
        izb.F(gu0Var, gyb.e6, gyb.f6, gyb.j7, cybVar);
        gu0Var.setImeOptions(6);
        gu0Var.setBackgroundDrawable(null);
        gu0Var.requestFocus();
        gu0Var.setPadding(0, 0, 0, 0);
        izb.C(gu0Var, gyb.fg, cybVar);
        izb.l(gu0Var, 36, gyb.gg, cybVar);
        frameLayout.addView(gu0Var, l3f.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(ki6.M0(2131747077, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = gyb.i6;
        int u0 = gyb.u0(i2, cybVar);
        izb.X(textView, i2, cybVar);
        int M = bm.M(6.0f);
        int p1 = gyb.p1(0.12f, u0);
        int p12 = gyb.p1(0.15f, u0);
        zv9 g0 = gyb.g0(M, M, M, M, p1, p12, p12);
        ezb K = izb.K(0.12f, i2);
        ezb K2 = izb.K(0.15f, i2);
        textView.setBackground(g0);
        izb.j(textView, g0, K, K2, cybVar);
        v9f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, l3f.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        lh7 lh7Var = new lh7(this, z, gu0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, gu0Var, lh7Var, (byte) 27));
        gu0Var.addTextChangedListener(new d7(lh7Var, (byte) 18));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                cg4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                gu0Var.setText(charSequence);
                gu0Var.setSelection(0, gu0Var.getText().length());
            }
        }
        lh7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(ki6.M0(2131747473, null), new l92(xw3Var, gu0Var, (byte) 28));
        alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
        if (z2) {
            this.c2 = deVar;
            deVar.setOnDismissListener(new o1(this, (byte) 19));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    gu0 gu0Var2 = gu0Var;
                    switch (b) {
                        case 0:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
                            return;
                        default:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
                            return;
                    }
                }
            });
            this.c2.r(250L);
        } else {
            alertDialog$Builder2.o().setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    gu0 gu0Var2 = gu0Var;
                    switch (b) {
                        case 0:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
                            return;
                        default:
                            gu0Var2.requestFocus();
                            bm.H3(gu0Var2);
                            return;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gu0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = bm.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = bm.M(36.0f);
            gu0Var.setLayoutParams(marginLayoutParams);
        }
        gu0Var.setSelection(0, gu0Var.getText().length());
    }

    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            sy6.f(new axb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            ww3 ww3Var = this.U1;
            if (ww3Var != null) {
                ww3Var.e();
            }
        }
    }

    public void b(int i, int i2, int i3) {
        axb[] axbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (axb axbVar : (axb[]) text.getSpans(i2, min, axb.class)) {
                zwb zwbVar = axbVar.b;
                int i5 = zwbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(axbVar);
                    int spanEnd = text.getSpanEnd(axbVar);
                    text.removeSpan(axbVar);
                    if (spanStart < i2) {
                        text.setSpan(new axb(new zwb(zwbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new axb(new zwb(zwbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        zwb zwbVar2 = new zwb(zwbVar);
                        zwbVar2.a = i6;
                        text.setSpan(new axb(zwbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            ww3 ww3Var = this.U1;
            if (ww3Var != null) {
                ww3Var.e();
            }
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                axb[] axbVarArr = (axb[]) text.getSpans(max, min, axb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < axbVarArr.length; i7++) {
                            axb axbVar = axbVarArr[i7];
                            int i8 = axbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(axbVar);
                                int spanEnd = text.getSpanEnd(axbVarArr[i7]);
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
            int u0 = gyb.u0(gyb.Dd, this.a2);
            this.b2 = u0;
            this.E = u0;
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
            cg4.g(e, true);
        }
        if (this.P1 != null && length() != 0 && (layout = getLayout()) != null && layout.getLineCount() > 0) {
            canvas2 = canvas;
            this.P1.c(layout.getLineRight(0), (getHeight() / 2.0f) + bm.M(1.0f), 1.0f, this.T1, canvas2);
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
            v4Var.b(new s4(2131296510, ki6.M0(2131744822, null)));
            v4Var.b(new s4(2131296493, ki6.M0(2131753658, null)));
            v4Var.b(new s4(2131296499, ki6.M0(2131748808, null)));
            v4Var.b(new s4(2131296501, ki6.M0(2131748061, null)));
            v4Var.b(new s4(2131296511, ki6.M0(2131743993, null)));
            v4Var.b(new s4(2131296514, ki6.M0(2131743447, null)));
            v4Var.b(new s4(2131296500, ki6.M0(2131751703, null)));
            v4Var.b(new s4(2131296505, ki6.M0(2131745979, null)));
            v4Var.b(new s4(2131296495, ki6.M0(2131750544, null)));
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
            setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(51.0f));
            cg4.g(e, true);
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
                    this.S1 = ((getMeasuredHeight() - this.O1.getLineBottom(0)) / 2) + bm.M(0.5f);
                } catch (Exception e3) {
                    cg4.g(e3, true);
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yz2.a(primaryClip.getItemAt(0).getHtmlText()));
                    ry3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                    if (bnVarArr != null) {
                        for (bn bnVar : bnVarArr) {
                            bnVar.applyFontMetrics(getPaint().getFontMetricsInt(), qm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    va9[] va9VarArr = (va9[]) getText().getSpans(max, min, va9.class);
                    if (va9VarArr != null && va9VarArr.length > 0) {
                        va9[] va9VarArr2 = (va9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), va9.class);
                        for (int i2 = 0; i2 < va9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(va9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(va9VarArr2[i2].a);
                        }
                    } else {
                        wa9.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    bm.g(getText().subSequence(max2, min2));
                    bm.X(getContext()).closeContextMenu();
                    ap4 ap4Var = this.Z0;
                    if (ap4Var != null) {
                        ap4Var.finish();
                    }
                    setSelection(max2, min2);
                    return true;
                } else if (i == 16908320) {
                    int max3 = Math.max(0, getSelectionStart());
                    int min3 = Math.min(getText().length(), getSelectionEnd());
                    bm.g(getText().subSequence(max3, min3));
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
            cg4.g(th, true);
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

    public void setDelegate(ww3 ww3Var) {
        this.U1 = ww3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new xub(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new sw3(new vw3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new sw3(new vw3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
