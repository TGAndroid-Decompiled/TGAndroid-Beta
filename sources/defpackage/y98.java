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
public abstract class y98 {
    public static void a(final int i, final ymc ymcVar, final wv0 wv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final x98 x98Var, final smc smcVar, final boolean z, final boolean z2, final c64 c64Var) {
        if (!c64Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = dlc.h(i).f();
                if (parentActivity != null && f != null) {
                    final de deVar = new de(3, null, S.getContext());
                    if (z2) {
                        deVar.r(250L);
                    }
                    xmc xmcVar = new xmc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final c64 c64Var2 = c64Var;
                            boolean z3 = c64Var2.a;
                            final de deVar2 = deVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                tc tcVar = new tc((byte) 0);
                                final wv0 wv0Var2 = wv0Var;
                                final x98 x98Var2 = x98Var;
                                final smc smcVar2 = smcVar;
                                final ymc ymcVar2 = ymcVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, tcVar, new qmc() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        deVar2.dismiss();
                                        final c64 c64Var3 = c64Var2;
                                        if (c64Var3.a) {
                                            return;
                                        }
                                        final x98 x98Var3 = x98Var2;
                                        final smc smcVar3 = smcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final ymc ymcVar3 = ymcVar2;
                                            final wv0 wv0Var3 = wv0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new qmc() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            wv0 wv0Var4;
                                                            ymc ymcVar4;
                                                            int i4;
                                                            x98 x98Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            c64 c64Var4 = c64.this;
                                                            if (c64Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                x98 x98Var5 = x98Var3;
                                                                int i5 = i3;
                                                                ymc ymcVar5 = ymcVar3;
                                                                wv0 wv0Var5 = wv0Var3;
                                                                smc smcVar4 = smcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (x98Var5 == null) {
                                                                    x98Var4 = new x98(c64Var4);
                                                                    x98Var4.setCurrentAccount(i5);
                                                                    wv0Var4 = wv0Var5;
                                                                    ymcVar4 = ymcVar5;
                                                                    i4 = i5;
                                                                    s98 s98Var = new s98(i4, ymcVar4, wv0Var4, x98Var4, smcVar4, z8, z9, c64Var4, (byte) 1);
                                                                    x98Var4.Z = (byte) 1;
                                                                    x98Var4.b0 = s98Var;
                                                                    x98Var4.y0(new hy6(c64Var4, z8, x98Var4, (byte) 10));
                                                                } else {
                                                                    wv0Var4 = wv0Var5;
                                                                    ymcVar4 = ymcVar5;
                                                                    i4 = i5;
                                                                    x98Var4 = x98Var5;
                                                                }
                                                                x98Var4.E = password;
                                                                TwoStepVerificationActivity.g0(password);
                                                                y98.a(i4, ymcVar4, wv0Var4, x98Var4.f0(), x98Var4, smcVar4, z8, z9, c64Var4);
                                                                return;
                                                            }
                                                            c64Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                c64Var3.b = true;
                                                if (x98Var3 != null) {
                                                    try {
                                                        x98Var3.u0();
                                                        x98Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                smcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (x98Var3 != null) {
                                                x98Var3.u0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            tc tcVar2 = new tc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, tcVar2, new qmc() {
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
                                                    c64 c64Var4 = c64.this;
                                                    if (c64Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        x98 x98Var4 = new x98(c64Var4);
                                                        int i10 = i3;
                                                        x98Var4.setCurrentAccount(i10);
                                                        ymc ymcVar4 = ymcVar3;
                                                        wv0 wv0Var4 = wv0Var3;
                                                        smc smcVar4 = smcVar3;
                                                        boolean z8 = z6;
                                                        s98 s98Var = new s98(i10, ymcVar4, wv0Var4, x98Var4, smcVar4, z8, z7, c64Var4, (byte) 0);
                                                        x98Var4.Z = (byte) 1;
                                                        x98Var4.b0 = s98Var;
                                                        x98Var4.E = password;
                                                        x98Var4.F = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(x98Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(x98Var4);
                                                            return;
                                                        }
                                                        c64Var4.f();
                                                        return;
                                                    }
                                                    c64Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = hi6.M0(2131751256, null);
                                                    de deVar3 = alertDialog$Builder.a;
                                                    deVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = cyb.d5;
                                                    ezb.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (hi6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(bm.V2(hi6.M0(2131742321, null)));
                                                    linearLayout.addView(textView, h3f.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (hi6.a0) {
                                                        i5 = bm.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = bm.M(9.0f);
                                                    if (hi6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = bm.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    ezb.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    ezb.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (hi6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(bm.V2(hi6.M0(2131751259, null)));
                                                    if (hi6.a0) {
                                                        linearLayout2.addView(textView2, h3f.o(-1, -2));
                                                        linearLayout2.addView(imageView, h3f.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, h3f.o(-2, -2));
                                                        linearLayout2.addView(textView2, h3f.o(-1, -2));
                                                    }
                                                    LinearLayout k = zu2.k(activity3, 0);
                                                    linearLayout.addView(k, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (hi6.a0) {
                                                        i7 = bm.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = bm.M(9.0f);
                                                    if (hi6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = bm.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    ezb.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    ezb.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (hi6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(bm.V2(hi6.M0(2131751258, null)));
                                                    if (hi6.a0) {
                                                        k.addView(textView3, h3f.o(-1, -2));
                                                        i9 = 5;
                                                        k.addView(imageView2, h3f.r(-2, -2, 5));
                                                    } else {
                                                        i9 = 5;
                                                        k.addView(imageView2, h3f.o(-2, -2));
                                                        k.addView(textView3, h3f.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(hi6.M0(2131751250, null), new i6(eVar3, (byte) 4));
                                                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        ezb.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (!hi6.a0) {
                                                            i9 = 3;
                                                        }
                                                        ps9.p(textView4, i9 | 48, null, 2131751257);
                                                        linearLayout.addView(textView4, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(hi6.M0(2131747473, null), null);
                                                    }
                                                    x98 x98Var5 = x98Var3;
                                                    if (x98Var5 != null) {
                                                        x98Var5.showDialog(deVar3);
                                                    } else {
                                                        eVar3.showDialog(deVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        c64Var3.b = true;
                                        if (x98Var3 != null) {
                                            try {
                                                x98Var3.u0();
                                                x98Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        smcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            deVar2.dismiss();
                            c64Var2.f();
                        }
                    };
                    if (ymcVar != null) {
                        xmcVar.a((TLMethod) ymcVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (wv0Var != null) {
                        wv0Var.a(tL_inputCheckPasswordSRP, xmcVar);
                        return;
                    } else {
                        return;
                    }
                }
                c64Var.f();
                return;
            }
            c64Var.f();
        }
    }
}
