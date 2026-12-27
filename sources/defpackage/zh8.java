package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public abstract class zh8 {
    public static void a(final int i, final rhe rheVar, final ex0 ex0Var, final d4c d4cVar, final yh8 yh8Var, final lhe lheVar, final boolean z, final boolean z2, final x94 x94Var) {
        if (!x94Var.b) {
            final e T = LaunchActivity.T();
            if (T != null && T.getContext() != null) {
                final Activity parentActivity = T.getParentActivity();
                TLRPC.User f = mfe.h(i).f();
                if (parentActivity != null && f != null) {
                    final df dfVar = new df(3, null, T.getContext());
                    if (z2) {
                        dfVar.r(250L);
                    }
                    qhe qheVar = new qhe() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final x94 x94Var2 = x94Var;
                            boolean z3 = x94Var2.b;
                            final df dfVar2 = dfVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                oc ocVar = new oc((byte) 0);
                                final ex0 ex0Var2 = ex0Var;
                                final yh8 yh8Var2 = yh8Var;
                                final d4c d4cVar2 = d4cVar;
                                final lhe lheVar2 = lheVar;
                                final rhe rheVar2 = rheVar;
                                final Activity activity = parentActivity;
                                final e eVar = T;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, ocVar, new jhe() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        dfVar2.dismiss();
                                        final x94 x94Var3 = x94Var2;
                                        if (x94Var3.b) {
                                            return;
                                        }
                                        final yh8 yh8Var3 = yh8Var2;
                                        final lhe lheVar3 = lheVar2;
                                        d4c d4cVar3 = d4cVar2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final rhe rheVar3 = rheVar2;
                                            final ex0 ex0Var3 = ex0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TLMethod(), new oc((byte) 0), new jhe() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            ex0 ex0Var4;
                                                            rhe rheVar4;
                                                            int i4;
                                                            yh8 yh8Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            x94 x94Var4 = x94.this;
                                                            if (x94Var4.b) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                yh8 yh8Var5 = yh8Var3;
                                                                int i5 = i3;
                                                                rhe rheVar5 = rheVar3;
                                                                ex0 ex0Var5 = ex0Var3;
                                                                lhe lheVar4 = lheVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (yh8Var5 == null) {
                                                                    yh8Var4 = new yh8(x94Var4);
                                                                    yh8Var4.setCurrentAccount(i5);
                                                                    ex0Var4 = ex0Var5;
                                                                    rheVar4 = rheVar5;
                                                                    i4 = i5;
                                                                    th8 th8Var = new th8(i4, rheVar4, ex0Var4, yh8Var4, lheVar4, z8, z9, x94Var4, (byte) 1);
                                                                    yh8Var4.c0 = (byte) 1;
                                                                    yh8Var4.e0 = th8Var;
                                                                    yh8Var4.F0(new y47(x94Var4, z8, yh8Var4, (byte) 11));
                                                                } else {
                                                                    ex0Var4 = ex0Var5;
                                                                    rheVar4 = rheVar5;
                                                                    i4 = i5;
                                                                    yh8Var4 = yh8Var5;
                                                                }
                                                                yh8Var4.H = password;
                                                                TwoStepVerificationActivity.n0(password);
                                                                zh8.a(i4, rheVar4, ex0Var4, yh8Var4.m0(), yh8Var4, lheVar4, z8, z9, x94Var4);
                                                                return;
                                                            }
                                                            x94Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                x94Var3.c = true;
                                                if (yh8Var3 != null) {
                                                    try {
                                                        yh8Var3.B0();
                                                        yh8Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                lheVar3.a(tLObject, tL_error, d4cVar3);
                                                return;
                                            }
                                            if (yh8Var3 != null) {
                                                yh8Var3.B0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TLMethod tLMethod2 = new TLMethod();
                                            oc ocVar2 = new oc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(tLMethod2, ocVar2, new jhe() {
                                                @Override
                                                public final void a(Object obj4, Object obj5) {
                                                    int i4;
                                                    int i5;
                                                    int M;
                                                    int i6;
                                                    int i7;
                                                    int M2;
                                                    int i8;
                                                    int i9;
                                                    TL_account.Password password = (TL_account.Password) obj4;
                                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                    x94 x94Var4 = x94.this;
                                                    if (x94Var4.b) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        yh8 yh8Var4 = new yh8(x94Var4);
                                                        int i10 = i3;
                                                        yh8Var4.setCurrentAccount(i10);
                                                        rhe rheVar4 = rheVar3;
                                                        ex0 ex0Var4 = ex0Var3;
                                                        lhe lheVar4 = lheVar3;
                                                        boolean z8 = z6;
                                                        th8 th8Var = new th8(i10, rheVar4, ex0Var4, yh8Var4, lheVar4, z8, z7, x94Var4, (byte) 0);
                                                        yh8Var4.c0 = (byte) 1;
                                                        yh8Var4.e0 = th8Var;
                                                        yh8Var4.H = password;
                                                        yh8Var4.I = false;
                                                        e T2 = LaunchActivity.T();
                                                        if (T2 != 0 && T2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                T2.showAsSheet(yh8Var4, obj6);
                                                                return;
                                                            }
                                                            T2.presentFragment(yh8Var4);
                                                            return;
                                                        }
                                                        x94Var4.f();
                                                        return;
                                                    }
                                                    x94Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = qo6.M0(2131751220, null);
                                                    df dfVar3 = alertDialog$Builder.a;
                                                    dfVar3.V = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = ord.d5;
                                                    qsd.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (qo6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(an.X2(qo6.M0(2131742210, null)));
                                                    linearLayout.addView(textView, tzg.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231633);
                                                    if (qo6.a0) {
                                                        i5 = an.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = an.M(9.0f);
                                                    if (qo6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = an.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    qsd.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    qsd.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (qo6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(an.X2(qo6.M0(2131751223, null)));
                                                    if (qo6.a0) {
                                                        linearLayout2.addView(textView2, tzg.o(-1, -2));
                                                        linearLayout2.addView(imageView, tzg.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, tzg.o(-2, -2));
                                                        linearLayout2.addView(textView2, tzg.o(-1, -2));
                                                    }
                                                    LinearLayout m = kl4.m(activity3, 0);
                                                    linearLayout.addView(m, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231633);
                                                    if (qo6.a0) {
                                                        i7 = an.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = an.M(9.0f);
                                                    if (qo6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = an.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    qsd.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    qsd.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (qo6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(an.X2(qo6.M0(2131751222, null)));
                                                    if (qo6.a0) {
                                                        m.addView(textView3, tzg.o(-1, -2));
                                                        m.addView(imageView2, tzg.r(-2, -2, 5));
                                                    } else {
                                                        m.addView(imageView2, tzg.o(-2, -2));
                                                        m.addView(textView3, tzg.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(qo6.M0(2131751214, null), new i6(eVar3, (byte) 5));
                                                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        qsd.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (qo6.a0) {
                                                            i9 = 5;
                                                        } else {
                                                            i9 = 3;
                                                        }
                                                        de9.p(textView4, i9 | 48, null, 2131751221);
                                                        linearLayout.addView(textView4, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(qo6.M0(2131747396, null), null);
                                                    }
                                                    yh8 yh8Var5 = yh8Var3;
                                                    if (yh8Var5 != null) {
                                                        yh8Var5.showDialog(dfVar3);
                                                    } else {
                                                        eVar3.showDialog(dfVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        x94Var3.c = true;
                                        if (yh8Var3 != null) {
                                            try {
                                                yh8Var3.B0();
                                                yh8Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        lheVar3.a(tLObject, tL_error, d4cVar3);
                                    }
                                });
                                return;
                            }
                            dfVar2.dismiss();
                            x94Var2.f();
                        }
                    };
                    if (rheVar != null) {
                        qheVar.a((TLMethod) rheVar.a(d4cVar));
                        return;
                    } else if (ex0Var != null) {
                        ex0Var.a(d4cVar, qheVar);
                        return;
                    } else {
                        return;
                    }
                }
                x94Var.f();
                return;
            }
            x94Var.f();
        }
    }
}
