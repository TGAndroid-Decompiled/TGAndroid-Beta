package org.telegram.ui;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
public class PopupNotificationActivity extends Activity implements r18 {
    public static final int f0 = 0;
    public LinearLayout H;
    public oy8 I;
    public int O;
    public TLRPC.User Q;
    public TLRPC.Chat R;
    public CharSequence T;
    public org.telegram.ui.ActionBar.a a;
    public ChatActivityEnterView b;
    public xf0 c;
    public TextView d;
    public boolean d0;
    public TextView e;
    public FrameLayout f;
    public TextView h;
    public la6 n;
    public ViewGroup r;
    public ViewGroup s;
    public ViewGroup w;
    public LinearLayout x;
    public LinearLayout y;
    public final ArrayList J = new ArrayList();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public VelocityTracker M = null;
    public final ujb[] N = new ujb[5];
    public int P = -1;
    public boolean S = false;
    public ug7 U = null;
    public final ug7[] V = new ug7[3];
    public int W = 0;
    public PowerManager.WakeLock X = null;
    public boolean Y = false;
    public long Z = 0;
    public float a0 = -1.0f;
    public boolean b0 = false;
    public Runnable c0 = null;
    public final ArrayList e0 = new ArrayList();

    public final void a(int i) {
        int M = cm.q.x - cm.M(24.0f);
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
            if (layoutParams.width != M) {
                layoutParams.width = M;
                this.s.setLayoutParams(layoutParams);
            }
            this.s.setTranslationX((-M) + i);
        }
        LinearLayout linearLayout = this.y;
        if (linearLayout != null) {
            linearLayout.setTranslationX((-M) + i);
        }
        ViewGroup viewGroup2 = this.r;
        if (viewGroup2 != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) viewGroup2.getLayoutParams();
            if (layoutParams2.width != M) {
                layoutParams2.width = M;
                this.r.setLayoutParams(layoutParams2);
            }
            this.r.setTranslationX(i);
        }
        LinearLayout linearLayout2 = this.x;
        if (linearLayout2 != null) {
            linearLayout2.setTranslationX(i);
        }
        ViewGroup viewGroup3 = this.w;
        if (viewGroup3 != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) viewGroup3.getLayoutParams();
            if (layoutParams3.width != M) {
                layoutParams3.width = M;
                this.w.setLayoutParams(layoutParams3);
            }
            this.w.setTranslationX(M + i);
        }
        LinearLayout linearLayout3 = this.H;
        if (linearLayout3 != null) {
            linearLayout3.setTranslationX(M + i);
        }
        this.n.invalidate();
    }

    public final void b() {
        TLRPC.User X1;
        ug7 ug7Var = this.U;
        if (ug7Var != null) {
            int i = ug7Var.K1;
            if (this.R != null) {
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(this.R.id));
                if (M0 != null) {
                    this.R = M0;
                    if (this.c != null) {
                        this.c.g(M0, new ld0(this.R));
                    }
                }
            } else if (this.Q != null && (X1 = ep7.s1(i).X1(Long.valueOf(this.Q.id))) != null) {
                this.Q = X1;
                if (this.c != null) {
                    this.c.g(X1, new ld0(0, this.Q));
                }
            }
        }
    }

    public final boolean c() {
        if (this.Y && this.Z < System.currentTimeMillis() - 400) {
            this.Y = false;
            Runnable runnable = this.c0;
            if (runnable != null) {
                runnable.run();
                this.c0 = null;
            }
        }
        return this.Y;
    }

    public final void d() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.getViewTreeObserver().addOnPreDrawListener(new qy8(this, (byte) 0));
        }
        la6 la6Var = this.n;
        if (la6Var != null) {
            la6Var.getViewTreeObserver().addOnPreDrawListener(new qy8(this, (byte) 1));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        ly8 ly8Var;
        ug7 messageObject;
        ly8 ly8Var2;
        ug7 messageObject2;
        ug7 ug7Var;
        if (i == v18.J2) {
            if (i2 == this.P) {
                i();
                finish();
                return;
            }
            return;
        }
        int i3 = 0;
        if (i == v18.i4) {
            if (!this.d0) {
                ArrayList arrayList = this.e0;
                arrayList.clear();
                for (int i4 = 0; i4 < 4; i4++) {
                    if (ztc.h(i4).o()) {
                        arrayList.addAll(t38.n(i4).w);
                    }
                }
                f();
                if (!arrayList.isEmpty()) {
                    for (int i5 = 0; i5 < 3; i5++) {
                        int i6 = (this.W - 1) + i5;
                        if (arrayList.size() == 1 && (i6 < 0 || i6 >= arrayList.size())) {
                            ug7Var = null;
                        } else {
                            if (i6 == -1) {
                                i6 = arrayList.size() - 1;
                            } else if (i6 == arrayList.size()) {
                                i6 = 0;
                            }
                            ug7Var = (ug7) arrayList.get(i6);
                        }
                        if (this.V[i5] != ug7Var) {
                            q(0);
                        }
                    }
                }
            }
        } else if (i == 2) {
            if (this.U != null && i2 == this.P) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i7 = ep7.z5;
                if ((intValue & 1) != 0 || (intValue & 4) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0) {
                    r();
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0) {
                    b();
                }
                if ((intValue & 64) != 0) {
                    CharSequence C1 = ep7.s1(this.U.K1).C1(ug7.B0(this.U.k), 0L, false);
                    CharSequence charSequence = this.T;
                    if (charSequence != null) {
                        if (C1 != null && charSequence.equals(C1)) {
                            return;
                        }
                    } else if (C1 == null) {
                        return;
                    }
                    r();
                }
            }
        } else if (i == v18.h2) {
            Integer num = (Integer) objArr[0];
            la6 la6Var = this.n;
            if (la6Var != null) {
                int childCount = la6Var.getChildCount();
                while (i3 < childCount) {
                    View childAt = this.n.getChildAt(i3);
                    if (((Integer) childAt.getTag()).intValue() == 3 && (messageObject2 = (ly8Var2 = (ly8) childAt.findViewWithTag(300)).getMessageObject()) != null && messageObject2.K1 == i2 && messageObject2.f1() == num.intValue()) {
                        ly8Var2.v();
                        return;
                    }
                    i3++;
                }
            }
        } else if (i == v18.g2) {
            Integer num2 = (Integer) objArr[0];
            la6 la6Var2 = this.n;
            if (la6Var2 != null) {
                int childCount2 = la6Var2.getChildCount();
                while (i3 < childCount2) {
                    View childAt2 = this.n.getChildAt(i3);
                    if (((Integer) childAt2.getTag()).intValue() == 3 && (messageObject = (ly8Var = (ly8) childAt2.findViewWithTag(300)).getMessageObject()) != null && messageObject.K1 == i2 && messageObject.f1() == num2.intValue()) {
                        ly8Var.w();
                        return;
                    }
                    i3++;
                }
            }
        } else if (i == v18.n4) {
            la6 la6Var3 = this.n;
            if (la6Var3 != null) {
                int childCount3 = la6Var3.getChildCount();
                while (i3 < childCount3) {
                    View childAt3 = this.n.getChildAt(i3);
                    if (((Integer) childAt3.getTag()).intValue() == 1 && (textView = (TextView) childAt3.findViewWithTag(301)) != null) {
                        textView.invalidate();
                    }
                    i3++;
                }
            }
        } else if (i == v18.N && i2 == this.P) {
            r();
        }
    }

    public final LinearLayout e(int i, boolean z) {
        int i2;
        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList;
        int i3 = i;
        ArrayList arrayList2 = this.e0;
        LinearLayout linearLayout = null;
        if (arrayList2.size() == 1 && (i3 < 0 || i3 >= arrayList2.size())) {
            return null;
        }
        int i4 = 0;
        if (i3 == -1) {
            i3 = arrayList2.size() - 1;
        } else if (i3 == arrayList2.size()) {
            i3 = 0;
        }
        ug7 ug7Var = (ug7) arrayList2.get(i3);
        TLRPC.Message message = ug7Var.k;
        TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
        if (ug7.B0(message) == 777000 && (replyMarkup instanceof TLRPC.TL_replyInlineMarkup)) {
            ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList3 = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
            int size = arrayList3.size();
            i2 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList3.get(i5);
                int size2 = keyboardInlineButtonRow.buttons.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    if (nzb.c(keyboardInlineButtonRow.buttons.get(i6), TL_keyboard.TL_inlineButtonTypeCallback.class)) {
                        i2++;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        int i7 = ug7Var.K1;
        if (i2 > 0 && (replyMarkup instanceof TLRPC.TL_replyInlineMarkup)) {
            ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList4 = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
            int size3 = arrayList4.size();
            LinearLayout linearLayout2 = null;
            int i8 = 0;
            while (i8 < size3) {
                TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow2 = arrayList4.get(i8);
                int size4 = keyboardInlineButtonRow2.buttons.size();
                int i9 = i4;
                while (i9 < size4) {
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = keyboardInlineButtonRow2.buttons.get(i9);
                    if (nzb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class)) {
                        if (linearLayout2 == null) {
                            linearLayout2 = new LinearLayout(this);
                            linearLayout2.setOrientation(i4);
                            arrayList = arrayList4;
                            m7c.h(j6c.X5, null, linearLayout2);
                            linearLayout2.setWeightSum(100.0f);
                            linearLayout2.setTag("b");
                            linearLayout2.setOnTouchListener(new a72((byte) 17));
                        } else {
                            arrayList = arrayList4;
                        }
                        TextView textView = new TextView(this);
                        textView.setTextSize(1, 16.0f);
                        m7c.X(textView, j6c.h6, null);
                        textView.setTypeface(cm.o());
                        textView.setText(keyboardInlineButton.text.toUpperCase());
                        textView.setTag(keyboardInlineButton);
                        textView.setGravity(17);
                        textView.setBackgroundDrawable(j6c.K0(true));
                        linearLayout2.addView(textView, zdf.l(100.0f / i2, -1, -1));
                        textView.setOnClickListener(new v0(i7, ug7Var));
                    } else {
                        arrayList = arrayList4;
                    }
                    i9++;
                    arrayList4 = arrayList;
                    i4 = 0;
                }
                i8++;
                i4 = 0;
            }
            linearLayout = linearLayout2;
        }
        if (linearLayout != null) {
            int M = cm.q.x - cm.M(24.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            if (z) {
                int i10 = this.W;
                if (i3 == i10) {
                    linearLayout.setTranslationX(0.0f);
                } else if (i3 == i10 - 1) {
                    linearLayout.setTranslationX(-M);
                } else if (i3 == i10 + 1) {
                    linearLayout.setTranslationX(M);
                }
            }
            this.I.addView(linearLayout, layoutParams);
        }
        return linearLayout;
    }

    public final void f() {
        ArrayList arrayList = this.e0;
        if (arrayList.isEmpty()) {
            i();
            finish();
            return;
        }
        if ((this.W != 0 || this.b.N0() || this.b0) && this.U != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ug7 ug7Var = (ug7) arrayList.get(i);
                if (ug7Var.K1 == this.U.K1 && ug7.B0(ug7Var.k) == ug7.B0(this.U.k) && ug7Var.f1() == this.U.f1()) {
                    this.W = i;
                    if (this.b0) {
                        if (i == arrayList.size() - 1) {
                            l(3);
                        } else if (this.W == 1) {
                            l(4);
                        }
                    }
                    this.h.setText(String.format("%d/%d", Integer.valueOf(this.W + 1), Integer.valueOf(arrayList.size())));
                }
            }
        }
        this.W = 0;
        this.U = (ug7) arrayList.get(0);
        q(0);
        this.h.setText(String.format("%d/%d", Integer.valueOf(this.W + 1), Integer.valueOf(arrayList.size())));
    }

    public final android.view.ViewGroup g(int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PopupNotificationActivity.g(int, boolean):android.view.ViewGroup");
    }

    public final void h(Intent intent) {
        boolean z;
        if (intent != null && intent.getBooleanExtra("force", false)) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        this.e0.clear();
        if (this.d0) {
            int i = ztc.w0;
            if (intent != null) {
                i = intent.getIntExtra("currentAccount", i);
            }
            if (!ztc.q(i)) {
                return;
            }
            this.e0.addAll(t38.n(i).x);
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                if (ztc.h(i2).o()) {
                    this.e0.addAll(t38.n(i2).w);
                }
            }
        }
        if (!((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode() && org.telegram.messenger.a.w) {
            getWindow().addFlags(2623488);
            getWindow().clearFlags(2);
        } else {
            getWindow().addFlags(2623490);
        }
        if (this.U == null) {
            this.W = 0;
        }
        f();
    }

    public final void i() {
        if (!this.S) {
            this.S = true;
            if (this.d0) {
                this.e0.clear();
            }
            for (int i = 0; i < 4; i++) {
                v18.f(i).n(this, v18.J2);
                v18.f(i).n(this, 2);
                v18.f(i).n(this, v18.g2);
                v18.f(i).n(this, v18.h2);
                v18.f(i).n(this, v18.N);
            }
            v18.e().n(this, v18.i4);
            v18.e().n(this, v18.n4);
            ChatActivityEnterView chatActivityEnterView = this.b;
            if (chatActivityEnterView != null) {
                chatActivityEnterView.i1();
            }
            if (this.X.isHeld()) {
                this.X.release();
            }
        }
    }

    public final boolean j(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.PopupNotificationActivity.j(android.view.MotionEvent):boolean");
    }

    public final void k() {
        if (this.U == null) {
            return;
        }
        Intent intent = new Intent(org.telegram.messenger.a.b, LaunchActivity.class);
        long B0 = ug7.B0(this.U.k);
        if (gl3.B(B0)) {
            intent.putExtra("encId", (int) (B0 & 4294967295L));
        } else if (gl3.D(B0)) {
            intent.putExtra("userId", B0);
        } else if (gl3.y(B0)) {
            intent.putExtra("chatId", -B0);
        }
        intent.putExtra("currentAccount", this.U.K1);
        intent.setAction("com.tmessages.openchat" + Math.random() + Integer.MAX_VALUE);
        intent.setFlags(32768);
        startActivity(intent);
        i();
        finish();
    }

    public final void l(int i) {
        ug7 ug7Var;
        int M = cm.q.x - cm.M(24.0f);
        if (i == 0) {
            n(this.r);
            n(this.s);
            n(this.w);
            m(this.x);
            m(this.y);
            m(this.H);
            int i2 = this.W - 1;
            while (true) {
                int i3 = this.W;
                if (i2 >= i3 + 2) {
                    break;
                }
                if (i2 == i3 - 1) {
                    this.s = g(i2, true);
                    this.y = e(i2, true);
                } else if (i2 == i3) {
                    this.r = g(i2, true);
                    this.x = e(i2, true);
                } else if (i2 == i3 + 1) {
                    this.w = g(i2, true);
                    this.H = e(i2, true);
                }
                i2++;
            }
        } else if (i == 1) {
            n(this.w);
            m(this.H);
            this.w = this.r;
            this.r = this.s;
            this.s = g(this.W - 1, true);
            this.H = this.x;
            this.x = this.y;
            this.y = e(this.W - 1, true);
        } else if (i == 2) {
            n(this.s);
            m(this.y);
            this.s = this.r;
            this.r = this.w;
            this.w = g(this.W + 1, true);
            this.y = this.x;
            this.x = this.H;
            this.H = e(this.W + 1, true);
        } else if (i == 3) {
            ViewGroup viewGroup = this.w;
            if (viewGroup != null) {
                float translationX = viewGroup.getTranslationX();
                n(this.w);
                ViewGroup g = g(this.W + 1, false);
                this.w = g;
                if (g != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g.getLayoutParams();
                    layoutParams.width = M;
                    this.w.setLayoutParams(layoutParams);
                    this.w.setTranslationX(translationX);
                    this.w.invalidate();
                }
            }
            LinearLayout linearLayout = this.H;
            if (linearLayout != null) {
                float translationX2 = linearLayout.getTranslationX();
                m(this.H);
                LinearLayout e = e(this.W + 1, false);
                this.H = e;
                if (e != null) {
                    e.setTranslationX(translationX2);
                }
            }
        } else if (i == 4) {
            ViewGroup viewGroup2 = this.s;
            if (viewGroup2 != null) {
                float translationX3 = viewGroup2.getTranslationX();
                n(this.s);
                ViewGroup g2 = g(0, false);
                this.s = g2;
                if (g2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) g2.getLayoutParams();
                    layoutParams2.width = M;
                    this.s.setLayoutParams(layoutParams2);
                    this.s.setTranslationX(translationX3);
                    this.s.invalidate();
                }
            }
            LinearLayout linearLayout2 = this.y;
            if (linearLayout2 != null) {
                float translationX4 = linearLayout2.getTranslationX();
                m(this.y);
                LinearLayout e2 = e(0, false);
                this.y = e2;
                if (e2 != null) {
                    e2.setTranslationX(translationX4);
                }
            }
        }
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = (this.W - 1) + i4;
            ArrayList arrayList = this.e0;
            if (arrayList.size() == 1 && (i5 < 0 || i5 >= arrayList.size())) {
                ug7Var = null;
            } else {
                if (i5 == -1) {
                    i5 = arrayList.size() - 1;
                } else if (i5 == arrayList.size()) {
                    i5 = 0;
                }
                ug7Var = (ug7) arrayList.get(i5);
            }
            this.V[i4] = ug7Var;
        }
    }

    public final void m(LinearLayout linearLayout) {
        if (linearLayout == null) {
            return;
        }
        this.I.removeView(linearLayout);
    }

    public final void n(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int intValue = ((Integer) viewGroup.getTag()).intValue();
            viewGroup.setVisibility(8);
            if (intValue == 1) {
                this.J.add(viewGroup);
            } else if (intValue == 2) {
                this.K.add(viewGroup);
            } else if (intValue == 3) {
                this.L.add(viewGroup);
            }
        }
    }

    public final void o(boolean z) {
        if (this.a != null) {
            int i = 0;
            ujb[] ujbVarArr = this.N;
            if (z) {
                try {
                    Integer D1 = ep7.s1(this.U.K1).D1(ug7.B0(this.U.k), 0L);
                    this.e.setCompoundDrawablesWithIntrinsicBounds(ujbVarArr[D1.intValue()], (Drawable) null, (Drawable) null, (Drawable) null);
                    this.e.setCompoundDrawablePadding(cm.M(4.0f));
                    while (i < ujbVarArr.length) {
                        if (i == D1.intValue()) {
                            ujbVarArr[i].d();
                        } else {
                            ujbVarArr[i].e();
                        }
                        i++;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
            this.e.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.e.setCompoundDrawablePadding(0);
            while (i < ujbVarArr.length) {
                ujbVarArr[i].e();
                i++;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.b.W0()) {
            this.b.P0(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        cm.v(this, configuration);
        cm.u3(getWindow());
        d();
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j6c.P(this);
        j6c.G(this, false);
        Typeface typeface = cm.a;
        for (int i = 0; i < 4; i++) {
            v18.f(i).b(this, v18.J2);
            v18.f(i).b(this, 2);
            v18.f(i).b(this, v18.g2);
            v18.f(i).b(this, v18.h2);
            v18.f(i).b(this, v18.N);
        }
        v18.e().b(this, v18.i4);
        v18.e().b(this, v18.n4);
        this.O = ConnectionsManager.generateClassGuid();
        this.N[0] = new xqc(false);
        this.N[1] = new uk2(false);
        this.N[2] = new bpa(false);
        this.N[3] = new dw8(null, false);
        this.N[4] = new b3a(false);
        bb1 bb1Var = new bb1((byte) 7, this, this);
        setContentView(bb1Var);
        bb1Var.setBackgroundColor(-1728053248);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        bb1Var.addView(relativeLayout, zdf.c(-1.0f, -1));
        oy8 oy8Var = new oy8(this, this);
        this.I = oy8Var;
        m7c.h(j6c.X5, null, oy8Var);
        relativeLayout.addView(this.I, zdf.v(12, -1.0f, 12, 240.0f, 13));
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.i1();
        }
        ChatActivityEnterView chatActivityEnterView2 = new ChatActivityEnterView(this, bb1Var, null, false, null);
        this.b = chatActivityEnterView2;
        chatActivityEnterView2.setId(1000);
        this.I.addView(this.b, zdf.v(0, -1.0f, 0, -2.0f, 12));
        this.b.setDelegate(new py8(this));
        la6 la6Var = new la6((byte) 13, this, this);
        this.n = la6Var;
        this.I.addView(la6Var, 0);
        org.telegram.ui.ActionBar.a aVar = new org.telegram.ui.ActionBar.a(this, null);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        this.a.setBackButtonImage(2131231277);
        m7c.h(j6c.m8, null, this.a);
        m7c.l(this.a, 3, j6c.n8, null);
        m7c.l(this.a, 1, j6c.p8, null);
        this.I.addView(this.a);
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        layoutParams.width = -1;
        this.a.setLayoutParams(layoutParams);
        t7 f = this.a.w().f(2, 0, cm.M(56.0f));
        TextView textView = new TextView(this);
        this.h = textView;
        int i2 = j6c.v8;
        m7c.X(textView, i2, null);
        this.h.setTextSize(1, 14.0f);
        this.h.setGravity(17);
        f.addView(this.h, zdf.c(-1.0f, 56));
        FrameLayout frameLayout = new FrameLayout(this);
        this.f = frameLayout;
        frameLayout.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        this.a.addView(this.f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams2.height = -1;
        layoutParams2.width = -2;
        layoutParams2.rightMargin = cm.M(48.0f);
        layoutParams2.leftMargin = cm.M(60.0f);
        layoutParams2.gravity = 51;
        this.f.setLayoutParams(layoutParams2);
        xf0 xf0Var = new xf0(this);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(21.0f));
        this.f.addView(this.c);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.width = cm.M(42.0f);
        layoutParams3.height = cm.M(42.0f);
        layoutParams3.topMargin = cm.M(3.0f);
        this.c.setLayoutParams(layoutParams3);
        TextView textView2 = new TextView(this);
        this.d = textView2;
        m7c.X(textView2, j6c.u8, null);
        this.d.setTextSize(1, 18.0f);
        this.d.setLines(1);
        this.d.setMaxLines(1);
        this.d.setSingleLine(true);
        TextView textView3 = this.d;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        this.d.setGravity(3);
        this.d.setTypeface(cm.o());
        this.f.addView(this.d);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams4.width = -2;
        layoutParams4.height = -2;
        layoutParams4.leftMargin = cm.M(54.0f);
        layoutParams4.bottomMargin = cm.M(22.0f);
        layoutParams4.gravity = 80;
        this.d.setLayoutParams(layoutParams4);
        TextView textView4 = new TextView(this);
        this.e = textView4;
        m7c.X(textView4, i2, null);
        this.e.setTextSize(1, 14.0f);
        this.e.setLines(1);
        this.e.setMaxLines(1);
        this.e.setSingleLine(true);
        this.e.setEllipsize(truncateAt);
        this.e.setGravity(3);
        this.f.addView(this.e);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams5.width = -2;
        layoutParams5.height = -2;
        layoutParams5.leftMargin = cm.M(54.0f);
        layoutParams5.bottomMargin = cm.M(4.0f);
        layoutParams5.gravity = 80;
        this.e.setLayoutParams(layoutParams5);
        this.a.setActionBarMenuOnItemClick(new t36(this, (byte) 25));
        PowerManager.WakeLock newWakeLock = ((PowerManager) org.telegram.messenger.a.b.getSystemService("power")).newWakeLock(268435462, "screen");
        this.X = newWakeLock;
        newWakeLock.setReferenceCounted(false);
        h(getIntent());
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        i();
        MediaController x = MediaController.x();
        if (x.O0 == this.b) {
            x.O0 = null;
        }
        if (this.X.isHeld()) {
            this.X.release();
        }
        xf0 xf0Var = this.c;
        if (xf0Var != null) {
            xf0Var.setImageDrawable(null);
        }
    }

    @Override
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        h(intent);
    }

    @Override
    public final void onPause() {
        super.onPause();
        overridePendingTransition(0, 0);
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.P0(false);
            this.b.setFieldFocused(false);
        }
        int i = this.P;
        if (i >= 0) {
            ConnectionsManager.getInstance(i).setAppPaused(true, false);
        }
    }

    @Override
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 3 && iArr[0] != 0) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
            String M0 = on6.M0(2131689472, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131746917, null);
            alertDialog$Builder.g(on6.M0(2131746906, null), new td8(this, (byte) 14));
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        MediaController x = MediaController.x();
        ChatActivityEnterView chatActivityEnterView = this.b;
        x.O0 = chatActivityEnterView;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.setFieldFocused(true);
        }
        d();
        b();
        this.X.acquire(7000L);
    }

    public final void p() {
        int i;
        ArrayList arrayList = this.e0;
        if (arrayList.size() > 1) {
            if (this.W < arrayList.size() - 1) {
                i = this.W + 1;
                this.W = i;
            } else {
                this.W = 0;
                i = 0;
            }
            this.U = (ug7) arrayList.get(i);
            q(2);
            this.h.setText(String.format("%d/%d", Integer.valueOf(this.W + 1), Integer.valueOf(arrayList.size())));
        }
    }

    public final void q(int i) {
        if (this.a == null) {
            return;
        }
        int i2 = this.P;
        if (i2 != this.U.K1) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i2).setAppPaused(true, false);
            }
            int i3 = this.U.K1;
            this.P = i3;
            ConnectionsManager.getInstance(i3).setAppPaused(false, false);
        }
        this.R = null;
        this.Q = null;
        long B0 = ug7.B0(this.U.k);
        this.b.O1(this.U.K1, B0);
        if (gl3.B(B0)) {
            this.Q = ep7.s1(this.U.K1).X1(Long.valueOf(ep7.s1(this.U.K1).a1(Integer.valueOf((int) (4294967295L & B0))).user_id));
        } else if (gl3.D(B0)) {
            this.Q = ep7.s1(this.U.K1).X1(Long.valueOf(B0));
        } else if (gl3.y(B0)) {
            this.R = ep7.s1(this.U.K1).M0(Long.valueOf(-B0));
            if (this.U.u3()) {
                this.Q = ep7.s1(this.U.K1).X1(Long.valueOf(this.U.k.from_id.user_id));
            }
        }
        TLRPC.Chat chat = this.R;
        if (chat != null) {
            this.d.setText(chat.title);
            TLRPC.User user = this.Q;
            TextView textView = this.e;
            if (user != null) {
                textView.setText(muc.r(user));
            } else {
                textView.setText((CharSequence) null);
            }
            this.d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.d.setCompoundDrawablePadding(0);
        } else {
            TLRPC.User user2 = this.Q;
            if (user2 != null) {
                this.d.setText(muc.r(user2));
                boolean B = gl3.B(B0);
                TextView textView2 = this.d;
                if (B) {
                    textView2.setCompoundDrawablesWithIntrinsicBounds(2131231319, 0, 0, 0);
                    this.d.setCompoundDrawablePadding(cm.M(4.0f));
                } else {
                    textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    this.d.setCompoundDrawablePadding(0);
                }
            }
        }
        l(i);
        r();
        b();
        a(0);
    }

    public final void r() {
        ug7 ug7Var;
        TLRPC.User user;
        if (this.a != null && (ug7Var = this.U) != null && this.R == null && (user = this.Q) != null) {
            long j = user.id / 1000;
            if (j != 777 && j != 333 && gz2.r(ug7Var.K1).j0.get(Long.valueOf(this.Q.id)) == null && (gz2.r(this.U.K1).j0.size() != 0 || !gz2.r(this.U.K1).y())) {
                String str = this.Q.phone;
                if (str != null && str.length() != 0) {
                    TextView textView = this.d;
                    om8 g = om8.g();
                    textView.setText(g.f("+" + this.Q.phone));
                } else {
                    this.d.setText(muc.r(this.Q));
                }
            } else {
                this.d.setText(muc.r(this.Q));
            }
            TLRPC.User user2 = this.Q;
            if (user2 != null) {
                long j2 = user2.id;
                if (j2 == 489000) {
                    this.e.setText(on6.M0(2131743138, null));
                    return;
                } else if (j2 == 777000) {
                    this.e.setText(on6.M0(2131745159, null));
                    return;
                }
            }
            CharSequence C1 = ep7.s1(this.U.K1).C1(ug7.B0(this.U.k), 0L, false);
            if (C1 != null && C1.length() != 0) {
                this.T = C1;
                this.e.setText(C1);
                o(true);
                return;
            }
            this.T = null;
            o(false);
            TLRPC.User X1 = ep7.s1(this.U.K1).X1(Long.valueOf(this.Q.id));
            if (X1 != null) {
                this.Q = X1;
            }
            this.e.setText(on6.d0(this.U.K1, this.Q, null, null));
        }
    }
}
