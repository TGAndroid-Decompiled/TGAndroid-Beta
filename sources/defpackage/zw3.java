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
public class zw3 extends EditTextBoldCursor implements hq4 {
    public static final int[] e2 = {1, 2, 4, 8, 16, 256, 16384, 32768};
    public String N1;
    public StaticLayout O1;
    public dxb P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public xw3 U1;
    public int V1;
    public int W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public final k0c a2;
    public int b2;
    public de c2;
    public boolean d2;

    public zw3(Context context, k0c k0cVar) {
        super(context);
        this.V1 = -1;
        this.W1 = -1;
        this.a2 = k0cVar;
        int u0 = p0c.u0(p0c.Dd, k0cVar);
        this.b2 = u0;
        this.E = u0;
        addTextChangedListener(new d7(this, (byte) 17));
        setClipToPadding(true);
    }

    public final void B(hzb hzbVar) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        uz6.f(hzbVar, i, selectionEnd, getText(), this.X1);
        if (hzbVar == null) {
            Editable text = getText();
            for (tm2 tm2Var : (tm2[]) text.getSpans(i, selectionEnd, tm2.class)) {
                text.removeSpan(tm2Var);
            }
            rc9[] rc9VarArr = (rc9[]) text.getSpans(i, selectionEnd, rc9.class);
            for (int i2 = 0; i2 < rc9VarArr.length; i2++) {
                text.removeSpan(rc9VarArr[i2]);
                text.removeSpan(rc9VarArr[i2].s);
                tl tlVar = rc9VarArr[i2].w;
                if (tlVar != null) {
                    text.removeSpan(tlVar);
                }
            }
            if (rc9VarArr.length > 0) {
                g(true);
            }
        }
        xw3 xw3Var = this.U1;
        if (xw3Var != null) {
            xw3Var.p();
        }
    }

    public elc C(String str) {
        return new elc(str, null);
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
        yu3 yu3Var = new yu3(i, selectionEnd, this);
        vc vcVar = new vc((byte) 10);
        Pattern pattern = dk.a;
        if (context == null) {
            return;
        }
        k0c k0cVar = this.a2;
        int i2 = p0c.d5;
        if (k0cVar != null) {
            v0 = k0cVar.f(i2);
            v02 = k0cVar.f(p0c.b5);
            k0cVar.f(p0c.sj);
            k0cVar.f(p0c.wj);
            k0cVar.f(p0c.y8);
            k0cVar.f(p0c.A8);
            k0cVar.f(p0c.c6);
            k0cVar.f(p0c.Bi);
            k0cVar.f(p0c.xi);
            k0cVar.f(p0c.zi);
        } else {
            v0 = p0c.v0(null, i2, false);
            v02 = p0c.v0(null, p0c.b5, false);
            p0c.v0(null, p0c.sj, false);
            p0c.v0(null, p0c.wj, false);
            p0c.v0(null, p0c.y8, false);
            p0c.v0(null, p0c.A8, false);
            p0c.v0(null, p0c.c6, false);
            p0c.v0(null, p0c.Bi, false);
            p0c.v0(null, p0c.xi, false);
            p0c.v0(null, p0c.zi, false);
        }
        int i3 = v0;
        int i4 = v02;
        mnd mndVar = new mnd(context, k0cVar);
        Object obj = mndVar.b;
        ((ry0) obj).u0 = false;
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        uz7 uz7Var = new uz7(context, k0cVar);
        uz7Var.setTextColor(i3);
        uz7Var.setTextOffset(bm.M(10.0f));
        uz7Var.setItemCount(5);
        uz7Var.setMinValue(1);
        uz7Var.setMaxValue(31);
        uz7Var.setWrapSelectorWheel(false);
        uz7Var.setFormatter(new vg((byte) 14));
        uz7 uz7Var2 = new uz7(context, k0cVar);
        uz7Var2.setTextColor(i3);
        uz7Var2.setTextOffset(-bm.M(10.0f));
        uz7Var2.setItemCount(5);
        uz7Var2.setMinValue(0);
        uz7Var2.setMaxValue(239);
        uz7Var2.setValue(120);
        uz7Var2.setWrapSelectorWheel(false);
        uz7Var2.setFormatter(new qh(calendar, i5, (byte) 0));
        uz7 uz7Var3 = new uz7(context, k0cVar);
        uz7Var3.setContentDescriptionCallback(new vb((byte) 1));
        uz7Var3.setWrapSelectorWheel(true);
        uz7Var3.setAllItemsCount(24);
        uz7Var3.setItemCount(5);
        uz7Var3.setTextColor(i3);
        uz7Var3.setTextOffset(bm.M(10.0f));
        uz7Var3.setMinValue(0);
        uz7Var3.setMaxValue(23);
        uz7Var3.setFormatter(new vg((byte) 15));
        uz7 uz7Var4 = new uz7(context, k0cVar);
        uz7Var4.setContentDescriptionCallback(new vb((byte) 2));
        uz7Var4.setWrapSelectorWheel(true);
        uz7Var4.setAllItemsCount(60);
        uz7Var4.setItemCount(5);
        uz7Var4.setTextColor(i3);
        uz7Var4.setTextOffset(-bm.M(10.0f));
        uz7Var4.setMinValue(0);
        uz7Var4.setMaxValue(59);
        uz7Var4.setValue(0);
        uz7Var4.setFormatter(new vg((byte) 16));
        calendar.setTimeInMillis(currentTimeMillis);
        uz7Var4.setValue(calendar.get(12));
        uz7Var3.setValue(calendar.get(11));
        uz7Var.setValue(calendar.get(5));
        uz7Var2.setValue(calendar.get(2) + 120);
        dxb dxbVar = new dxb(wi6.a0(null, null, 2131742157, "", "").trim(), 16.0f, null);
        dxbVar.o(bm.M(100.0f));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dxbVar.a();
        dxbVar.l(1);
        dxbVar.m(i3);
        dxb dxbVar2 = new dxb(":", 18.0f, null);
        dxbVar2.o(bm.M(100.0f));
        dxbVar2.a();
        dxbVar2.l(1);
        dxbVar2.a.setColor(i3);
        FrameLayout frameLayout = new FrameLayout(context);
        ej ejVar = new ej(context, uz7Var2, uz7Var, uz7Var3, uz7Var4);
        ejVar.setOrientation(1);
        frameLayout.addView(ejVar, n6f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ejVar.addView(frameLayout2, n6f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131745928, null));
        textView.setTextColor(i3);
        xu2.r(textView, 1, 20.0f);
        frameLayout2.addView(textView, n6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new s8((byte) 11));
        h7 h7Var = new h7(context, dxbVar2, uz7Var4);
        h7Var.setOrientation(0);
        h7Var.setWeightSum(1.0f);
        ejVar.addView(h7Var, n6f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        l61 l61Var = new l61(k0cVar, context, true);
        rh rhVar = new rh(l61Var, uz7Var, uz7Var2, uz7Var3, uz7Var4);
        h7Var.addView(uz7Var, n6f.l(0.2f, 0, 270));
        h7Var.addView(uz7Var2, n6f.l(0.4f, 0, 270));
        h7Var.addView(uz7Var3, n6f.l(0.2f, 0, 270));
        h7Var.addView(uz7Var4, n6f.l(0.2f, 0, 270));
        uz7Var.setOnValueChangedListener(rhVar);
        uz7Var2.setOnValueChangedListener(rhVar);
        uz7Var3.setOnValueChangedListener(rhVar);
        uz7Var4.setOnValueChangedListener(rhVar);
        boolean[] zArr = {true};
        l61Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        l61Var.f();
        ejVar.addView(l61Var, n6f.t(-1, 48, 83, 16, 15, 16, 16));
        l61Var.setOnClickListener(new sh(zArr, uz7Var, uz7Var2, uz7Var3, uz7Var4, yu3Var, new int[1], mndVar));
        ry0 ry0Var = (ry0) obj;
        ry0Var.N = frameLayout;
        ry0Var.show();
        ry0Var.setOnDismissListener(new h5(vcVar, zArr, (byte) 4));
        ry0Var.p0(i4);
        ry0Var.G(i4);
        dk.c(l61Var, uz7Var, uz7Var2, uz7Var3, uz7Var4);
    }

    public final void E(d92 d92Var) {
        int selectionEnd;
        int i = this.V1;
        if (i >= 0 && (selectionEnd = this.W1) >= 0) {
            this.W1 = -1;
            this.V1 = -1;
        } else {
            i = getSelectionStart();
            selectionEnd = getSelectionEnd();
        }
        J(wi6.M0(2131751700, null), wi6.M0(2131743394, null), "http://", true, this.d2, new k01(this, i, selectionEnd, d92Var));
    }

    public final boolean I(int i) {
        int selectionEnd;
        k0c k0cVar;
        int selectionEnd2;
        if (i == 2131296505) {
            B(null);
            return true;
        } else if (i == 2131296493) {
            ?? obj = new Object();
            obj.a |= 1;
            B(new hzb(obj, 0));
            return true;
        } else if (i == 2131296499) {
            ?? obj2 = new Object();
            obj2.a |= 2;
            B(new hzb(obj2, 0));
            return true;
        } else if (i == 2131296501) {
            ?? obj3 = new Object();
            obj3.a |= 4;
            B(new hzb(obj3, 0));
            return true;
        } else if (i == 2131296500) {
            E(null);
            return true;
        } else if (i == 2131296511) {
            ?? obj4 = new Object();
            obj4.a |= 8;
            B(new hzb(obj4, 0));
            return true;
        } else if (i == 2131296514) {
            ?? obj5 = new Object();
            obj5.a |= 16;
            B(new hzb(obj5, 0));
            return true;
        } else if (i == 2131296510) {
            ?? obj6 = new Object();
            obj6.a |= 256;
            B(new hzb(obj6, 0));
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
            int e = rc9.e(getText(), i2, selectionEnd2, false);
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
            e T = LaunchActivity.T();
            Context context = getContext();
            if (T != null) {
                k0cVar = T.getResourceProvider();
            } else {
                k0cVar = null;
            }
            ?? sz0Var = new sz0(context, null, false, false, 2, k0cVar);
            k0c k0cVar2 = k0cVar;
            sz0Var.X1 = 1;
            sz0Var.Y1 = new String[]{"formal", "neutral", "casual"};
            sz0Var.Z1 = new String[]{"Formal", "Neutral", "Casual"};
            sz0Var.b2 = true;
            sz0Var.c2 = -1;
            ImageView imageView = new ImageView(context);
            sz0Var.O1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231277);
            int i4 = p0c.A6;
            r1c.s(imageView, i4, k0cVar2, PorterDuff.Mode.SRC_ATOP);
            tx9 d0 = p0c.d0(p0c.p1(0.1f, p0c.u0(i4, sz0Var.H0)), 1, -1);
            n1c K = r1c.K(0.1f, i4);
            imageView.setBackground(d0);
            r1c.j(imageView, d0, null, K, k0cVar2);
            sz0Var.k1.addView(imageView, n6f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
            bdf.b(imageView, 0.1f, 1.5f);
            imageView.setOnClickListener(new sgc(sz0Var, (byte) 2));
            String D0 = qgc.D0();
            sz0Var.W1 = D0;
            if (D0 == null) {
                sz0Var.W1 = aic.j();
            }
            sz0Var.B1 = false;
            sz0Var.A1 = bm.M(12.0f);
            int i5 = p0c.U6;
            sz0Var.p0(p0c.u0(i5, sz0Var.H0));
            FrameLayout frameLayout = new FrameLayout(context);
            sz0Var.P1 = frameLayout;
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, p0c.u0(i5, sz0Var.H0)), p0c.u0(i5, sz0Var.H0), p0c.u0(i5, sz0Var.H0)}));
            l61 l61Var = new l61(k0cVar2, context, true);
            l61Var.setRoundRadius(24);
            sz0Var.Q1 = l61Var;
            l61Var.setText(wi6.M0(2131747424, null));
            FrameLayout.LayoutParams d = n6f.d(-1, 48.0f, 119, 12.0f, 6.0f, 12.0f, 12.0f);
            int i6 = d.leftMargin;
            int i7 = sz0Var.s0;
            d.leftMargin = i6 + i7;
            d.rightMargin += i7;
            frameLayout.addView(l61Var, d);
            sz0Var.b.addView(frameLayout, n6f.e(-1, -2, 80));
            int i8 = sz0Var.s0;
            int M = bm.M(66.0f);
            bi9 bi9Var = sz0Var.j1;
            bi9Var.setPadding(i8, 0, i8, M);
            bi9Var.setClipToPadding(false);
            bi9Var.z1();
            bi9Var.setOnItemClickListener(new l0(sz0Var, k0cVar2, (byte) 23));
            qe3 qe3Var = new qe3();
            qe3Var.m = false;
            qe3Var.C = false;
            qe3Var.o(a73.h);
            qe3Var.n(350L);
            bi9Var.setItemAnimator(qe3Var);
            sz0Var.a2.O(false);
            sz0Var.R1 = subSequence;
            e6f.b(subSequence.toString(), new ztb(sz0Var, (byte) 8), new cub((byte) 28), false);
            sz0Var.U1 = new uw3(this, i3, selectionEnd);
            sz0Var.show();
            setSelection(i3, selectionEnd);
            return true;
        }
    }

    public final void J(String str, String str2, String str3, boolean z, boolean z2, yw3 yw3Var) {
        AlertDialog$Builder alertDialog$Builder;
        String str4;
        int i;
        CharSequence charSequence;
        k0c k0cVar = this.a2;
        if (z2) {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, getContext());
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, getContext());
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        de deVar = alertDialog$Builder2.a;
        deVar.S = str;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final cu0 cu0Var = new cu0(getContext(), (byte) 3);
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        cu0Var.setTextSize(1, 18.0f);
        cu0Var.setText(str4);
        r1c.X(cu0Var, p0c.d5, k0cVar);
        cu0Var.setHintText(str2);
        r1c.l(cu0Var, 35, p0c.F6, k0cVar);
        cu0Var.setSingleLine(true);
        cu0Var.setFocusable(true);
        cu0Var.setTransformHintToHeader(true);
        r1c.F(cu0Var, p0c.e6, p0c.f6, p0c.j7, k0cVar);
        cu0Var.setImeOptions(6);
        cu0Var.setBackgroundDrawable(null);
        cu0Var.requestFocus();
        cu0Var.setPadding(0, 0, 0, 0);
        r1c.C(cu0Var, p0c.fg, k0cVar);
        r1c.l(cu0Var, 36, p0c.gg, k0cVar);
        frameLayout.addView(cu0Var, n6f.e(-1, -1, 119));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(bm.o());
        textView.setText(wi6.M0(2131747028, null));
        textView.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView.setGravity(17);
        int i2 = p0c.i6;
        int u0 = p0c.u0(i2, k0cVar);
        r1c.X(textView, i2, k0cVar);
        int M = bm.M(6.0f);
        int p1 = p0c.p1(0.12f, u0);
        int p12 = p0c.p1(0.15f, u0);
        tx9 h0 = p0c.h0(M, M, M, M, p1, p12, p12);
        n1c K = r1c.K(0.12f, i2);
        n1c K2 = r1c.K(0.15f, i2);
        textView.setBackground(h0);
        r1c.j(textView, h0, K, K2, k0cVar);
        bdf.b(textView, 0.1f, 1.5f);
        frameLayout.addView(textView, n6f.d(-2, 26.0f, 21, 0.0f, 0.0f, 24.0f, 3.0f));
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        oi7 oi7Var = new oi7(this, z, cu0Var, str4, textView, (byte) 10);
        textView.setOnClickListener(new c0(this, cu0Var, oi7Var, (byte) 27));
        cu0Var.addTextChangedListener(new d7(oi7Var, (byte) 18));
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (z && TextUtils.equals(str4, "http://") && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            try {
                charSequence = clipboardManager.getPrimaryClip().getItemAt(0).coerceToText(getContext());
            } catch (Exception e) {
                zf4.g(e, true);
                charSequence = null;
            }
            if (charSequence != null) {
                cu0Var.setText(charSequence);
                cu0Var.setSelection(0, cu0Var.getText().length());
            }
        }
        oi7Var.run();
        alertDialog$Builder2.n(frameLayout);
        alertDialog$Builder2.j(wi6.M0(2131747424, null), new g92(yw3Var, cu0Var, (byte) 28));
        alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
        if (z2) {
            this.c2 = deVar;
            deVar.setOnDismissListener(new o1(this, (byte) 19));
            this.c2.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    cu0 cu0Var2 = cu0Var;
                    switch (b) {
                        case 0:
                            cu0Var2.requestFocus();
                            bm.I3(cu0Var2);
                            return;
                        default:
                            cu0Var2.requestFocus();
                            bm.I3(cu0Var2);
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
                    cu0 cu0Var2 = cu0Var;
                    switch (b) {
                        case 0:
                            cu0Var2.requestFocus();
                            bm.I3(cu0Var2);
                            return;
                        default:
                            cu0Var2.requestFocus();
                            bm.I3(cu0Var2);
                            return;
                    }
                }
            });
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cu0Var.getLayoutParams();
        if (marginLayoutParams != null) {
            if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
            }
            int M2 = bm.M(24.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
            marginLayoutParams.height = bm.M(36.0f);
            cu0Var.setLayoutParams(marginLayoutParams);
        }
        cu0Var.setSelection(0, cu0Var.getText().length());
    }

    public void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3 && i2 < (min = Math.min(i3, text.length()))) {
            ?? obj = new Object();
            obj.a = i;
            uz6.f(new hzb(obj, 0), i2, min, text, true);
            if ((i & 256) != 0) {
                h();
            }
            xw3 xw3Var = this.U1;
            if (xw3Var != null) {
                xw3Var.p();
            }
        }
    }

    public void b(int i, int i2, int i3) {
        hzb[] hzbVarArr;
        Editable text = getText();
        if (text != null && i2 >= 0 && i3 >= 0 && i2 < i3) {
            int min = Math.min(i3, text.length());
            int i4 = i & 256;
            if (i4 != 0) {
                i |= 512;
            }
            for (hzb hzbVar : (hzb[]) text.getSpans(i2, min, hzb.class)) {
                gzb gzbVar = hzbVar.b;
                int i5 = gzbVar.a;
                if ((i5 & i) != 0) {
                    int spanStart = text.getSpanStart(hzbVar);
                    int spanEnd = text.getSpanEnd(hzbVar);
                    text.removeSpan(hzbVar);
                    if (spanStart < i2) {
                        text.setSpan(new hzb(new gzb(gzbVar), 0), spanStart, i2, 33);
                    }
                    if (spanEnd > min) {
                        text.setSpan(new hzb(new gzb(gzbVar), 0), min, spanEnd, 33);
                    }
                    int max = Math.max(spanStart, i2);
                    int min2 = Math.min(spanEnd, min);
                    int i6 = i5 & (~i);
                    if (i6 != 0 && max < min2) {
                        gzb gzbVar2 = new gzb(gzbVar);
                        gzbVar2.a = i6;
                        text.setSpan(new hzb(gzbVar2, 0), max, min2, 33);
                    }
                }
            }
            if (i4 != 0) {
                h();
            }
            xw3 xw3Var = this.U1;
            if (xw3Var != null) {
                xw3Var.p();
            }
        }
    }

    public int c(int i, int i2) {
        Editable text = getText();
        if (text != null) {
            int max = Math.max(0, i);
            int min = Math.min(i2, text.length());
            if (max >= 0 && min >= 0 && max < min) {
                hzb[] hzbVarArr = (hzb[]) text.getSpans(max, min, hzb.class);
                int i3 = 0;
                for (int i4 = 0; i4 < 8; i4++) {
                    int i5 = e2[i4];
                    int i6 = max;
                    boolean z = true;
                    while (z && i6 < min) {
                        z = false;
                        for (int i7 = 0; i7 < hzbVarArr.length; i7++) {
                            hzb hzbVar = hzbVarArr[i7];
                            int i8 = hzbVar.b.a;
                            if ((i8 & 512) != 0) {
                                i8 |= 256;
                            }
                            if ((i8 & i5) != 0) {
                                int spanStart = text.getSpanStart(hzbVar);
                                int spanEnd = text.getSpanEnd(hzbVarArr[i7]);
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
            int u0 = p0c.u0(p0c.Dd, this.a2);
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
            v4Var.b(new s4(2131296510, wi6.M0(2131744743, null)));
            v4Var.b(new s4(2131296493, wi6.M0(2131753658, null)));
            v4Var.b(new s4(2131296499, wi6.M0(2131748759, null)));
            v4Var.b(new s4(2131296501, wi6.M0(2131748012, null)));
            v4Var.b(new s4(2131296511, wi6.M0(2131743914, null)));
            v4Var.b(new s4(2131296514, wi6.M0(2131743366, null)));
            v4Var.b(new s4(2131296500, wi6.M0(2131751700, null)));
            v4Var.b(new s4(2131296505, wi6.M0(2131745929, null)));
            v4Var.b(new s4(2131296495, wi6.M0(2131750541, null)));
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
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vz2.a(primaryClip.getItemAt(0).getHtmlText()));
                    sy3.m(spannableStringBuilder, getPaint().getFontMetricsInt(), false, null, 0);
                    bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                    if (bnVarArr != null) {
                        for (bn bnVar : bnVarArr) {
                            bnVar.applyFontMetrics(getPaint().getFontMetricsInt(), qm.f());
                        }
                    }
                    int max = Math.max(0, getSelectionStart());
                    int min = Math.min(getText().length(), getSelectionEnd());
                    qc9[] qc9VarArr = (qc9[]) getText().getSpans(max, min, qc9.class);
                    if (qc9VarArr != null && qc9VarArr.length > 0) {
                        qc9[] qc9VarArr2 = (qc9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qc9.class);
                        for (int i2 = 0; i2 < qc9VarArr2.length; i2++) {
                            spannableStringBuilder.removeSpan(qc9VarArr2[i2]);
                            spannableStringBuilder.removeSpan(qc9VarArr2[i2].a);
                        }
                    } else {
                        rc9.c(spannableStringBuilder);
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
                    yo4 yo4Var = this.Z0;
                    if (yo4Var != null) {
                        yo4Var.finish();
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

    public void setDelegate(xw3 xw3Var) {
        this.U1 = xw3Var;
    }

    @Override
    public void setHintColor(int i) {
        super.setHintColor(i);
        this.T1 = i;
        invalidate();
    }

    public void setRightText(CharSequence charSequence) {
        this.P1 = new dxb(charSequence, 16.0f, getTypeface());
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new tw3(new ww3(this, callback), callback, (byte) 1));
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new tw3(new ww3(this, callback), callback, (byte) 1), i);
    }

    public void F() {
    }

    public void G() {
    }

    public void H(int i, int i2) {
    }
}
