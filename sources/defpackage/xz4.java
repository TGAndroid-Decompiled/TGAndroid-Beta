package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xz4 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public sca G;
    public w41 H;
    public s35 I;
    public final int a;
    public final uh9 b;
    public final xh0 c;
    public final wue d;
    public final int e;
    public final g88 f;
    public final FrameLayout g;
    public final tz4 h;
    public final h05 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final sca r;
    public final sca s;
    public final sca t;
    public final sca u;
    public final sca v;
    public final vz4 w;
    public final ao4 x;
    public String z;
    public String y = "";
    public boolean E = true;
    public final oz4 J = new oz4(this, (byte) 5);

    public xz4(uh9 uh9Var, xh0 xh0Var, wue wueVar, g88 g88Var) {
        ej4 ej4Var = new ej4(this, (byte) 4);
        this.b = uh9Var;
        this.c = xh0Var;
        this.d = wueVar;
        int currentAccount = uh9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = g88Var;
        Activity parentActivity = uh9Var.getParentActivity();
        hn0 m = u3h.m(wueVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = pm.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(pm.M(58.0f));
        cn0 c = xh0Var.d.c(frameLayout, u3h.m(wueVar), false);
        c.s(pm.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        this.k = b(parentActivity, 2131232791);
        this.l = b(parentActivity, 2131231968);
        linearLayout.addView(this.k, g2i.r(-2, -2, 5));
        linearLayout.addView(this.l, g2i.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, g2i.c(-1.0f, -2));
        u8i.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final xz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                xz4 xz4Var = this.b;
                switch (b) {
                    case 0:
                        uh9 uh9Var2 = xz4Var.b;
                        yoa simpleMenuOverlay = uh9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) xz4Var.r.b).isAttachedToWindow()) {
                            wx5 K = wx5.K(uh9Var2, (LinearLayout) xz4Var.r.b);
                            final uh9 uh9Var3 = (uh9) xz4Var.f.b;
                            kh9 kh9Var = uh9Var3.d;
                            jh9 jh9Var = kh9Var.s;
                            jh9 jh9Var2 = jh9.b;
                            jh9[] jh9VarArr = {jh9.d, jh9Var2, jh9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                jh9 jh9Var3 = jh9VarArr[i2];
                                int i3 = i;
                                if (jh9Var != jh9Var3 && (jh9Var3 != jh9Var2 || jh9Var != jh9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e49(uh9Var3, jh9Var3, (byte) 26), rf6.M0(jh9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((kh9Var.f() ? 1 : 0) + (kh9Var.g() ? 1 : 0) + (kh9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final yy8 yy8Var = new yy8(uh9Var3, K, c8VarArr, (byte) 7);
                                if (kh9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749301, null), kh9Var.v);
                                    c8VarArr[b4] = K.B();
                                }
                                if (kh9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r3;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749303, null), kh9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (kh9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749300, null), kh9Var.w);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = xz4Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(xz4Var, (LinearLayout) xz4Var.r.b, simpleMenuOverlay);
                                    xz4Var.H = w41Var;
                                }
                                K.p = new hy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xz4Var.c(xz4Var.s, 1);
                        return;
                    case 2:
                        xz4Var.c(xz4Var.t, 2);
                        return;
                    case 3:
                        xz4Var.c(xz4Var.u, 3);
                        return;
                    case 4:
                        xz4Var.c(xz4Var.v, 4);
                        return;
                    case 5:
                        wue wueVar2 = xz4Var.d;
                        FrameLayout frameLayout2 = xz4Var.g;
                        uh9 uh9Var4 = xz4Var.b;
                        if (!xz4Var.m.hasFocus()) {
                            wx5 K2 = wx5.K(uh9Var4, frameLayout2);
                            K2.b(2131231662, rf6.M0(2131749606, null), new oz4(xz4Var, (byte) 2), false);
                            K2.b(2131232513, rf6.M0(2131749607, null), new oz4(xz4Var, (byte) 3), false);
                            s35 s35Var = xz4Var.I;
                            if (s35Var == null) {
                                s35Var = new s35(xz4Var.c, new wz4(u3h.m(wueVar2)), wueVar2, pm.M(6.0f));
                                xz4Var.I = s35Var;
                            }
                            if (!s35Var.e(frameLayout2, xz4Var.j, uh9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        xz4Var.j();
                        xz4Var.g();
                        pm.x1(xz4Var.m);
                        ((uh9) xz4Var.f.b).f0();
                        return;
                    default:
                        int length = xz4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = xz4Var.m;
                        if (length > 0) {
                            editTextBoldCursor.setText("");
                            return;
                        }
                        pm.x1(editTextBoldCursor);
                        xz4Var.g();
                        return;
                }
            }
        });
        this.g = frameLayout;
        tz4 tz4Var = new tz4(this, parentActivity, ceil);
        en0 en0Var = xh0Var.c;
        cn0 c2 = en0Var.c(tz4Var, u3h.m(wueVar), false);
        c2.s(pm.M(18.0f));
        c2.r(ceil);
        tz4Var.setBackground(c2);
        tz4Var.setOrientation(1);
        tz4Var.setPadding(pm.M(7.0f) + ceil, pm.M(4.0f) + ceil, ceil, pm.M(7.0f) + ceil);
        tz4Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(2131232536);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, g2i.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(rf6.M0(2131749604, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 1));
        editTextBoldCursor.setOnEditorActionListener(new u6(this, (byte) 13));
        editTextBoldCursor.setOnFocusChangeListener(new sz4(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, g2i.d(-1, -1.0f, 119, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(pm.o());
        this.n.setGravity(17);
        this.n.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.n.setText(rf6.M0(2131752024, null));
        this.n.setVisibility(8);
        u8i.a(this.n);
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final xz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                xz4 xz4Var = this.b;
                switch (b) {
                    case 0:
                        uh9 uh9Var2 = xz4Var.b;
                        yoa simpleMenuOverlay = uh9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) xz4Var.r.b).isAttachedToWindow()) {
                            wx5 K = wx5.K(uh9Var2, (LinearLayout) xz4Var.r.b);
                            final uh9 uh9Var3 = (uh9) xz4Var.f.b;
                            kh9 kh9Var = uh9Var3.d;
                            jh9 jh9Var = kh9Var.s;
                            jh9 jh9Var2 = jh9.b;
                            jh9[] jh9VarArr = {jh9.d, jh9Var2, jh9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                jh9 jh9Var3 = jh9VarArr[i2];
                                int i3 = i;
                                if (jh9Var != jh9Var3 && (jh9Var3 != jh9Var2 || jh9Var != jh9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e49(uh9Var3, jh9Var3, (byte) 26), rf6.M0(jh9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((kh9Var.f() ? 1 : 0) + (kh9Var.g() ? 1 : 0) + (kh9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final yy8 yy8Var = new yy8(uh9Var3, K, c8VarArr, (byte) 7);
                                if (kh9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749301, null), kh9Var.v);
                                    c8VarArr[b4] = K.B();
                                }
                                if (kh9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749303, null), kh9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (kh9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749300, null), kh9Var.w);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = xz4Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(xz4Var, (LinearLayout) xz4Var.r.b, simpleMenuOverlay);
                                    xz4Var.H = w41Var;
                                }
                                K.p = new hy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xz4Var.c(xz4Var.s, 1);
                        return;
                    case 2:
                        xz4Var.c(xz4Var.t, 2);
                        return;
                    case 3:
                        xz4Var.c(xz4Var.u, 3);
                        return;
                    case 4:
                        xz4Var.c(xz4Var.v, 4);
                        return;
                    case 5:
                        wue wueVar2 = xz4Var.d;
                        FrameLayout frameLayout22 = xz4Var.g;
                        uh9 uh9Var4 = xz4Var.b;
                        if (!xz4Var.m.hasFocus()) {
                            wx5 K2 = wx5.K(uh9Var4, frameLayout22);
                            K2.b(2131231662, rf6.M0(2131749606, null), new oz4(xz4Var, (byte) 2), false);
                            K2.b(2131232513, rf6.M0(2131749607, null), new oz4(xz4Var, (byte) 3), false);
                            s35 s35Var = xz4Var.I;
                            if (s35Var == null) {
                                s35Var = new s35(xz4Var.c, new wz4(u3h.m(wueVar2)), wueVar2, pm.M(6.0f));
                                xz4Var.I = s35Var;
                            }
                            if (!s35Var.e(frameLayout22, xz4Var.j, uh9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        xz4Var.j();
                        xz4Var.g();
                        pm.x1(xz4Var.m);
                        ((uh9) xz4Var.f.b).f0();
                        return;
                    default:
                        int length = xz4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = xz4Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        pm.x1(editTextBoldCursor2);
                        xz4Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.n, g2i.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = pm.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(pm.M(18.66f), 0, pm.M(6.0f), 0);
        this.o.setContentDescription(rf6.M0(2131752022, null));
        this.o.setVisibility(8);
        this.o.setOnClickListener(new View.OnClickListener(this) {
            public final xz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                xz4 xz4Var = this.b;
                switch (b) {
                    case 0:
                        uh9 uh9Var2 = xz4Var.b;
                        yoa simpleMenuOverlay = uh9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) xz4Var.r.b).isAttachedToWindow()) {
                            wx5 K = wx5.K(uh9Var2, (LinearLayout) xz4Var.r.b);
                            final uh9 uh9Var3 = (uh9) xz4Var.f.b;
                            kh9 kh9Var = uh9Var3.d;
                            jh9 jh9Var = kh9Var.s;
                            jh9 jh9Var2 = jh9.b;
                            jh9[] jh9VarArr = {jh9.d, jh9Var2, jh9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                jh9 jh9Var3 = jh9VarArr[i2];
                                int i3 = i;
                                if (jh9Var != jh9Var3 && (jh9Var3 != jh9Var2 || jh9Var != jh9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e49(uh9Var3, jh9Var3, (byte) 26), rf6.M0(jh9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((kh9Var.f() ? 1 : 0) + (kh9Var.g() ? 1 : 0) + (kh9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final yy8 yy8Var = new yy8(uh9Var3, K, c8VarArr, (byte) 7);
                                if (kh9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749301, null), kh9Var.v);
                                    c8VarArr[b4] = K.B();
                                }
                                if (kh9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749303, null), kh9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (kh9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749300, null), kh9Var.w);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = xz4Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(xz4Var, (LinearLayout) xz4Var.r.b, simpleMenuOverlay);
                                    xz4Var.H = w41Var;
                                }
                                K.p = new hy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xz4Var.c(xz4Var.s, 1);
                        return;
                    case 2:
                        xz4Var.c(xz4Var.t, 2);
                        return;
                    case 3:
                        xz4Var.c(xz4Var.u, 3);
                        return;
                    case 4:
                        xz4Var.c(xz4Var.v, 4);
                        return;
                    case 5:
                        wue wueVar2 = xz4Var.d;
                        FrameLayout frameLayout22 = xz4Var.g;
                        uh9 uh9Var4 = xz4Var.b;
                        if (!xz4Var.m.hasFocus()) {
                            wx5 K2 = wx5.K(uh9Var4, frameLayout22);
                            K2.b(2131231662, rf6.M0(2131749606, null), new oz4(xz4Var, (byte) 2), false);
                            K2.b(2131232513, rf6.M0(2131749607, null), new oz4(xz4Var, (byte) 3), false);
                            s35 s35Var = xz4Var.I;
                            if (s35Var == null) {
                                s35Var = new s35(xz4Var.c, new wz4(u3h.m(wueVar2)), wueVar2, pm.M(6.0f));
                                xz4Var.I = s35Var;
                            }
                            if (!s35Var.e(frameLayout22, xz4Var.j, uh9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        xz4Var.j();
                        xz4Var.g();
                        pm.x1(xz4Var.m);
                        ((uh9) xz4Var.f.b).f0();
                        return;
                    default:
                        int length = xz4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = xz4Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        pm.x1(editTextBoldCursor2);
                        xz4Var.g();
                        return;
                }
            }
        });
        frameLayout2.addView(this.o, g2i.e(54, 40, 21));
        frameLayout2.setOnClickListener(new j(editTextBoldCursor, (byte) 1));
        tz4Var.addView(frameLayout2, g2i.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout n = of4.n(parentActivity, 0);
        this.r = e(parentActivity, 2131231963, rf6.M0(2131745670, null), false);
        this.s = e(parentActivity, 0, rf6.M0(2131749894, null), true);
        this.t = e(parentActivity, 0, rf6.M0(2131749890, null), true);
        this.u = e(parentActivity, 0, rf6.M0(2131749898, null), true);
        this.v = e(parentActivity, 0, rf6.M0(2131749886, null), true);
        ((LinearLayout) this.r.b).setOnClickListener(new View.OnClickListener(this) {
            public final xz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                xz4 xz4Var = this.b;
                switch (b) {
                    case 0:
                        uh9 uh9Var2 = xz4Var.b;
                        yoa simpleMenuOverlay = uh9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) xz4Var.r.b).isAttachedToWindow()) {
                            wx5 K = wx5.K(uh9Var2, (LinearLayout) xz4Var.r.b);
                            final uh9 uh9Var3 = (uh9) xz4Var.f.b;
                            kh9 kh9Var = uh9Var3.d;
                            jh9 jh9Var = kh9Var.s;
                            jh9 jh9Var2 = jh9.b;
                            jh9[] jh9VarArr = {jh9.d, jh9Var2, jh9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                jh9 jh9Var3 = jh9VarArr[i2];
                                int i3 = i;
                                if (jh9Var != jh9Var3 && (jh9Var3 != jh9Var2 || jh9Var != jh9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e49(uh9Var3, jh9Var3, (byte) 26), rf6.M0(jh9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((kh9Var.f() ? 1 : 0) + (kh9Var.g() ? 1 : 0) + (kh9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final yy8 yy8Var = new yy8(uh9Var3, K, c8VarArr, (byte) 7);
                                if (kh9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749301, null), kh9Var.v);
                                    c8VarArr[b4] = K.B();
                                }
                                if (kh9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749303, null), kh9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (kh9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749300, null), kh9Var.w);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = xz4Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(xz4Var, (LinearLayout) xz4Var.r.b, simpleMenuOverlay);
                                    xz4Var.H = w41Var;
                                }
                                K.p = new hy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xz4Var.c(xz4Var.s, 1);
                        return;
                    case 2:
                        xz4Var.c(xz4Var.t, 2);
                        return;
                    case 3:
                        xz4Var.c(xz4Var.u, 3);
                        return;
                    case 4:
                        xz4Var.c(xz4Var.v, 4);
                        return;
                    case 5:
                        wue wueVar2 = xz4Var.d;
                        FrameLayout frameLayout22 = xz4Var.g;
                        uh9 uh9Var4 = xz4Var.b;
                        if (!xz4Var.m.hasFocus()) {
                            wx5 K2 = wx5.K(uh9Var4, frameLayout22);
                            K2.b(2131231662, rf6.M0(2131749606, null), new oz4(xz4Var, (byte) 2), false);
                            K2.b(2131232513, rf6.M0(2131749607, null), new oz4(xz4Var, (byte) 3), false);
                            s35 s35Var = xz4Var.I;
                            if (s35Var == null) {
                                s35Var = new s35(xz4Var.c, new wz4(u3h.m(wueVar2)), wueVar2, pm.M(6.0f));
                                xz4Var.I = s35Var;
                            }
                            if (!s35Var.e(frameLayout22, xz4Var.j, uh9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        xz4Var.j();
                        xz4Var.g();
                        pm.x1(xz4Var.m);
                        ((uh9) xz4Var.f.b).f0();
                        return;
                    default:
                        int length = xz4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = xz4Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        pm.x1(editTextBoldCursor2);
                        xz4Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.s.b).setOnClickListener(new View.OnClickListener(this) {
            public final xz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                xz4 xz4Var = this.b;
                switch (b) {
                    case 0:
                        uh9 uh9Var2 = xz4Var.b;
                        yoa simpleMenuOverlay = uh9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) xz4Var.r.b).isAttachedToWindow()) {
                            wx5 K = wx5.K(uh9Var2, (LinearLayout) xz4Var.r.b);
                            final uh9 uh9Var3 = (uh9) xz4Var.f.b;
                            kh9 kh9Var = uh9Var3.d;
                            jh9 jh9Var = kh9Var.s;
                            jh9 jh9Var2 = jh9.b;
                            jh9[] jh9VarArr = {jh9.d, jh9Var2, jh9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                jh9 jh9Var3 = jh9VarArr[i2];
                                int i3 = i;
                                if (jh9Var != jh9Var3 && (jh9Var3 != jh9Var2 || jh9Var != jh9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e49(uh9Var3, jh9Var3, (byte) 26), rf6.M0(jh9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((kh9Var.f() ? 1 : 0) + (kh9Var.g() ? 1 : 0) + (kh9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final yy8 yy8Var = new yy8(uh9Var3, K, c8VarArr, (byte) 7);
                                if (kh9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749301, null), kh9Var.v);
                                    c8VarArr[b4] = K.B();
                                }
                                if (kh9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749303, null), kh9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (kh9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749300, null), kh9Var.w);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = xz4Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(xz4Var, (LinearLayout) xz4Var.r.b, simpleMenuOverlay);
                                    xz4Var.H = w41Var;
                                }
                                K.p = new hy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xz4Var.c(xz4Var.s, 1);
                        return;
                    case 2:
                        xz4Var.c(xz4Var.t, 2);
                        return;
                    case 3:
                        xz4Var.c(xz4Var.u, 3);
                        return;
                    case 4:
                        xz4Var.c(xz4Var.v, 4);
                        return;
                    case 5:
                        wue wueVar2 = xz4Var.d;
                        FrameLayout frameLayout22 = xz4Var.g;
                        uh9 uh9Var4 = xz4Var.b;
                        if (!xz4Var.m.hasFocus()) {
                            wx5 K2 = wx5.K(uh9Var4, frameLayout22);
                            K2.b(2131231662, rf6.M0(2131749606, null), new oz4(xz4Var, (byte) 2), false);
                            K2.b(2131232513, rf6.M0(2131749607, null), new oz4(xz4Var, (byte) 3), false);
                            s35 s35Var = xz4Var.I;
                            if (s35Var == null) {
                                s35Var = new s35(xz4Var.c, new wz4(u3h.m(wueVar2)), wueVar2, pm.M(6.0f));
                                xz4Var.I = s35Var;
                            }
                            if (!s35Var.e(frameLayout22, xz4Var.j, uh9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        xz4Var.j();
                        xz4Var.g();
                        pm.x1(xz4Var.m);
                        ((uh9) xz4Var.f.b).f0();
                        return;
                    default:
                        int length = xz4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = xz4Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        pm.x1(editTextBoldCursor2);
                        xz4Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.t.b).setOnClickListener(new View.OnClickListener(this) {
            public final xz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                xz4 xz4Var = this.b;
                switch (b) {
                    case 0:
                        uh9 uh9Var2 = xz4Var.b;
                        yoa simpleMenuOverlay = uh9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) xz4Var.r.b).isAttachedToWindow()) {
                            wx5 K = wx5.K(uh9Var2, (LinearLayout) xz4Var.r.b);
                            final uh9 uh9Var3 = (uh9) xz4Var.f.b;
                            kh9 kh9Var = uh9Var3.d;
                            jh9 jh9Var = kh9Var.s;
                            jh9 jh9Var2 = jh9.b;
                            jh9[] jh9VarArr = {jh9.d, jh9Var2, jh9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                jh9 jh9Var3 = jh9VarArr[i2];
                                int i3 = i;
                                if (jh9Var != jh9Var3 && (jh9Var3 != jh9Var2 || jh9Var != jh9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e49(uh9Var3, jh9Var3, (byte) 26), rf6.M0(jh9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((kh9Var.f() ? 1 : 0) + (kh9Var.g() ? 1 : 0) + (kh9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final yy8 yy8Var = new yy8(uh9Var3, K, c8VarArr, (byte) 7);
                                if (kh9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749301, null), kh9Var.v);
                                    c8VarArr[b4] = K.B();
                                }
                                if (kh9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749303, null), kh9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (kh9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749300, null), kh9Var.w);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = xz4Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(xz4Var, (LinearLayout) xz4Var.r.b, simpleMenuOverlay);
                                    xz4Var.H = w41Var;
                                }
                                K.p = new hy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xz4Var.c(xz4Var.s, 1);
                        return;
                    case 2:
                        xz4Var.c(xz4Var.t, 2);
                        return;
                    case 3:
                        xz4Var.c(xz4Var.u, 3);
                        return;
                    case 4:
                        xz4Var.c(xz4Var.v, 4);
                        return;
                    case 5:
                        wue wueVar2 = xz4Var.d;
                        FrameLayout frameLayout22 = xz4Var.g;
                        uh9 uh9Var4 = xz4Var.b;
                        if (!xz4Var.m.hasFocus()) {
                            wx5 K2 = wx5.K(uh9Var4, frameLayout22);
                            K2.b(2131231662, rf6.M0(2131749606, null), new oz4(xz4Var, (byte) 2), false);
                            K2.b(2131232513, rf6.M0(2131749607, null), new oz4(xz4Var, (byte) 3), false);
                            s35 s35Var = xz4Var.I;
                            if (s35Var == null) {
                                s35Var = new s35(xz4Var.c, new wz4(u3h.m(wueVar2)), wueVar2, pm.M(6.0f));
                                xz4Var.I = s35Var;
                            }
                            if (!s35Var.e(frameLayout22, xz4Var.j, uh9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        xz4Var.j();
                        xz4Var.g();
                        pm.x1(xz4Var.m);
                        ((uh9) xz4Var.f.b).f0();
                        return;
                    default:
                        int length = xz4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = xz4Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        pm.x1(editTextBoldCursor2);
                        xz4Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.u.b).setOnClickListener(new View.OnClickListener(this) {
            public final xz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                xz4 xz4Var = this.b;
                switch (b) {
                    case 0:
                        uh9 uh9Var2 = xz4Var.b;
                        yoa simpleMenuOverlay = uh9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) xz4Var.r.b).isAttachedToWindow()) {
                            wx5 K = wx5.K(uh9Var2, (LinearLayout) xz4Var.r.b);
                            final uh9 uh9Var3 = (uh9) xz4Var.f.b;
                            kh9 kh9Var = uh9Var3.d;
                            jh9 jh9Var = kh9Var.s;
                            jh9 jh9Var2 = jh9.b;
                            jh9[] jh9VarArr = {jh9.d, jh9Var2, jh9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                jh9 jh9Var3 = jh9VarArr[i2];
                                int i3 = i;
                                if (jh9Var != jh9Var3 && (jh9Var3 != jh9Var2 || jh9Var != jh9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e49(uh9Var3, jh9Var3, (byte) 26), rf6.M0(jh9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((kh9Var.f() ? 1 : 0) + (kh9Var.g() ? 1 : 0) + (kh9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final yy8 yy8Var = new yy8(uh9Var3, K, c8VarArr, (byte) 7);
                                if (kh9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749301, null), kh9Var.v);
                                    c8VarArr[b4] = K.B();
                                }
                                if (kh9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749303, null), kh9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (kh9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749300, null), kh9Var.w);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = xz4Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(xz4Var, (LinearLayout) xz4Var.r.b, simpleMenuOverlay);
                                    xz4Var.H = w41Var;
                                }
                                K.p = new hy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xz4Var.c(xz4Var.s, 1);
                        return;
                    case 2:
                        xz4Var.c(xz4Var.t, 2);
                        return;
                    case 3:
                        xz4Var.c(xz4Var.u, 3);
                        return;
                    case 4:
                        xz4Var.c(xz4Var.v, 4);
                        return;
                    case 5:
                        wue wueVar2 = xz4Var.d;
                        FrameLayout frameLayout22 = xz4Var.g;
                        uh9 uh9Var4 = xz4Var.b;
                        if (!xz4Var.m.hasFocus()) {
                            wx5 K2 = wx5.K(uh9Var4, frameLayout22);
                            K2.b(2131231662, rf6.M0(2131749606, null), new oz4(xz4Var, (byte) 2), false);
                            K2.b(2131232513, rf6.M0(2131749607, null), new oz4(xz4Var, (byte) 3), false);
                            s35 s35Var = xz4Var.I;
                            if (s35Var == null) {
                                s35Var = new s35(xz4Var.c, new wz4(u3h.m(wueVar2)), wueVar2, pm.M(6.0f));
                                xz4Var.I = s35Var;
                            }
                            if (!s35Var.e(frameLayout22, xz4Var.j, uh9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        xz4Var.j();
                        xz4Var.g();
                        pm.x1(xz4Var.m);
                        ((uh9) xz4Var.f.b).f0();
                        return;
                    default:
                        int length = xz4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = xz4Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        pm.x1(editTextBoldCursor2);
                        xz4Var.g();
                        return;
                }
            }
        });
        ((LinearLayout) this.v.b).setOnClickListener(new View.OnClickListener(this) {
            public final xz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z;
                byte b = r2;
                String str = null;
                int i = 3;
                boolean z2 = false;
                byte b2 = 2;
                xz4 xz4Var = this.b;
                switch (b) {
                    case 0:
                        uh9 uh9Var2 = xz4Var.b;
                        yoa simpleMenuOverlay = uh9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) xz4Var.r.b).isAttachedToWindow()) {
                            wx5 K = wx5.K(uh9Var2, (LinearLayout) xz4Var.r.b);
                            final uh9 uh9Var3 = (uh9) xz4Var.f.b;
                            kh9 kh9Var = uh9Var3.d;
                            jh9 jh9Var = kh9Var.s;
                            jh9 jh9Var2 = jh9.b;
                            jh9[] jh9VarArr = {jh9.d, jh9Var2, jh9.e};
                            int i2 = 0;
                            while (i2 < i) {
                                jh9 jh9Var3 = jh9VarArr[i2];
                                int i3 = i;
                                if (jh9Var != jh9Var3 && (jh9Var3 != jh9Var2 || jh9Var != jh9.c)) {
                                    z = z2;
                                } else {
                                    z = true;
                                }
                                byte b3 = b2;
                                K.h(new e49(uh9Var3, jh9Var3, (byte) 26), rf6.M0(jh9Var3.a, str), z);
                                i2++;
                                i = i3;
                                b2 = b3;
                                str = null;
                                z2 = false;
                            }
                            int i4 = i;
                            final byte b4 = b2;
                            if ((kh9Var.f() ? 1 : 0) + (kh9Var.g() ? 1 : 0) + (kh9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final yy8 yy8Var = new yy8(uh9Var3, K, c8VarArr, (byte) 7);
                                if (kh9Var.h()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749301, null), kh9Var.v);
                                    c8VarArr[b4] = K.B();
                                }
                                if (kh9Var.g()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749303, null), kh9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (kh9Var.f()) {
                                    K.h(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = b4;
                                            yy8 yy8Var2 = yy8Var;
                                            uh9 uh9Var4 = uh9Var3;
                                            switch (b5) {
                                                case 0:
                                                    kh9 kh9Var2 = uh9Var4.d;
                                                    kh9Var2.v(kh9Var2.u, !kh9Var2.v, kh9Var2.w);
                                                    yy8Var2.run();
                                                    return;
                                                case 1:
                                                    kh9 kh9Var3 = uh9Var4.d;
                                                    kh9Var3.v(!kh9Var3.u, kh9Var3.v, kh9Var3.w);
                                                    yy8Var2.run();
                                                    return;
                                                default:
                                                    kh9 kh9Var4 = uh9Var4.d;
                                                    kh9Var4.v(kh9Var4.u, kh9Var4.v, !kh9Var4.w);
                                                    yy8Var2.run();
                                                    return;
                                            }
                                        }
                                    }, rf6.M0(2131749300, null), kh9Var.w);
                                    c8VarArr[i4] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = xz4Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(xz4Var, (LinearLayout) xz4Var.r.b, simpleMenuOverlay);
                                    xz4Var.H = w41Var;
                                }
                                K.p = new hy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        xz4Var.c(xz4Var.s, 1);
                        return;
                    case 2:
                        xz4Var.c(xz4Var.t, 2);
                        return;
                    case 3:
                        xz4Var.c(xz4Var.u, 3);
                        return;
                    case 4:
                        xz4Var.c(xz4Var.v, 4);
                        return;
                    case 5:
                        wue wueVar2 = xz4Var.d;
                        FrameLayout frameLayout22 = xz4Var.g;
                        uh9 uh9Var4 = xz4Var.b;
                        if (!xz4Var.m.hasFocus()) {
                            wx5 K2 = wx5.K(uh9Var4, frameLayout22);
                            K2.b(2131231662, rf6.M0(2131749606, null), new oz4(xz4Var, (byte) 2), false);
                            K2.b(2131232513, rf6.M0(2131749607, null), new oz4(xz4Var, (byte) 3), false);
                            s35 s35Var = xz4Var.I;
                            if (s35Var == null) {
                                s35Var = new s35(xz4Var.c, new wz4(u3h.m(wueVar2)), wueVar2, pm.M(6.0f));
                                xz4Var.I = s35Var;
                            }
                            if (!s35Var.e(frameLayout22, xz4Var.j, uh9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        xz4Var.j();
                        xz4Var.g();
                        pm.x1(xz4Var.m);
                        ((uh9) xz4Var.f.b).f0();
                        return;
                    default:
                        int length = xz4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = xz4Var.m;
                        if (length > 0) {
                            editTextBoldCursor2.setText("");
                            return;
                        }
                        pm.x1(editTextBoldCursor2);
                        xz4Var.g();
                        return;
                }
            }
        });
        n.addView((LinearLayout) this.r.b, g2i.o(-2, 28));
        n.addView((LinearLayout) this.s.b, g2i.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        vz4 vz4Var = new vz4(parentActivity, (LinearLayout) this.t.b);
        this.w = vz4Var;
        n.addView(vz4Var, g2i.o(-2, 28));
        n.addView((LinearLayout) this.u.b, g2i.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        n.addView((LinearLayout) this.v.b, g2i.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(n, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, g2i.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(pm.M(32.0f));
        tz4Var.addView(frameLayout3, g2i.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = tz4Var;
        this.x = new ao4(currentAccount);
        h05 h05Var = new h05(parentActivity, wueVar, ej4Var, en0Var, ceil);
        this.i = h05Var;
        h05Var.setVisibility(8);
        Objects.requireNonNull(g88Var);
        h05Var.x = new lj4(g88Var, (byte) 22);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView k = dd8.k(context, 1, 11.0f);
        k.setTypeface(pm.o());
        k.setIncludeFontPadding(false);
        k.setSingleLine();
        k.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, pm.M(13.0f), pm.M(13.0f));
        k.setCompoundDrawables(mutate, null, null, null);
        k.setCompoundDrawablePadding(pm.M(2.0f));
        return k;
    }

    public static String d(String str, int i, String str2, String str3) {
        if (i <= 0) {
            return str;
        }
        if (i == 1 && str2 != null) {
            return str2;
        }
        return rf6.G(i, str3, new Object[0]);
    }

    public static sca e(Context context, int i, String str, boolean z) {
        float f;
        float f2;
        sca scaVar = new sca((byte) 7, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        if (i != 0) {
            f = 9.0f;
        } else {
            f = 11.0f;
        }
        int M = pm.M(f);
        if (z) {
            f2 = 5.0f;
        } else {
            f2 = 10.0f;
        }
        linearLayout.setPadding(M, 0, pm.M(f2), 0);
        if (i != 0) {
            ImageView m = of4.m(context, i);
            m.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(m, g2i.t(16, 16, 16, 0, 0, 6, 0));
            scaVar.c = m;
        }
        f05 f05Var = new f05(context);
        scaVar.d = f05Var;
        f05Var.setTextSize(1, 14.0f);
        f05Var.setTypeface(pm.o());
        f05Var.setText(str);
        linearLayout.addView(f05Var, g2i.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            uz4 uz4Var = new uz4();
            scaVar.e = uz4Var;
            imageView.setImageDrawable(uz4Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, g2i.t(18, 18, 16, 0, 0, 0, 0));
        }
        scaVar.b = linearLayout;
        u8i.b(linearLayout, 0.03f, 1.2f);
        return scaVar;
    }

    public final void a() {
        int i = ave.A6;
        wue wueVar = this.d;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(ave.s6, wueVar);
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextColor(u0);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setTextColor(u0);
        }
        ImageView imageView = this.p;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.setTextColor(u0);
            editTextBoldCursor.setHintTextColor(u02);
            editTextBoldCursor.setCursorColor(ave.u0(ave.xi, wueVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{ave.Z(pm.M(12.0f), ave.q1(0.06f, u0)), ave.W(ave.q1(0.1f, u0), pm.M(12.0f), pm.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) ave.d0(ave.q1(0.1f, u0), 1, -1), pm.M(18.66f), 0, pm.M(6.0f), 0));
            imageView2.invalidate();
        }
        sca[] scaVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            sca scaVar = scaVarArr[i2];
            if (scaVar != null) {
                ((LinearLayout) scaVar.b).setBackground(new LayerDrawable(new Drawable[]{ave.Z(pm.M(14.0f), ave.q1(0.06f, u0)), ave.W(ave.q1(0.1f, u0), pm.M(14.0f), pm.M(14.0f))}));
                ImageView imageView3 = (ImageView) scaVar.c;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((f05) scaVar.d).setTextColor(u0);
                uz4 uz4Var = (uz4) scaVar.e;
                if (uz4Var != null) {
                    Paint paint = uz4Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        uz4Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        h05 h05Var = this.i;
        if (h05Var != null) {
            g05 g05Var = h05Var.n;
            int i4 = ave.A6;
            wue wueVar2 = h05Var.d;
            h05Var.e = ave.u0(i4, wueVar2);
            int u03 = ave.u0(ave.s6, wueVar2);
            h05Var.f = u03;
            h05Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < g05Var.getChildCount(); i5++) {
                View childAt = g05Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(h05Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(h05Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(sca scaVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = scaVar;
        uh9 uh9Var = (uh9) this.f.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        uh9Var.u0(3);
                    }
                } else {
                    uh9Var.u0(2);
                }
            } else {
                uh9Var.w0();
            }
        } else {
            uh9Var.v0();
        }
        this.G = null;
    }

    public final void f() {
        String trim;
        pm.r(this.J);
        String str = this.y;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        uh9 uh9Var = (uh9) this.f.b;
        uh9Var.O = null;
        uh9Var.d.w(trim);
        uh9Var.D0();
    }

    public final void g() {
        View fragmentView = this.b.getFragmentView();
        if (fragmentView != null) {
            fragmentView.setFocusableInTouchMode(true);
            fragmentView.requestFocus();
        }
        this.m.clearFocus();
    }

    public final fwc h(String str) {
        String str2;
        String trim = str.trim();
        int i = 0;
        ArrayList arrayList = l0b.v(this.e, false).H;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fwc fwcVar = (fwc) obj;
            if (fwcVar != null && fwcVar.availability_resale > 0 && (str2 = fwcVar.title) != null && str2.trim().equalsIgnoreCase(trim)) {
                return fwcVar;
            }
        }
        return null;
    }

    public final void i(String str) {
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty() && !trim.equalsIgnoreCase(this.z)) {
                this.z = trim;
                fwc h = h(trim);
                ao4 ao4Var = this.x;
                if (h != null) {
                    ao4Var.e(h.title);
                    ao4Var.a(h.id);
                    return;
                }
                ao4Var.getClass();
                String replace = trim.trim().replace('\n', ' ');
                if (!replace.isEmpty()) {
                    ArrayList d = ao4Var.d();
                    for (int size = d.size() - 1; size >= 0; size--) {
                        if (((String) d.get(size)).equalsIgnoreCase(replace)) {
                            d.remove(size);
                        }
                    }
                    d.add(0, replace);
                    while (d.size() > 10) {
                        of4.w(1, d);
                    }
                    ao4Var.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
                }
            }
        }
    }

    public final void j() {
        oz4 oz4Var = this.J;
        pm.r(oz4Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (!editTextBoldCursor.getText().toString().equals(this.y)) {
            editTextBoldCursor.setText(this.y);
            pm.r(oz4Var);
        }
    }

    public final void k() {
        String str;
        int i = this.e;
        l0b v = l0b.v(i, false);
        l0b v2 = l0b.v(i, true);
        if (!v.e) {
            str = "…";
        } else {
            str = rf6.E(v.m().amount, ',');
        }
        this.k.setText(str);
        boolean z = v2.e;
        TextView textView = this.l;
        if (z) {
            textView.setText(v2.p().o(2).d());
        } else {
            textView.setText("…");
        }
    }

    public final void l() {
        boolean z;
        if (!this.m.hasFocus() && (this.D || this.m.getText().toString().trim().length() > 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.C == z) {
            return;
        }
        this.C = z;
        this.n.animate().cancel();
        TextView textView = this.n;
        if (z) {
            textView.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setScaleX(0.7f);
            this.n.setScaleY(0.7f);
            this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(t43.h).withEndAction(null).start();
            return;
        }
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(t43.h).withEndAction(new oz4(this, (byte) 0)).start();
    }

    public final void m() {
        h05 h05Var;
        byte b;
        h05 h05Var2;
        HashMap hashMap;
        LinearLayout a;
        wf0 wf0Var;
        String lowerCase;
        fwc fwcVar;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        h05 h05Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            ao4 ao4Var = this.x;
            ao4Var.getClass();
            ArrayList arrayList2 = new ArrayList(ao4Var.b().entrySet());
            Collections.sort(arrayList2, new m03((byte) 24));
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            b = 1;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                arrayList3.add((Long) ((Map.Entry) obj2).getKey());
            }
            int size2 = arrayList3.size();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 < size2) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    long longValue = ((Long) obj3).longValue();
                    ?? r15 = l0b.v(this.e, z).H;
                    int size3 = r15.size();
                    int i4 = z;
                    while (true) {
                        if (i4 < size3) {
                            Object obj4 = r15.get(i4);
                            int i5 = i4 + 1;
                            fwcVar = (fwc) obj4;
                            h05Var2 = h05Var3;
                            if (fwcVar != null && fwcVar.id == longValue) {
                                break;
                            }
                            h05Var3 = h05Var2;
                            i4 = i5;
                        } else {
                            h05Var2 = h05Var3;
                            fwcVar = null;
                            break;
                        }
                    }
                    if (fwcVar != null) {
                        i2++;
                        if (i2 > 3) {
                            break;
                        } else if (pyh.b(fwcVar.title, obj)) {
                            ?? obj5 = new Object();
                            obj5.a = fwcVar.id;
                            obj5.b = fwcVar.title;
                            obj5.c = roe.b(fwcVar);
                            arrayList.add(obj5);
                        }
                    }
                    h05Var3 = h05Var2;
                    z = false;
                } else {
                    h05Var2 = h05Var3;
                    break;
                }
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList d = ao4Var.d();
            int size4 = d.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj6 = d.get(i6);
                i6++;
                String str = (String) obj6;
                if (h(str) == null && pyh.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            h05Var = h05Var2;
            ?? r1 = h05Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj7 = arrayList.get(i7);
                i7++;
                e05 e05Var = (e05) obj7;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + e05Var.a;
                arrayList5.add(str2);
                hashMap2.put(str2, e05Var);
            }
            int size6 = arrayList4.size();
            int i8 = 0;
            while (i8 < size6) {
                Object obj8 = arrayList4.get(i8);
                i8++;
                String str3 = (String) obj8;
                if (arrayList5.size() >= 10) {
                    break;
                }
                StringBuilder sb = new StringBuilder("q");
                if (str3 == null) {
                    lowerCase = "";
                } else {
                    lowerCase = str3.toLowerCase(Locale.ROOT);
                }
                sb.append(lowerCase);
                String sb2 = sb.toString();
                if (!hashMap2.containsKey(sb2)) {
                    arrayList5.add(sb2);
                    hashMap2.put(sb2, str3);
                }
            }
            HashMap hashMap3 = new HashMap();
            for (int i9 = 0; i9 < r1.getChildCount(); i9++) {
                hashMap3.put((String) r1.getChildAt(i9).getTag(), r1.getChildAt(i9));
            }
            for (Map.Entry entry : hashMap3.entrySet()) {
                if (!hashMap2.containsKey(entry.getKey())) {
                    View view = (View) entry.getValue();
                    ((HashMap) r1.c).remove(view);
                    if (z2 && view.getWidth() > 0) {
                        view.animate().cancel();
                        int left = view.getLeft();
                        int top = view.getTop();
                        r1.removeView(view);
                        r1.getOverlay().add(view);
                        view.layout(left, top, view.getMeasuredWidth() + left, view.getMeasuredHeight() + top);
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(t43.i).withEndAction(new hh4(r1, view, (byte) 22)).start();
                    } else {
                        r1.removeView(view);
                    }
                }
            }
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String str4 = (String) arrayList5.get(i10);
                View view2 = (View) hashMap3.get(str4);
                if (view2 == null) {
                    Object obj9 = hashMap2.get(str4);
                    if (obj9 instanceof e05) {
                        e05 e05Var2 = (e05) obj9;
                        a = h05Var.a();
                        a.setPadding(pm.M(5.0f), 0, pm.M(12.0f), 0);
                        wf0 wf0Var2 = new wf0(h05Var.getContext());
                        wf0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = e05Var2.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            wf0Var2.k(tq5.c(document), "20_20_firstframe", tq5.d(le4.y(document.thumbs, pm.M(20.0f), false, null, false), document), "20_20", lr3.f(document, ave.U6, 0.3f, null), document);
                            wf0Var = wf0Var2;
                        } else {
                            hashMap = hashMap3;
                            wf0Var = wf0Var2;
                        }
                        a.addView(wf0Var, g2i.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(h05Var.c(e05Var2.b), g2i.r(-2, -2, 16));
                        a.setOnClickListener(new ug3(h05Var, e05Var2, (byte) 21));
                        a.setOnLongClickListener(new u0(h05Var, e05Var2, (byte) 3));
                        a.setContentDescription(e05Var2.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj9;
                        a = h05Var.a();
                        a.addView(h05Var.c(str5), g2i.r(-2, -2, 16));
                        a.setOnClickListener(new ug3(h05Var, str5, (byte) 20));
                        a.setOnLongClickListener(new u0(h05Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    r1.addView(a, Math.min(i10, r1.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((t43) r1.d).start();
                    }
                } else {
                    hashMap = hashMap3;
                    if (r1.indexOfChild(view2) != i10) {
                        r1.removeView(view2);
                        r1.addView(view2, i10);
                    }
                }
                i10++;
                hashMap3 = hashMap;
            }
            r1.b = z2;
            h05Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            h05Var = h05Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        h05Var.animate().cancel();
        if (hasFocus) {
            ((uh9) this.f.b).B0();
            h05Var.setVisibility(0);
            h05Var.setAlpha(0.0f);
            h05Var.setPivotY(0.0f);
            h05Var.setPivotX(h05Var.getWidth() / 2.0f);
            h05Var.setScaleX(0.96f);
            h05Var.setScaleY(0.96f);
            h05Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(t43.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final xz4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = r2;
                    xz4 xz4Var = this.b;
                    switch (b2) {
                        case 0:
                            ((uh9) xz4Var.f.b).B0();
                            return;
                        default:
                            ((uh9) xz4Var.f.b).B0();
                            return;
                    }
                }
            }).withEndAction(null).start();
            return;
        }
        final byte b2 = b;
        h05Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(t43.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final xz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                xz4 xz4Var = this.b;
                switch (b22) {
                    case 0:
                        ((uh9) xz4Var.f.b).B0();
                        return;
                    default:
                        ((uh9) xz4Var.f.b).B0();
                        return;
                }
            }
        }).withEndAction(new oz4(this, (byte) 4)).start();
    }
}
