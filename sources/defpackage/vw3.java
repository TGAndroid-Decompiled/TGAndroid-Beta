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
public class vw3 extends EditTextBoldCursor implements fq4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public mub P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public tw3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final rxb a2;
    public int b2;
    public de c2;
    public boolean d2;

    public vw3(Context context, rxb rxbVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = rxbVar;
        int u0 = vxb.u0(vxb.Dd, rxbVar);
        this.b2 = u0;
        this.E = u0;
        addTextChangedListener(new d7(this, (byte) 17));
        setClipToPadding(true);
    }

    public final void B(pwb pwbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        my6.f(pwbVar, i, selectionEnd, getText(), this.X1);
        if (pwbVar == null) {
            Editable text = getText();
            for (um2 um2Var : (um2[]) text.getSpans(i, selectionEnd, um2.class)) {
                text.removeSpan(um2Var);
            }
            qa9[] qa9VarArr = (qa9[]) text.getSpans(i, selectionEnd, qa9.class);
            for (int i2 = 0; i2 < qa9VarArr.length; i2++) {
                text.removeSpan(qa9VarArr[i2]);
                text.removeSpan(qa9VarArr[i2].s);
                tl tlVar = qa9VarArr[i2].w;
                if (tlVar != null) {
                    text.removeSpan(tlVar);
                }
            }
            if (qa9VarArr.length > 0) {
                g(true);
            }
        }
        tw3 tw3Var = this.U1;
        if (tw3Var != null) {
            tw3Var.e();
        }
    }

    public fic C(String str) {
        return new fic(str, null);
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
        uu3 uu3Var = new uu3(i, selectionEnd, this);
        vc vcVar = new vc((byte) 10);
        Pattern pattern = dk.a;
        if (context == null) {
            return;
        }
        rxb rxbVar = this.a2;
        int i2 = vxb.d5;
        if (rxbVar != null) {
            v0 = rxbVar.f(i2);
            v02 = rxbVar.f(vxb.b5);
            rxbVar.f(vxb.sj);
            rxbVar.f(vxb.wj);
            rxbVar.f(vxb.y8);
            rxbVar.f(vxb.A8);
            rxbVar.f(vxb.c6);
            rxbVar.f(vxb.Bi);
            rxbVar.f(vxb.xi);
            rxbVar.f(vxb.zi);
        } else {
            v0 = vxb.v0(null, i2, false);
            v02 = vxb.v0(null, vxb.b5, false);
            vxb.v0(null, vxb.sj, false);
            vxb.v0(null, vxb.wj, false);
            vxb.v0(null, vxb.y8, false);
            vxb.v0(null, vxb.A8, false);
            vxb.v0(null, vxb.c6, false);
            vxb.v0(null, vxb.Bi, false);
            vxb.v0(null, vxb.xi, false);
            vxb.v0(null, vxb.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        rjd rjdVar = new rjd(context, rxbVar);
        Object obj = rjdVar.a;
        ((vy0) obj).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ly7 ly7Var = new ly7(context, rxbVar);
        ly7Var.setTextColor(i3);
        ly7Var.setTextOffset(bm.M(10.0f));
        ly7Var.setItemCount(5);
        ly7Var.setMinValue(1);
        ly7Var.setMaxValue(31);
        ly7Var.setWrapSelectorWheel(false);
        ly7Var.setFormatter(new vg((byte) 14));
        ly7 ly7Var2 = new ly7(context, rxbVar);
        ly7Var2.setTextColor(i3);
        ly7Var2.setTextOffset(-bm.M(10.0f));
        ly7Var2.setItemCount(5);
        ly7Var2.setMinValue(0);
        ly7Var2.setMaxValue(239);
        ly7Var2.setValue(120);
        ly7Var2.setWrapSelectorWheel(false);
        ly7Var2.setFormatter(new qh(calendar, i5, (byte) 0));
        ly7 ly7Var3 = new ly7(context, rxbVar);
        ly7Var3.setContentDescriptionCallback(new vb((byte) 1));
        ly7Var3.setWrapSelectorWheel(true);
        ly7Var3.setAllItemsCount(24);
        ly7Var3.setItemCount(5);
        ly7Var3.setTextColor(i3);
        ly7Var3.setTextOffset(bm.M(10.0f));
        ly7Var3.setMinValue(0);
        ly7Var3.setMaxValue(23);
        ly7Var3.setFormatter(new vg((byte) 15));
        ly7 ly7Var4 = new ly7(context, rxbVar);
        ly7Var4.setContentDescriptionCallback(new vb((byte) 2));
        ly7Var4.setWrapSelectorWheel(true);
        ly7Var4.setAllItemsCount(60);
        ly7Var4.setItemCount(5);
        ly7Var4.setTextColor(i3);
        ly7Var4.setTextOffset(-bm.M(10.0f));
        ly7Var4.setMinValue(0);
        ly7Var4.setMaxValue(59);
        ly7Var4.setValue(0);
        ly7Var4.setFormatter(new vg((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        ly7Var4.setValue(calendar.get(12));
        ly7Var3.setValue(calendar.get(11));
        ly7Var.setValue(calendar.get(5));
        ly7Var2.setValue(calendar.get(2) + 120);
        mub mubVar = new mub(fi6.a0(null, null, 2131742240, "", "").trim(), 16.0f, null);
        mubVar.o(bm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mubVar.a();
        mubVar.l(1);
        mubVar.m(i3);
        mub mubVar2 = new mub(":", 18.0f, null);
        mubVar2.o(bm.M(100.0f));
        mubVar2.a();
        mubVar2.l(1);
        mubVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ej ejVar = new ej(context, ly7Var2, ly7Var, ly7Var3, ly7Var4);
        ejVar.setOrientation(1);
        frameLayout.addView(ejVar, x2f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ejVar.addView(frameLayout2, x2f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131745978, null));
        textView.setTextColor(i3);
        zu2.r(textView, 1, 20.0f);
        frameLayout2.addView(textView, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, mubVar2, ly7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        ejVar.addView(h7Var, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        o61 o61Var = new o61(rxbVar, context, true);
        rh rhVar = new rh(o61Var, ly7Var, ly7Var2, ly7Var3, ly7Var4);
        h7Var.addView(ly7Var, x2f.l(0.2f, 0, 270));
        h7Var.addView(ly7Var2, x2f.l(0.4f, 0, 270));
        h7Var.addView(ly7Var3, x2f.l(0.2f, 0, 270));
        h7Var.addView(ly7Var4, x2f.l(0.2f, 0, 270));
        ly7Var.setOnValueChangedListener(rhVar);
        ly7Var2.setOnValueChangedListener(rhVar);
        ly7Var3.setOnValueChangedListener(rhVar);
        ly7Var4.setOnValueChangedListener(rhVar);
        boolean[] zArr = {true};
        o61Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        o61Var.f();
        ejVar.addView(o61Var, x2f.t(-1, 48, 83, 16, 15, 16, 16));
        o61Var.setOnClickListener(new sh(zArr, ly7Var, ly7Var2, ly7Var3, ly7Var4, uu3Var, new int[1], rjdVar));
        vy0 vy0Var = (vy0) obj;
        vy0Var.N = frameLayout;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(vcVar, zArr, (byte) 4));
        vy0Var.o0(i4);
        vy0Var.H(i4);
        dk.c(o61Var, ly7Var, ly7Var2, ly7Var3, ly7Var4);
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
        J(fi6.M0(2131751703, null), fi6.M0(2131743475, null), "http://", true, this.d2, new n01(this, i, selectionEnd, i92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        rxb rxbVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new pwb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new pwb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new pwb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new pwb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new pwb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new pwb(obj6, 0));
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
            int e = qa9.e(getText(), i2, selectionEnd2, false);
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
                rxbVar = S.getResourceProvider();
            } else {
                rxbVar = null;
            }
            ?? wz0Var = new wz0(context, null, false, false, 2, rxbVar);
            rxb rxbVar2 = rxbVar;
            wz0Var.X1 = 1;
            wz0Var.Y1 = new String[]{"formal", "neutral", "casual"};
            wz0Var.Z1 = new String[]{"Formal", "Neutral", "Casual"};
            wz0Var.b2 = true;
            wz0Var.c2 = -1;
            ImageView imageView = new ImageView(context);
            wz0Var.O1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231275);
            int i4 = vxb.A6;
            xyb.s(imageView, i4, rxbVar2, PorterDuff.Mode.SRC_ATOP);
            tv9 c0 = vxb.c0(vxb.p1(0.1f, vxb.u0(i4, wz0Var.H0)), 1, -1);
            tyb K = xyb.K(0.1f, i4);
            imageView.setBackground(c0);
            xyb.j(imageView, c0, null, K, rxbVar2);
            wz0Var.k1.addView(imageView, x2f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            h9f.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new sdc(wz0Var, (byte) 2));
            String C0 = qdc.C0();
            wz0Var.W1 = C0;
            if (C0 == null) {
                wz0Var.W1 = afc.j();
            }
            wz0Var.B1 = false;
            wz0Var.A1 = bm.M(12.0f);
            int i5 = vxb.U6;
            wz0Var.o0(vxb.u0(i5, wz0Var.H0));
            FrameLayout frameLayout = new FrameLayout(context);
            wz0Var.P1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vxb.p1(0.0f, vxb.u0(i5, wz0Var.H0)), vxb.u0(i5, wz0Var.H0), vxb.u0(i5, wz0Var.H0)}));
            o61 o61Var = new o61(rxbVar2, context, true);
            o61Var.setRoundRadius(24);
            wz0Var.Q1 = o61Var;
            o61Var.setText(fi6.M0(2131747473, null));
            FrameLayout.LayoutParams d = x2f.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = wz0Var.s0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(o61Var, d);
            wz0Var.b.addView(frameLayout, x2f.e(-1, -2, 80));
            int i8 = wz0Var.s0;
            int M = bm.M(66.0f);
            ag9 ag9Var = wz0Var.j1;
            ag9Var.setPadding(i8, 0, i8, M);
            ag9Var.setClipToPadding(false);
            ag9Var.y1();
            ag9Var.setOnItemClickListener(new l0(wz0Var, rxbVar2, (byte) 23));
            ve3 ve3Var = new ve3();
            ve3Var.m = false;
            ve3Var.C = false;
            ve3Var.o(f73.h);
            ve3Var.n(350L);
            ag9Var.setItemAnimator(ve3Var);
            wz0Var.a2.O(false);
            wz0Var.R1 = subSequence;
            q2f.b(subSequence.toString(), new v2c(wz0Var, (byte) 3), new irb((byte) 28), false);
            wz0Var.U1 = new qw3(this, i3, selectionEnd);
            wz0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, uw3 uw3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        rxb rxbVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, getContext());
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
        xyb.X(gu0Var, vxb.d5, rxbVar);
        gu0Var.setHintText(str2);
        xyb.l(gu0Var, 35, vxb.F6, rxbVar);
        gu0Var.setSingleLine(true);
        gu0Var.setFocusable(true);
        gu0Var.setTransformHintToHeader(true);
        xyb.F(gu0Var, vxb.e6, vxb.f6, vxb.j7, rxbVar);
        gu0Var.setImeOptions(6);
        gu0Var.setBackgroundDrawable(null);
        gu0Var.requestFocus();
        gu0Var.setPadding(0, 0, 0, 0);
        xyb.C(gu0Var, vxb.fg, rxbVar);
        xyb.l(gu0Var, 36, vxb.gg, rxbVar);
        frameLayout.addView(gu0Var, x2f.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(fi6.M0(2131747077, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = vxb.i6;
        int u0 = vxb.u0(i2, rxbVar);
        xyb.X(textView, i2, rxbVar);
        int M = bm.M(6.0f);
        int p1 = vxb.p1(0.12f, u0);
        int p12 = vxb.p1(0.15f, u0);
        tv9 g0 = vxb.g0(M, M, M, M, p1, p12, p12);
        tyb K = xyb.K(0.12f, i2);
        tyb K2 = xyb.K(0.15f, i2);
        textView.setBackground(g0);
        xyb.j(textView, g0, K, K2, rxbVar);
        h9f.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, x2f.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        fh7 fh7Var = new fh7(this, z, gu0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, gu0Var, fh7Var, (byte) 27));
        gu0Var.addTextChangedListener(new d7(fh7Var, (byte) 18));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                zf4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                gu0Var.setText(charSequence);
                gu0Var.setSelection(0, gu0Var.getText().length());
            }
        }
        fh7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(fi6.M0(2131747473, null), new l92(uw3Var, gu0Var, (byte) 28));
        alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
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
            my6.f(new pwb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            tw3 tw3Var = this.U1;
            if (tw3Var != null) {
                tw3Var.e();
            }
        }
    }

    public void b(int i, int i2, int i3) {
        pwb[] pwbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (pwb pwbVar : (pwb[]) text.getSpans(i2, min, pwb.class)) {
                owb owbVar = pwbVar.b;
                int i5 = owbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(pwbVar);
                    int spanEnd = text.getSpanEnd(pwbVar);
                    text.removeSpan(pwbVar);
                    if (spanStart < i2) {
                        text.setSpan(new pwb(new owb(owbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new pwb(new owb(owbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        owb owbVar2 = new owb(owbVar);
                        owbVar2.a = i6;
                        text.setSpan(new pwb(owbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            tw3 tw3Var = this.U1;
            if (tw3Var != null) {
                tw3Var.e();
            }
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                pwb[] pwbVarArr = (pwb[]) text.getSpans(max, min, pwb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < pwbVarArr.length; i7++) {
                            pwb pwbVar = pwbVarArr[i7];
                            int i8 = pwbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(pwbVar);
                                int spanEnd = text.getSpanEnd(pwbVarArr[i7]);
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
            int u0 = vxb.u0(vxb.Dd, this.a2);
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
            zf4.g(e, true);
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
            v4Var.b(new s4(2131296510, fi6.M0(2131744822, null)));
            v4Var.b(new s4(2131296493, fi6.M0(2131753658, null)));
            v4Var.b(new s4(2131296499, fi6.M0(2131748808, null)));
            v4Var.b(new s4(2131296501, fi6.M0(2131748061, null)));
            v4Var.b(new s4(2131296511, fi6.M0(2131743993, null)));
            v4Var.b(new s4(2131296514, fi6.M0(2131743447, null)));
            v4Var.b(new s4(2131296500, fi6.M0(2131751703, null)));
            v4Var.b(new s4(2131296505, fi6.M0(2131745979, null)));
            v4Var.b(new s4(2131296495, fi6.M0(2131750544, null)));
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
            zf4.g(e, true);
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
                    zf4.g(e3, true);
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
                    oy3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                    if (bnVarArr != null) {
                        for (bn bnVar : bnVarArr) {
                            bnVar.applyFontMetrics(getPaint().getFontMetricsInt(), qm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    pa9[] pa9VarArr = (pa9[]) getText().getSpans(max, min, pa9.class);
                    if (pa9VarArr != null && pa9VarArr.length > 0) {
                        pa9[] pa9VarArr2 = (pa9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pa9.class);
                        for (int i2 = 0; i2 < pa9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(pa9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(pa9VarArr2[i2].a);
                        }
                    } else {
                        qa9.c(spannableStringBuilder);
                    }
                    setText(getText().replace(max, min, spannableStringBuilder));
                    setSelection(spannableStringBuilder.length() + max, max + spannableStringBuilder.length());
                    return true;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        } else {
            try {
                if (i == 16908321) {
                    int max2 = Math.max(0, getSelectionStart());
                    int min2 = Math.min(getText().length(), getSelectionEnd());
                    bm.g(getText().subSequence(max2, min2));
                    bm.X(getContext()).closeContextMenu();
                    xo4 xo4Var = this.Z0;
                    if (xo4Var != null) {
                        xo4Var.finish();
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
            zf4.g(th, true);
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

    public void setDelegate(tw3 tw3Var) {
        this.U1 = tw3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new mub(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new pw3(new sw3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new pw3(new sw3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
