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
public abstract class z98 {
    public static void a(final int i, final anc ancVar, final wv0 wv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final y98 y98Var, final umc umcVar, final boolean z, final boolean z2, final d64 d64Var) {
        if (!d64Var.a) {
            final e S = LaunchActivity.S();
            if (S != null && S.getContext() != null) {
                final Activity parentActivity = S.getParentActivity();
                TLRPC.User f = glc.h(i).f();
                if (parentActivity != null && f != null) {
                    final de deVar = new de(3, null, S.getContext());
                    if (z2) {
                        deVar.r(250L);
                    }
                    zmc zmcVar = new zmc() {
                        @Override
                        public final void a(Object obj) {
                            TLMethod tLMethod = (TLMethod) obj;
                            final d64 d64Var2 = d64Var;
                            boolean z3 = d64Var2.a;
                            final de deVar2 = deVar;
                            if (!z3 && tLMethod != null) {
                                final int i2 = i;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                tc tcVar = new tc((byte) 0);
                                final wv0 wv0Var2 = wv0Var;
                                final y98 y98Var2 = y98Var;
                                final umc umcVar2 = umcVar;
                                final anc ancVar2 = ancVar;
                                final Activity activity = parentActivity;
                                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                                final e eVar = S;
                                final boolean z4 = z;
                                final boolean z5 = z2;
                                connectionsManager.sendRequestTyped(tLMethod, tcVar, new smc() {
                                    @Override
                                    public final void a(Object obj2, Object obj3) {
                                        TLObject tLObject = (TLObject) obj2;
                                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                                        deVar2.dismiss();
                                        final d64 d64Var3 = d64Var2;
                                        if (d64Var3.a) {
                                            return;
                                        }
                                        final y98 y98Var3 = y98Var2;
                                        final umc umcVar3 = umcVar2;
                                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                                        if (tL_error != null) {
                                            boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                                            final int i3 = i2;
                                            final anc ancVar3 = ancVar2;
                                            final wv0 wv0Var3 = wv0Var2;
                                            final boolean z6 = z4;
                                            final boolean z7 = z5;
                                            if (!equals && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                                                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                                    ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new tc((byte) 0), new smc() {
                                                        @Override
                                                        public final void a(Object obj4, Object obj5) {
                                                            wv0 wv0Var4;
                                                            anc ancVar4;
                                                            int i4;
                                                            y98 y98Var4;
                                                            TL_account.Password password = (TL_account.Password) obj4;
                                                            TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                                            d64 d64Var4 = d64.this;
                                                            if (d64Var4.a) {
                                                                return;
                                                            }
                                                            if (tL_error2 == null) {
                                                                y98 y98Var5 = y98Var3;
                                                                int i5 = i3;
                                                                anc ancVar5 = ancVar3;
                                                                wv0 wv0Var5 = wv0Var3;
                                                                umc umcVar4 = umcVar3;
                                                                boolean z8 = z6;
                                                                boolean z9 = z7;
                                                                if (y98Var5 == null) {
                                                                    y98Var4 = new y98(d64Var4);
                                                                    y98Var4.setCurrentAccount(i5);
                                                                    wv0Var4 = wv0Var5;
                                                                    ancVar4 = ancVar5;
                                                                    i4 = i5;
                                                                    t98 t98Var = new t98(i4, ancVar4, wv0Var4, y98Var4, umcVar4, z8, z9, d64Var4, (byte) 1);
                                                                    y98Var4.Z = (byte) 1;
                                                                    y98Var4.b0 = t98Var;
                                                                    y98Var4.y0(new iy6(d64Var4, z8, y98Var4, (byte) 10));
                                                                } else {
                                                                    wv0Var4 = wv0Var5;
                                                                    ancVar4 = ancVar5;
                                                                    i4 = i5;
                                                                    y98Var4 = y98Var5;
                                                                }
                                                                y98Var4.E = password;
                                                                TwoStepVerificationActivity.g0(password);
                                                                z98.a(i4, ancVar4, wv0Var4, y98Var4.f0(), y98Var4, umcVar4, z8, z9, d64Var4);
                                                                return;
                                                            }
                                                            d64Var4.f();
                                                        }
                                                    }, 8);
                                                    return;
                                                }
                                                d64Var3.b = true;
                                                if (y98Var3 != null) {
                                                    try {
                                                        y98Var3.u0();
                                                        y98Var3.finishFragment();
                                                    } finally {
                                                    }
                                                }
                                                umcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                                return;
                                            }
                                            if (y98Var3 != null) {
                                                y98Var3.u0();
                                            }
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                                            TL_account.getPassword getpassword = new TL_account.getPassword();
                                            tc tcVar2 = new tc((byte) 0);
                                            final Activity activity2 = activity;
                                            final e eVar2 = eVar;
                                            connectionsManager2.sendRequestTyped(getpassword, tcVar2, new smc() {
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
                                                    d64 d64Var4 = d64.this;
                                                    if (d64Var4.a) {
                                                        return;
                                                    }
                                                    if (tL_error2 == null) {
                                                        y98 y98Var4 = new y98(d64Var4);
                                                        int i10 = i3;
                                                        y98Var4.setCurrentAccount(i10);
                                                        anc ancVar4 = ancVar3;
                                                        wv0 wv0Var4 = wv0Var3;
                                                        umc umcVar4 = umcVar3;
                                                        boolean z8 = z6;
                                                        t98 t98Var = new t98(i10, ancVar4, wv0Var4, y98Var4, umcVar4, z8, z7, d64Var4, (byte) 0);
                                                        y98Var4.Z = (byte) 1;
                                                        y98Var4.b0 = t98Var;
                                                        y98Var4.E = password;
                                                        y98Var4.F = false;
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != 0 && S2.getContext() != null) {
                                                            if (z8) {
                                                                ?? obj6 = new Object();
                                                                obj6.a = true;
                                                                S2.showAsSheet(y98Var4, obj6);
                                                                return;
                                                            }
                                                            S2.presentFragment(y98Var4);
                                                            return;
                                                        }
                                                        d64Var4.f();
                                                        return;
                                                    }
                                                    d64Var4.f();
                                                    Activity activity3 = activity2;
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                                    String M0 = ii6.M0(2131751256, null);
                                                    de deVar3 = alertDialog$Builder.a;
                                                    deVar3.S = M0;
                                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                                    linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                                                    linearLayout.setOrientation(1);
                                                    alertDialog$Builder.n(linearLayout);
                                                    TextView textView = new TextView(activity3);
                                                    int i11 = eyb.d5;
                                                    gzb.X(textView, i11, null);
                                                    textView.setTextSize(1, 16.0f);
                                                    if (ii6.a0) {
                                                        i4 = 5;
                                                    } else {
                                                        i4 = 3;
                                                    }
                                                    textView.setGravity(i4 | 48);
                                                    textView.setText(bm.V2(ii6.M0(2131742321, null)));
                                                    linearLayout.addView(textView, j3f.o(-1, -2));
                                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                                    linearLayout2.setOrientation(0);
                                                    linearLayout.addView(linearLayout2, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView = new ImageView(activity3);
                                                    imageView.setImageResource(2131231630);
                                                    if (ii6.a0) {
                                                        i5 = bm.M(11.0f);
                                                    } else {
                                                        i5 = 0;
                                                    }
                                                    int M3 = bm.M(9.0f);
                                                    if (ii6.a0) {
                                                        M = 0;
                                                    } else {
                                                        M = bm.M(11.0f);
                                                    }
                                                    imageView.setPadding(i5, M3, M, 0);
                                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                                    gzb.s(imageView, i11, null, mode);
                                                    TextView textView2 = new TextView(activity3);
                                                    gzb.X(textView2, i11, null);
                                                    textView2.setTextSize(1, 16.0f);
                                                    if (ii6.a0) {
                                                        i6 = 5;
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    textView2.setGravity(i6 | 48);
                                                    textView2.setText(bm.V2(ii6.M0(2131751259, null)));
                                                    if (ii6.a0) {
                                                        linearLayout2.addView(textView2, j3f.o(-1, -2));
                                                        linearLayout2.addView(imageView, j3f.r(-2, -2, 5));
                                                    } else {
                                                        linearLayout2.addView(imageView, j3f.o(-2, -2));
                                                        linearLayout2.addView(textView2, j3f.o(-1, -2));
                                                    }
                                                    LinearLayout k = zu2.k(activity3, 0);
                                                    linearLayout.addView(k, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                    ImageView imageView2 = new ImageView(activity3);
                                                    imageView2.setImageResource(2131231630);
                                                    if (ii6.a0) {
                                                        i7 = bm.M(11.0f);
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int M4 = bm.M(9.0f);
                                                    if (ii6.a0) {
                                                        M2 = 0;
                                                    } else {
                                                        M2 = bm.M(11.0f);
                                                    }
                                                    imageView2.setPadding(i7, M4, M2, 0);
                                                    gzb.s(imageView2, i11, null, mode);
                                                    TextView textView3 = new TextView(activity3);
                                                    gzb.X(textView3, i11, null);
                                                    textView3.setTextSize(1, 16.0f);
                                                    if (ii6.a0) {
                                                        i8 = 5;
                                                    } else {
                                                        i8 = 3;
                                                    }
                                                    textView3.setGravity(i8 | 48);
                                                    textView3.setText(bm.V2(ii6.M0(2131751258, null)));
                                                    if (ii6.a0) {
                                                        k.addView(textView3, j3f.o(-1, -2));
                                                        i9 = 5;
                                                        k.addView(imageView2, j3f.r(-2, -2, 5));
                                                    } else {
                                                        i9 = 5;
                                                        k.addView(imageView2, j3f.o(-2, -2));
                                                        k.addView(textView3, j3f.o(-1, -2));
                                                    }
                                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                                    e eVar3 = eVar2;
                                                    if (equals2) {
                                                        alertDialog$Builder.j(ii6.M0(2131751250, null), new i6(eVar3, (byte) 4));
                                                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                                    } else {
                                                        TextView textView4 = new TextView(activity3);
                                                        gzb.X(textView4, i11, null);
                                                        textView4.setTextSize(1, 16.0f);
                                                        if (!ii6.a0) {
                                                            i9 = 3;
                                                        }
                                                        qs9.p(textView4, i9 | 48, null, 2131751257);
                                                        linearLayout.addView(textView4, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                                        alertDialog$Builder.g(ii6.M0(2131747473, null), null);
                                                    }
                                                    y98 y98Var5 = y98Var3;
                                                    if (y98Var5 != null) {
                                                        y98Var5.showDialog(deVar3);
                                                    } else {
                                                        eVar3.showDialog(deVar3);
                                                    }
                                                }
                                            }, 8);
                                            return;
                                        }
                                        d64Var3.b = true;
                                        if (y98Var3 != null) {
                                            try {
                                                y98Var3.u0();
                                                y98Var3.finishFragment();
                                            } finally {
                                            }
                                        }
                                        umcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                                    }
                                });
                                return;
                            }
                            deVar2.dismiss();
                            d64Var2.f();
                        }
                    };
                    if (ancVar != null) {
                        zmcVar.a((TLMethod) ancVar.a(tL_inputCheckPasswordSRP));
                        return;
                    } else if (wv0Var != null) {
                        wv0Var.a(tL_inputCheckPasswordSRP, zmcVar);
                        return;
                    } else {
                        return;
                    }
                }
                d64Var.f();
                return;
            }
            d64Var.f();
        }
    }
}
