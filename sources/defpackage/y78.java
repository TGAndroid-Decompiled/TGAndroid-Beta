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
public abstract class y78 {
    public static void a(final int i, final nkc nkcVar, final rv0 rv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final x78 x78Var, final hkc hkcVar, final boolean z, final boolean z2, final k54 k54Var) {
        if (!k54Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = uic.h(i).f();
                if (parentActivity != null && f != null) {
                    final wd wdVar = new wd(3, null, S.getContext());
                    if (z2) {
                        wdVar.t(250L);
                    }
                    mkc mkcVar = new mkc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final k54 k54Var2 = k54Var;
                            boolean z3 = k54Var2.a;
                            final wd wdVar2 = wdVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                sc scVar = new sc((byte) 0);
                                final rv0 rv0Var2 = rv0Var;
                                final x78 x78Var2 = x78Var;
                                final hkc hkcVar2 = hkcVar;
                                final nkc nkcVar2 = nkcVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, scVar, new fkc() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        wdVar2.dismiss();
                                        final k54 k54Var3 = k54Var2;
                                        if (k54Var3.a) {
                                            return;
                                        }
                                        final x78 x78Var3 = x78Var2;
                                        final hkc hkcVar3 = hkcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final nkc nkcVar3 = nkcVar2;
                                            final rv0 rv0Var3 = rv0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new sc((byte) 0), new fkc() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            rv0 rv0Var4;
                                                            nkc nkcVar4;
                                                            int i4;
                                                            x78 x78Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            k54 k54Var4 = k54.this;
                                                            if (k54Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                x78 x78Var5 = x78Var3;
                                                                int i5 = i3;
                                                                nkc nkcVar5 = nkcVar3;
                                                                rv0 rv0Var5 = rv0Var3;
                                                                hkc hkcVar4 = hkcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (x78Var5 == null) {
                                                                    x78Var4 = new x78(k54Var4);
                                                                    x78Var4.setCurrentAccount(i5);
                                                                    rv0Var4 = rv0Var5;
                                                                    nkcVar4 = nkcVar5;
                                                                    i4 = i5;
                                                                    s78 s78Var = new s78(i4, nkcVar4, rv0Var4, x78Var4, hkcVar4, z8, z9, k54Var4, (byte) 1);
                                                                    x78Var4.a0 = (byte) 1;
                                                                    x78Var4.c0 = s78Var;
                                                                    x78Var4.x0(new jw6(k54Var4, z8, x78Var4, (byte) 11));
                                                                } else {
                                                                    rv0Var4 = rv0Var5;
                                                                    nkcVar4 = nkcVar5;
                                                                    i4 = i5;
                                                                    x78Var4 = x78Var5;
                                                                }
                                                                x78Var4.J = password;
                                                                TwoStepVerificationActivity.f0(password);
                                                                y78.a(i4, nkcVar4, rv0Var4, x78Var4.e0(), x78Var4, hkcVar4, z8, z9, k54Var4);
                                                                return;
                                                            }
                                                            k54Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                k54Var3.b = true;
                                                if (x78Var3 != null) {
                                                    try {
                                                        x78Var3.t0();
                                                        x78Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                hkcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (x78Var3 != null) {
                                                x78Var3.t0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            sc scVar2 = new sc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, scVar2, new fkc() {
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
                                                    k54 k54Var4 = k54.this;
                                                    if (k54Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        x78 x78Var4 = new x78(k54Var4);
                                                        int i10 = i3;
                                                        x78Var4.setCurrentAccount(i10);
                                                        nkc nkcVar4 = nkcVar3;
                                                        rv0 rv0Var4 = rv0Var3;
                                                        hkc hkcVar4 = hkcVar3;
                                                        boolean z8 = z6;
                                                        s78 s78Var = new s78(i10, nkcVar4, rv0Var4, x78Var4, hkcVar4, z8, z7, k54Var4, (byte) 0);
                                                        x78Var4.a0 = (byte) 1;
                                                        x78Var4.c0 = s78Var;
                                                        x78Var4.J = password;
                                                        x78Var4.K = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(x78Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(x78Var4);
                                                            return;
                                                        }
                                                        k54Var4.f();
                                                        return;
                                                    }
                                                    k54Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = fg6.M0(2131751255, null);
                                                    wd wdVar3 = alertDialog$Builder.a;
                                                    wdVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(ul.M(24.0f), ul.M(2.0f), ul.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = svb.j5;
                                                    qwb.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (fg6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(ul.U2(fg6.M0(2131742364, null)));
                                                    linearLayout.addView(textView, n0f.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (fg6.a0) {
                                                        i5 = ul.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = ul.M(9.0f);
                                                    if (fg6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = ul.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    qwb.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    qwb.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (fg6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(ul.U2(fg6.M0(2131751258, null)));
                                                    if (fg6.a0) {
                                                        linearLayout2.addView(textView2, n0f.o(-1, -2));
                                                        linearLayout2.addView(imageView, n0f.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, n0f.o(-2, -2));
                                                        linearLayout2.addView(textView2, n0f.o(-1, -2));
                                                    }
                                                    LinearLayout l = gu2.l(activity3, 0);
                                                    linearLayout.addView(l, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (fg6.a0) {
                                                        i7 = ul.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = ul.M(9.0f);
                                                    if (fg6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = ul.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    qwb.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    qwb.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (fg6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(ul.U2(fg6.M0(2131751257, null)));
                                                    if (fg6.a0) {
                                                        l.addView(textView3, n0f.o(-1, -2));
                                                        l.addView(imageView2, n0f.r(-2, -2, 5));
                                                    } else {
                                                        l.addView(imageView2, n0f.o(-2, -2));
                                                        l.addView(textView3, n0f.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(fg6.M0(2131751249, null), new i6(eVar3, (byte) 5));
                                                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        qwb.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (fg6.a0) {
                                                            i9 = 5;
                                                        } else {
                                                            i9 = 3;
                                                        }
                                                        to9.q(textView4, i9 | 48, null, 2131751256);
                                                        linearLayout.addView(textView4, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(fg6.M0(2131747506, null), null);
                                                    }
                                                    x78 x78Var5 = x78Var3;
                                                    if (x78Var5 != null) {
                                                        x78Var5.showDialog(wdVar3);
                                                    } else {
                                                        eVar3.showDialog(wdVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        k54Var3.b = true;
                                        if (x78Var3 != null) {
                                            try {
                                                x78Var3.t0();
                                                x78Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        hkcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            wdVar2.dismiss();
                            k54Var2.f();
                        }
                    };
                    if (nkcVar != null) {
                        mkcVar.a((TLMethod) nkcVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (rv0Var != null) {
                        rv0Var.a(tL_inputCheckPasswordSRP, mkcVar);
                        return;
                    } else {
                        return;
                    }
                }
                k54Var.f();
                return;
            }
            k54Var.f();
        }
    }
}
