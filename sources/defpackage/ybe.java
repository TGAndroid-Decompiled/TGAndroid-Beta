package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public class ybe extends e {
    public q4b H;
    public ValueAnimator I;
    public boolean J;
    public e7 K;
    public boolean L;
    public int M;
    public boolean N;
    public final ArrayList O;
    public boolean P;
    public boolean Q;
    public final byte R;
    public String S;
    public String T;
    public String U;
    public boolean V;
    public boolean W;
    public TL_account.Password X;
    public byte[] Y;
    public long Z;
    public tj9 a;
    public byte[] a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public x8b d;
    public String d0;
    public TextView e;
    public da3 e0;
    public TextView f;
    public qj9[] f0;
    public pbe g0;
    public TextView h;
    public final Runnable h0;
    public final Runnable i0;
    public xi6 j0;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public gs6 s;
    public lga w;
    public t1 x;
    public iva y;

    public ybe(int i, int i2, TL_account.Password password) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new pbe(this, (byte) 8);
        this.i0 = new pbe(this, (byte) 0);
        this.currentAccount = i;
        this.R = i2;
        this.X = password;
        this.W = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.X == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new rbe(this, (byte) 0), 10);
            }
        }
    }

    public static t26 j0(ybe ybeVar) {
        return ybeVar.mSystemInsets;
    }

    public static t26 k0(ybe ybeVar) {
        return ybeVar.mSystemInsets;
    }

    public static TextView m0(Context context) {
        int i;
        TextView k = de9.k(context, 1, 16.0f);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        k.setGravity(i | 16);
        k.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
        k.setSingleLine(true);
        k.setEllipsize(TextUtils.TruncateAt.END);
        qsd.X(k, ord.k6, null);
        k.setBackground(ord.L0(false));
        return k;
    }

    public final void A0(byte[] bArr) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password = this.X;
        password.has_password = true;
        if (!password.has_recovery) {
            password.has_recovery = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        }
        TL_account.Password password2 = this.X;
        if (bArr == null) {
            bArr = this.Y;
        }
        twoStepVerificationActivity.I0(password2, bArr, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        e38.f(this.currentAccount).k(e38.s0, this.X);
        xi6 xi6Var = this.j0;
        if (xi6Var != null) {
            an.h3(xi6Var);
            this.j0 = null;
        }
    }

    public final void B0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new pb1((byte) 11, this, z), 8);
            return;
        }
        E0();
        int i = e38.r0;
        ArrayList arrayList = this.O;
        if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
                getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                int i2 = e38.s0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    e38.f(this.currentAccount).k(e38.t0, new Object[0]);
                    e38.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.X.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(qo6.M0(2131747396, null), new m6a(this, bArr, (byte) 23));
                        df dfVar = alertDialog$Builder.a;
                        if (str == null && (password = this.X) != null && password.has_password) {
                            dfVar.X = qo6.M0(2131742159, null);
                        } else {
                            dfVar.X = qo6.M0(2131742150, null);
                        }
                        dfVar.V = qo6.M0(2131742144, null);
                        Dialog showDialog = showDialog(dfVar);
                        if (showDialog != null) {
                            showDialog.setCanceledOnTouchOutside(false);
                            showDialog.setCancelable(false);
                            return;
                        }
                        return;
                    }
                    int size2 = arrayList.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        ((e) arrayList.get(i4)).removeSelfFromStack();
                    }
                    TL_account.Password password2 = this.X;
                    password2.has_password = true;
                    if (!password2.has_recovery) {
                        password2.has_recovery = !TextUtils.isEmpty(password2.email_unconfirmed_pattern);
                    }
                    if (this.b0) {
                        e38.f(this.currentAccount).k(i, new Object[0]);
                    }
                    ybe ybeVar = new ybe(7, this.X);
                    ybeVar.N = this.N;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.Y;
                    }
                    ybeVar.L0(bArr3, this.Z, this.a0, this.c0);
                    ybeVar.b0 = this.b0;
                    ybeVar.M = this.M;
                    presentFragment(ybeVar, true);
                    e38.f(this.currentAccount).k(i2, this.X);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                O0(qo6.M0(2131689472, null), qo6.M0(2131747010, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                O0(qo6.M0(2131689472, null), qo6.M0(2131751123, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = qo6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = qo6.G(intValue / 60, "Minutes", new Object[0]);
                }
                O0(qo6.M0(2131689472, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
            } else {
                O0(qo6.M0(2131689472, null), tL_error.text);
            }
        } else {
            e38.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            e38 f = e38.f(this.currentAccount);
            n6c n6cVar = passwordinputsettings.new_algo;
            TL_account.Password password3 = this.X;
            w7c w7cVar = password3.new_secure_algo;
            byte[] bArr4 = password3.secure_random;
            String str2 = this.U;
            f.k(i, bArr, n6cVar, w7cVar, bArr4, str2, this.T, str2, this.S);
            TL_account.Password password4 = this.X;
            password4.email_unconfirmed_pattern = this.U;
            ybe ybeVar2 = new ybe(5, password4);
            ybeVar2.N = this.N;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.Y;
            }
            ybeVar2.L0(bArr2, this.Z, this.a0, this.c0);
            ybeVar2.b0 = this.b0;
            ybeVar2.M = this.M;
            presentFragment(ybeVar2, true);
        }
    }

    public final void C0(TLMethod tLMethod, boolean z, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        d4c d4cVar;
        if (tLMethod instanceof dvc) {
            dvc dvcVar = (dvc) tLMethod;
            if (dvcVar.password == null) {
                TL_account.Password password = this.X;
                n6c n6cVar = password.current_algo;
                if (n6cVar instanceof o6c) {
                    d4cVar = c6h.d(this.Y, password.srp_id, password.srp_B, (o6c) n6cVar);
                } else {
                    d4cVar = null;
                }
                dvcVar.password = d4cVar;
            }
        }
        if (!z && str != null) {
            byte[] k1 = an.k1(str);
            n6c n6cVar2 = this.X.new_algo;
            if (n6cVar2 instanceof o6c) {
                bArr2 = k1;
                bArr = c6h.c(k1, (o6c) n6cVar2);
            } else {
                bArr2 = k1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        ok2 ok2Var = new ok2(this, z, bArr, str, passwordinputsettings, (byte) 6);
        if (!z) {
            if (str != null && (bArr3 = this.a0) != null && bArr3.length == 32) {
                w7c w7cVar = this.X.new_secure_algo;
                if (w7cVar instanceof x7c) {
                    x7c x7cVar = (x7c) w7cVar;
                    byte[] m = Utilities.m(bArr2, x7cVar.salt);
                    byte[] bArr4 = new byte[32];
                    System.arraycopy(m, 0, bArr4, 0, 32);
                    byte[] bArr5 = new byte[16];
                    System.arraycopy(m, 32, bArr5, 0, 16);
                    byte[] bArr6 = new byte[32];
                    System.arraycopy(this.a0, 0, bArr6, 0, 32);
                    Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                    ?? tLObject = new TLObject();
                    passwordinputsettings.new_secure_settings = tLObject;
                    tLObject.secure_algo = x7cVar;
                    tLObject.secure_secret = bArr6;
                    tLObject.secure_secret_id = this.Z;
                    passwordinputsettings.flags |= 4;
                }
            }
            n6c n6cVar3 = this.X.new_algo;
            if (n6cVar3 instanceof o6c) {
                if (str != null) {
                    byte[] b = c6h.b(bArr2, (o6c) n6cVar3);
                    passwordinputsettings.new_password_hash = b;
                    if (b == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "ALGO_INVALID";
                        ok2Var.run(null, tL_error);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, ok2Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            ok2Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, ok2Var, 10);
    }

    public final void D0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void E0() {
        q4b q4bVar = this.H;
        if (q4bVar != null) {
            q4bVar.b(false);
        }
    }

    public final void F0() {
        q4b q4bVar;
        if (getParentActivity() != null && !getParentActivity().isFinishing() && (q4bVar = this.H) != null) {
            q4bVar.b(true);
        }
    }

    public final void G0() {
        wo2[] wo2VarArr;
        for (wo2 wo2Var : this.s.f) {
            wo2Var.setText("");
            wo2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        an.F3(8.0f, this.s, new pbe(this, (byte) 5));
    }

    public final void H0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.n.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            this.n.setText("");
        }
        an.F3(5.0f, this.r, null);
    }

    public final void I0() {
        TL_account.Password password = this.X;
        if (!password.has_recovery) {
            ybe ybeVar = new ybe(this.currentAccount, 3, password);
            ybeVar.N = this.N;
            ybeVar.L0(this.Y, this.Z, this.a0, this.c0);
            ybeVar.S = this.S;
            ybeVar.T = this.T;
            ArrayList arrayList = this.O;
            ArrayList arrayList2 = ybeVar.O;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            ybeVar.b0 = this.b0;
            ybeVar.M = this.M;
            presentFragment(ybeVar);
            return;
        }
        this.U = "";
        M0(false);
    }

    public final void K0() {
        if (getParentActivity() != null) {
            int i = 2;
            switch (this.R) {
                case 0:
                case 1:
                    if (this.n.length() == 0) {
                        H0(false);
                        return;
                    } else if (!this.n.getText().toString().equals(this.S) && this.R == 1) {
                        an.F3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), qo6.M0(2131747011, null), 0).show();
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.R == 0) {
                            i = 1;
                        }
                        ybe ybeVar = new ybe(i2, i, this.X);
                        ybeVar.N = this.N;
                        ybeVar.S = this.n.getText().toString();
                        ybeVar.L0(this.Y, this.Z, this.a0, this.c0);
                        ybeVar.d0 = this.d0;
                        ybeVar.O.addAll(this.O);
                        ybeVar.O.add(this);
                        ybeVar.b0 = this.b0;
                        ybeVar.M = this.M;
                        presentFragment(ybeVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.T = obj;
                    if (obj.equalsIgnoreCase(this.S)) {
                        try {
                            Toast.makeText(getParentActivity(), qo6.M0(2131747013, null), 0).show();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                        }
                        H0(false);
                        return;
                    }
                    I0();
                    return;
                case 3:
                    if (!this.c0 && this.h.getVisibility() != 0) {
                        this.h.setVisibility(0);
                        R0();
                    }
                    String obj2 = this.n.getText().toString();
                    this.U = obj2;
                    if (obj2 != null && obj2.length() >= 3) {
                        int lastIndexOf = obj2.lastIndexOf(46);
                        int lastIndexOf2 = obj2.lastIndexOf(64);
                        if (lastIndexOf2 >= 0 && lastIndexOf >= lastIndexOf2) {
                            M0(false);
                            return;
                        }
                    }
                    H0(false);
                    return;
                case 4:
                    String code = this.s.getCode();
                    ?? tLMethod = new TLMethod();
                    tLMethod.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new x3b(this, code, (byte) 24), 10);
                    return;
                case 5:
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new rbe(this, (byte) 2), 10);
                    F0();
                    return;
                case 6:
                    TL_account.Password password = this.X;
                    if (password == null) {
                        F0();
                        this.Q = true;
                        return;
                    }
                    ybe ybeVar2 = new ybe(this.currentAccount, 0, password);
                    ybeVar2.N = this.N;
                    ybeVar2.b0 = this.b0;
                    ybeVar2.M = this.M;
                    presentFragment(ybeVar2, true);
                    return;
                case 7:
                    if (this.b0) {
                        finishFragment();
                        return;
                    } else if (this.N) {
                        Bundle m = sw2.m("afterSignup", true);
                        lw6 lw6Var = new lw6();
                        lw6Var.B0(m);
                        presentFragment(lw6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.I0(this.X, this.Y, this.Z, this.a0);
                        twoStepVerificationActivity.b0 = this.M;
                        presentFragment(twoStepVerificationActivity, true);
                        xi6 xi6Var = this.j0;
                        if (xi6Var != null) {
                            an.h3(xi6Var);
                            this.j0 = null;
                            return;
                        }
                        return;
                    }
                case 8:
                    if (this.X == null) {
                        F0();
                        this.Q = true;
                        return;
                    }
                    String obj3 = this.n.getText().toString();
                    if (obj3.length() == 0) {
                        H0(false);
                        return;
                    }
                    byte[] k1 = an.k1(obj3);
                    F0();
                    Utilities.e.b(new sbe(this, k1, (byte) 0));
                    return;
                case 9:
                    finishFragment();
                    return;
                default:
                    return;
            }
        }
    }

    public final void L0(byte[] bArr, long j, byte[] bArr2, boolean z) {
        this.Y = bArr;
        this.a0 = bArr2;
        this.Z = j;
        this.c0 = z;
    }

    public final void M0(boolean z) {
        TL_account.Password password;
        Object obj;
        if (z && this.W && this.X.has_password) {
            F0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new rbe(this, (byte) 3));
            return;
        }
        String str = this.S;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            mfe.h(this.currentAccount).t();
            this.a0 = null;
            if (this.W) {
                passwordinputsettings.flags = 2;
                passwordinputsettings.email = "";
            } else {
                passwordinputsettings.flags = 3;
                passwordinputsettings.hint = "";
                passwordinputsettings.new_password_hash = new byte[0];
                passwordinputsettings.new_algo = new TLObject();
                passwordinputsettings.email = "";
            }
        } else {
            String str3 = this.T;
            if (str3 == null && (password = this.X) != null) {
                str3 = password.hint;
                this.T = str3;
            }
            if (str3 == null) {
                this.T = "";
            } else {
                str2 = str3;
            }
            if (str != null) {
                passwordinputsettings.flags |= 1;
                passwordinputsettings.hint = str2;
                passwordinputsettings.new_algo = this.X.new_algo;
            }
            if (this.U.length() > 0) {
                passwordinputsettings.flags |= 2;
                passwordinputsettings.email = this.U.trim();
            }
        }
        if (this.d0 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.code = this.d0;
            tLMethod.new_settings = passwordinputsettings;
            obj = tLMethod;
        } else {
            ?? tLMethod2 = new TLMethod();
            byte[] bArr = this.Y;
            if (bArr == null || bArr.length == 0 || (z && this.W)) {
                tLMethod2.password = new TLObject();
            }
            tLMethod2.new_settings = passwordinputsettings;
            obj = tLMethod2;
        }
        Object obj2 = obj;
        F0();
        Utilities.e.b(new io7(this, obj2, z, str, passwordinputsettings, (byte) 24));
    }

    public final void N0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ybe.N0(boolean):void");
    }

    public final void O0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        showDialog(dfVar);
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131742294, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.G(this.M, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(qo6.M0(2131743382, null), null);
        alertDialog$Builder.g(qo6.M0(2131750512, null), new qbe(this, (byte) 0));
        qsd.X((TextView) alertDialog$Builder.o().d(-2), ord.k7, null);
    }

    public final void Q0() {
        boolean z;
        if (this.c != null && this.simpleActionBar != null) {
            if (this.w.getScrollY() > this.c.getBottom() - an.M(8.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z != this.J) {
                this.J = z;
                ValueAnimator valueAnimator = this.I;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (!z) {
                    f2 = 1.0f;
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.I = ofFloat;
                ofFloat.addUpdateListener(new yrb(this, (byte) 19));
                this.I.setDuration(150L);
                this.I.start();
            }
        }
    }

    public final void R0() {
        boolean z;
        TextView textView;
        if (this.y == null) {
            return;
        }
        int i = 0;
        if (this.e.getVisibility() != 0 && this.h.getVisibility() != 0 && ((textView = this.f) == null || textView.getVisibility() != 0)) {
            z = false;
        } else {
            z = true;
        }
        iva ivaVar = this.y;
        if (!z) {
            i = 8;
        }
        ivaVar.setVisibility(i);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        char c;
        wo2[] wo2VarArr;
        int i2;
        int i3;
        boolean z;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new wbe(this));
        byte b = this.R;
        if (b == 5) {
            this.simpleActionBar.E().a(0, 2131231253).g(1, qo6.M0(2131754943, null));
        }
        if (!o0()) {
            q4b D = this.simpleActionBar.D(2, qo6.M0(2131747819, null), null, null);
            this.H = D;
            if (b != 5 && b != 4) {
                if (b != 2) {
                    D.a(false, false);
                }
            } else {
                D.c(false, false);
            }
        }
        TextView m0 = m0(context);
        this.h = m0;
        m0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final ybe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                ybe ybeVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = ybeVar.R;
                        if (b3 == 0) {
                            ybeVar.F0();
                            ?? tLMethod = new TLMethod();
                            tLMethod.code = ybeVar.d0;
                            ybeVar.getConnectionsManager().sendRequest(tLMethod, new rbe(ybeVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybeVar.getParentActivity());
                            String M0 = qo6.M0(2131742161, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.X = M0;
                            dfVar.V = qo6.M0(2131742162, null);
                            alertDialog$Builder.j(qo6.M0(2131742163, null), new qbe(ybeVar, (byte) 2));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            ybeVar.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            ybeVar.I0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (ybeVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = ybeVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = ybeVar.M;
                            ybeVar.presentFragment(twoStepVerificationActivity, true);
                            xi6 xi6Var = ybeVar.j0;
                            if (xi6Var != null) {
                                an.h3(xi6Var);
                                ybeVar.j0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ybeVar.K0();
                        return;
                    case 3:
                        byte b4 = ybeVar.R;
                        ybeVar.P = true;
                        TransformationMethod transformationMethod = ybeVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = ybeVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            qsd.s(ybeVar.K, ord.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                ybeVar.f0[3].L(-1);
                                qj9 animatedDrawable = ybeVar.a.getAnimatedDrawable();
                                qj9 qj9Var = ybeVar.f0[3];
                                if (animatedDrawable != qj9Var) {
                                    ybeVar.a.setAnimation(qj9Var);
                                    ybeVar.f0[3].J(18, false, false);
                                }
                                ybeVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            qsd.s(ybeVar.K, ord.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                ybeVar.f0[3].L(18);
                                qj9 animatedDrawable2 = ybeVar.a.getAnimatedDrawable();
                                qj9 qj9Var2 = ybeVar.f0[3];
                                if (animatedDrawable2 != qj9Var2) {
                                    ybeVar.a.setAnimation(qj9Var2);
                                }
                                ybeVar.f0[3].P(false, 0.0f);
                                ybeVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = ybeVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        ybeVar.P = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ybeVar.getParentActivity());
                        alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(qo6.M0(2131745679, null), new qbe(ybeVar, (byte) 1));
                        String M02 = qo6.M0(2131745654, null);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = M02;
                        dfVar2.X = qo6.M0(2131745635, null);
                        ybeVar.showDialog(dfVar2);
                        return;
                    default:
                        ybeVar.p0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b == 2 && an.Q1()) {
            this.a.setVisibility(8);
        } else if (!o0()) {
            tj9 tj9Var = this.a;
            Point point = an.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            tj9Var.setVisibility(i);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i4 = ord.A6;
        qsd.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
        x8b x8bVar = new x8b(context);
        this.d = x8bVar;
        x8bVar.setTag(-33024);
        qsd.X(this.d, ord.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(an.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
        TextView m02 = m0(context);
        this.e = m02;
        m02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final ybe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                ybe ybeVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = ybeVar.R;
                        if (b3 == 0) {
                            ybeVar.F0();
                            ?? tLMethod = new TLMethod();
                            tLMethod.code = ybeVar.d0;
                            ybeVar.getConnectionsManager().sendRequest(tLMethod, new rbe(ybeVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybeVar.getParentActivity());
                            String M0 = qo6.M0(2131742161, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.X = M0;
                            dfVar.V = qo6.M0(2131742162, null);
                            alertDialog$Builder.j(qo6.M0(2131742163, null), new qbe(ybeVar, (byte) 2));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            ybeVar.showDialog(dfVar);
                            TextView textView3 = (TextView) dfVar.d(-1);
                            if (textView3 != null) {
                                qsd.X(textView3, ord.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            ybeVar.I0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (ybeVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = ybeVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = ybeVar.M;
                            ybeVar.presentFragment(twoStepVerificationActivity, true);
                            xi6 xi6Var = ybeVar.j0;
                            if (xi6Var != null) {
                                an.h3(xi6Var);
                                ybeVar.j0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ybeVar.K0();
                        return;
                    case 3:
                        byte b4 = ybeVar.R;
                        ybeVar.P = true;
                        TransformationMethod transformationMethod = ybeVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = ybeVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            qsd.s(ybeVar.K, ord.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                ybeVar.f0[3].L(-1);
                                qj9 animatedDrawable = ybeVar.a.getAnimatedDrawable();
                                qj9 qj9Var = ybeVar.f0[3];
                                if (animatedDrawable != qj9Var) {
                                    ybeVar.a.setAnimation(qj9Var);
                                    ybeVar.f0[3].J(18, false, false);
                                }
                                ybeVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            qsd.s(ybeVar.K, ord.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                ybeVar.f0[3].L(18);
                                qj9 animatedDrawable2 = ybeVar.a.getAnimatedDrawable();
                                qj9 qj9Var2 = ybeVar.f0[3];
                                if (animatedDrawable2 != qj9Var2) {
                                    ybeVar.a.setAnimation(qj9Var2);
                                }
                                ybeVar.f0[3].P(false, 0.0f);
                                ybeVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = ybeVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        ybeVar.P = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ybeVar.getParentActivity());
                        alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(qo6.M0(2131745679, null), new qbe(ybeVar, (byte) 1));
                        String M02 = qo6.M0(2131745654, null);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = M02;
                        dfVar2.X = qo6.M0(2131745635, null);
                        ybeVar.showDialog(dfVar2);
                        return;
                    default:
                        ybeVar.p0();
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        this.b.setGravity(17);
        qsd.X(this.b, ord.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(an.o());
        this.b.setBackground(grd.f(ord.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final ybe b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                ybe ybeVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = ybeVar.R;
                        if (b3 == 0) {
                            ybeVar.F0();
                            ?? tLMethod = new TLMethod();
                            tLMethod.code = ybeVar.d0;
                            ybeVar.getConnectionsManager().sendRequest(tLMethod, new rbe(ybeVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybeVar.getParentActivity());
                            String M0 = qo6.M0(2131742161, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.X = M0;
                            dfVar.V = qo6.M0(2131742162, null);
                            alertDialog$Builder.j(qo6.M0(2131742163, null), new qbe(ybeVar, (byte) 2));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            ybeVar.showDialog(dfVar);
                            TextView textView32 = (TextView) dfVar.d(-1);
                            if (textView32 != null) {
                                qsd.X(textView32, ord.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            ybeVar.I0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (ybeVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = ybeVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = ybeVar.M;
                            ybeVar.presentFragment(twoStepVerificationActivity, true);
                            xi6 xi6Var = ybeVar.j0;
                            if (xi6Var != null) {
                                an.h3(xi6Var);
                                ybeVar.j0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ybeVar.K0();
                        return;
                    case 3:
                        byte b4 = ybeVar.R;
                        ybeVar.P = true;
                        TransformationMethod transformationMethod = ybeVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = ybeVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            qsd.s(ybeVar.K, ord.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                ybeVar.f0[3].L(-1);
                                qj9 animatedDrawable = ybeVar.a.getAnimatedDrawable();
                                qj9 qj9Var = ybeVar.f0[3];
                                if (animatedDrawable != qj9Var) {
                                    ybeVar.a.setAnimation(qj9Var);
                                    ybeVar.f0[3].J(18, false, false);
                                }
                                ybeVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            qsd.s(ybeVar.K, ord.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                ybeVar.f0[3].L(18);
                                qj9 animatedDrawable2 = ybeVar.a.getAnimatedDrawable();
                                qj9 qj9Var2 = ybeVar.f0[3];
                                if (animatedDrawable2 != qj9Var2) {
                                    ybeVar.a.setAnimation(qj9Var2);
                                }
                                ybeVar.f0[3].P(false, 0.0f);
                                ybeVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = ybeVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        ybeVar.P = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ybeVar.getParentActivity());
                        alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(qo6.M0(2131745679, null), new qbe(ybeVar, (byte) 1));
                        String M02 = qo6.M0(2131745654, null);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = M02;
                        dfVar2.X = qo6.M0(2131745635, null);
                        ybeVar.showDialog(dfVar2);
                        return;
                    default:
                        ybeVar.p0();
                        return;
                }
            }
        });
        if (b != 6 && b != 7 && b != 9) {
            c = 2;
            this.c.setTypeface(an.o());
            this.c.setTextSize(1, 20.0f);
        } else {
            c = 2;
            this.c.setTypeface(an.o());
            this.c.setTextSize(1, 24.0f);
        }
        t1 t1Var = new t1(context, (byte) 9);
        this.x = t1Var;
        t1Var.setOrientation(1);
        lga lgaVar = new lga(context, this.x, this.resourceProvider, false);
        this.w = lgaVar;
        lgaVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (o0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, tzg.r(-2, -2, 1));
            this.x.addView(this.c, tzg.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, tzg.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), tzg.o(-1, 82));
            asb asbVar = new asb((byte) 6, context, this);
            asbVar.addView(this.w, tzg.c(-1.0f, -1));
            asbVar.addView(this.b, tzg.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = asbVar;
        } else {
            ub1 ub1Var = new ub1((byte) 10, context, this);
            ub1Var.addView(this.w);
            this.w.P.add(new pbe(this, (byte) 6));
            this.x.addView(this.a, tzg.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, tzg.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, tzg.t(-1, -2, 49, 0, 8, 0, 0));
            this.x.addView(new Space(context), tzg.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            qsd.v(this.n, ord.f6, null);
            qsd.X(this.n, i4, null);
            qsd.D(this.n, ord.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(an.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new vbe(this, (byte) 0));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, tzg.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 4, context, this);
            this.K = e7Var;
            e7Var.setImageResource(2131232239);
            this.K.setScaleType(scaleType);
            this.K.setContentDescription(qo6.M0(2131743381, null));
            e7 e7Var2 = this.K;
            int i5 = ord.c6;
            qsd.R(e7Var2, ord.d0(ord.v0(null, i5, false), 1, -1), null, qsd.M(i5), null);
            qsd.s(this.K, ord.Ie, null, PorterDuff.Mode.MULTIPLY);
            an.Y3(this.K, false, 0.1f, true, false);
            this.K.setOnClickListener(new View.OnClickListener(this) {
                public final ybe b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r2;
                    ybe ybeVar = this.b;
                    switch (b2) {
                        case 0:
                            byte b3 = ybeVar.R;
                            if (b3 == 0) {
                                ybeVar.F0();
                                ?? tLMethod = new TLMethod();
                                tLMethod.code = ybeVar.d0;
                                ybeVar.getConnectionsManager().sendRequest(tLMethod, new rbe(ybeVar, (byte) 1));
                                return;
                            } else if (b3 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybeVar.getParentActivity());
                                String M0 = qo6.M0(2131742161, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = M0;
                                dfVar.V = qo6.M0(2131742162, null);
                                alertDialog$Builder.j(qo6.M0(2131742163, null), new qbe(ybeVar, (byte) 2));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                ybeVar.showDialog(dfVar);
                                TextView textView32 = (TextView) dfVar.d(-1);
                                if (textView32 != null) {
                                    qsd.X(textView32, ord.k7, null);
                                    return;
                                }
                                return;
                            } else if (b3 == 2) {
                                ybeVar.I0();
                                return;
                            } else {
                                return;
                            }
                        case 1:
                            if (ybeVar.R == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.a0 = true;
                                twoStepVerificationActivity.H = ybeVar.X;
                                twoStepVerificationActivity.I = false;
                                twoStepVerificationActivity.b0 = ybeVar.M;
                                ybeVar.presentFragment(twoStepVerificationActivity, true);
                                xi6 xi6Var = ybeVar.j0;
                                if (xi6Var != null) {
                                    an.h3(xi6Var);
                                    ybeVar.j0 = null;
                                    return;
                                }
                                return;
                            }
                            return;
                        case 2:
                            ybeVar.K0();
                            return;
                        case 3:
                            byte b4 = ybeVar.R;
                            ybeVar.P = true;
                            TransformationMethod transformationMethod = ybeVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = ybeVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                qsd.s(ybeVar.K, ord.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                    ybeVar.f0[3].L(-1);
                                    qj9 animatedDrawable = ybeVar.a.getAnimatedDrawable();
                                    qj9 qj9Var = ybeVar.f0[3];
                                    if (animatedDrawable != qj9Var) {
                                        ybeVar.a.setAnimation(qj9Var);
                                        ybeVar.f0[3].J(18, false, false);
                                    }
                                    ybeVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                qsd.s(ybeVar.K, ord.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                    ybeVar.f0[3].L(18);
                                    qj9 animatedDrawable2 = ybeVar.a.getAnimatedDrawable();
                                    qj9 qj9Var2 = ybeVar.f0[3];
                                    if (animatedDrawable2 != qj9Var2) {
                                        ybeVar.a.setAnimation(qj9Var2);
                                    }
                                    ybeVar.f0[3].P(false, 0.0f);
                                    ybeVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = ybeVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            ybeVar.P = false;
                            return;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ybeVar.getParentActivity());
                            alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder2.j(qo6.M0(2131745679, null), new qbe(ybeVar, (byte) 1));
                            String M02 = qo6.M0(2131745654, null);
                            df dfVar2 = alertDialog$Builder2.a;
                            dfVar2.V = M02;
                            dfVar2.X = qo6.M0(2131745635, null);
                            ybeVar.showDialog(dfVar2);
                            return;
                        default:
                            ybeVar.p0();
                            return;
                    }
                }
            });
            linearLayout.addView(this.K, tzg.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new xbe(this, (byte) 0));
            this.r.addView(linearLayout, tzg.e(-1, -2, 16));
            this.x.addView(this.r, tzg.o(-1, -2));
            da3 da3Var = new da3(context);
            this.e0 = da3Var;
            da3Var.setVisibility(8);
            ub1Var.addView(this.e0);
            gs6 gs6Var = new gs6((byte) 3, context, this);
            this.s = gs6Var;
            gs6Var.setTag(-33024);
            this.s.b(6, 1);
            for (wo2 wo2Var : this.s.f) {
                wo2Var.setShowSoftInputOnFocusCompat(!n0());
                wo2Var.addTextChangedListener(new ad2(this));
                wo2Var.setOnFocusChangeListener(new lv0(this, (byte) 20));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, tzg.t(-2, -2, 1, 0, 4, 0, 8));
            iva ivaVar = new iva(context, (de9) null);
            this.y = ivaVar;
            this.x.addView(ivaVar, tzg.o(-1, -2));
            this.x.addView(this.e, tzg.o(-1, 50));
            if (b == 4) {
                TextView m03 = m0(context);
                this.f = m03;
                m03.setText(qo6.M0(2131745637, null));
                this.x.addView(this.f, tzg.o(-1, 50));
                this.f.setOnClickListener(new View.OnClickListener(this) {
                    public final ybe b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        ybe ybeVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = ybeVar.R;
                                if (b3 == 0) {
                                    ybeVar.F0();
                                    ?? tLMethod = new TLMethod();
                                    tLMethod.code = ybeVar.d0;
                                    ybeVar.getConnectionsManager().sendRequest(tLMethod, new rbe(ybeVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybeVar.getParentActivity());
                                    String M0 = qo6.M0(2131742161, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.X = M0;
                                    dfVar.V = qo6.M0(2131742162, null);
                                    alertDialog$Builder.j(qo6.M0(2131742163, null), new qbe(ybeVar, (byte) 2));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    ybeVar.showDialog(dfVar);
                                    TextView textView32 = (TextView) dfVar.d(-1);
                                    if (textView32 != null) {
                                        qsd.X(textView32, ord.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    ybeVar.I0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (ybeVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = ybeVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = ybeVar.M;
                                    ybeVar.presentFragment(twoStepVerificationActivity, true);
                                    xi6 xi6Var = ybeVar.j0;
                                    if (xi6Var != null) {
                                        an.h3(xi6Var);
                                        ybeVar.j0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                ybeVar.K0();
                                return;
                            case 3:
                                byte b4 = ybeVar.R;
                                ybeVar.P = true;
                                TransformationMethod transformationMethod = ybeVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = ybeVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    qsd.s(ybeVar.K, ord.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                        ybeVar.f0[3].L(-1);
                                        qj9 animatedDrawable = ybeVar.a.getAnimatedDrawable();
                                        qj9 qj9Var = ybeVar.f0[3];
                                        if (animatedDrawable != qj9Var) {
                                            ybeVar.a.setAnimation(qj9Var);
                                            ybeVar.f0[3].J(18, false, false);
                                        }
                                        ybeVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    qsd.s(ybeVar.K, ord.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                        ybeVar.f0[3].L(18);
                                        qj9 animatedDrawable2 = ybeVar.a.getAnimatedDrawable();
                                        qj9 qj9Var2 = ybeVar.f0[3];
                                        if (animatedDrawable2 != qj9Var2) {
                                            ybeVar.a.setAnimation(qj9Var2);
                                        }
                                        ybeVar.f0[3].P(false, 0.0f);
                                        ybeVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = ybeVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                ybeVar.P = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ybeVar.getParentActivity());
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(qo6.M0(2131745679, null), new qbe(ybeVar, (byte) 1));
                                String M02 = qo6.M0(2131745654, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                dfVar2.X = qo6.M0(2131745635, null);
                                ybeVar.showDialog(dfVar2);
                                return;
                            default:
                                ybeVar.p0();
                                return;
                        }
                    }
                });
            }
            this.x.addView(this.h, tzg.o(-1, 50));
            this.fragmentView = ub1Var;
        }
        qsd.h(ord.U6, null, this.fragmentView);
        String str = "";
        switch (b) {
            case 0:
            case 1:
                int i6 = 2131745977;
                if (this.X.has_password) {
                    this.simpleActionBar.setTitle(qo6.M0(2131746775, null));
                    this.c.setText(qo6.M0(2131746775, null));
                } else {
                    if (b == 0) {
                        i2 = 2131751628;
                    } else {
                        i2 = 2131745977;
                    }
                    String M0 = qo6.M0(i2, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.d0)) {
                    this.h.setVisibility(0);
                    this.h.setText(qo6.M0(2131742163, null));
                }
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                if (b == 0) {
                    i3 = 2131751039;
                } else {
                    i3 = 2131745977;
                }
                editTextBoldCursor2.setHint(qo6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor3 = this.n;
                if (b == 0) {
                    i6 = 2131751039;
                }
                editTextBoldCursor3.setContentDescription(qo6.M0(i6, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                if (b == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.L = z;
                an.Y3(this.K, false, 0.1f, true, false);
                qj9[] qj9VarArr = new qj9[7];
                this.f0 = qj9VarArr;
                qj9VarArr[0] = new qj9(2131624322, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[1] = new qj9(2131624323, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[c] = new qj9(2131624315, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[3] = new qj9(2131624324, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[4] = new qj9(2131624321, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[5] = new qj9(2131624320, an.M(120.0f), an.M(120.0f), true, null);
                this.f0[6] = new qj9(2131624325, an.M(120.0f), an.M(120.0f), true, null);
                qj9 qj9Var = this.f0[6];
                qj9Var.h = true;
                qj9Var.L(19);
                this.f0[c].O(97, this.i0);
                N0(true);
                if (b == 1) {
                    pbe pbeVar = this.g0;
                    if (pbeVar != null) {
                        an.r(pbeVar);
                    }
                    this.a.setAnimation(this.f0[6]);
                    this.a.d();
                    break;
                } else {
                    EditTextBoldCursor editTextBoldCursor4 = this.n;
                    ArrayList arrayList = editTextBoldCursor4.j1;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TextWatcher textWatcher = (TextWatcher) obj;
                        textWatcher.beforeTextChanged("", 0, editTextBoldCursor4.length(), editTextBoldCursor4.length());
                        textWatcher.onTextChanged(editTextBoldCursor4.getText(), 0, editTextBoldCursor4.length(), editTextBoldCursor4.length());
                        textWatcher.afterTextChanged(editTextBoldCursor4.getText());
                    }
                    N0(true);
                    break;
                }
            case 2:
                this.simpleActionBar.setTitle(qo6.M0(2131747009, null));
                this.h.setVisibility(0);
                this.h.setText(qo6.M0(2131742163, null));
                this.c.setText(qo6.M0(2131747009, null));
                this.d.setText(qo6.M0(2131747008, null));
                this.d.setVisibility(0);
                this.n.setHint(qo6.M0(2131747007, null));
                this.n.setContentDescription(qo6.M0(2131747007, null));
                this.n.setImeOptions(268435461);
                this.a.f(2131624317, 120, 120, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(qo6.M0(2131745908, null));
                if (!this.c0) {
                    this.h.setText(qo6.M0(2131742163, null));
                }
                this.c.setText(qo6.M0(2131745908, null));
                this.d.setText(qo6.M0(2131745909, null));
                this.d.setVisibility(0);
                this.n.setHint(qo6.M0(2131746941, null));
                this.n.setContentDescription(qo6.M0(2131746941, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(2131624316, 120, 120, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(qo6.M0(2131747002, null));
                this.c.setText(qo6.M0(2131747002, null));
                this.e0.setVisibility(0);
                this.r.setVisibility(8);
                String str2 = this.X.email_unconfirmed_pattern;
                if (str2 != null) {
                    str = str2;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                int indexOf = str.indexOf(42);
                int lastIndexOf = str.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj2 = new Object();
                    obj2.a |= 256;
                    obj2.b = indexOf;
                    int i8 = lastIndexOf + 1;
                    obj2.c = i8;
                    valueOf.setSpan(new hqd(obj2, 0), indexOf, i8, 0);
                }
                this.d.setText(an.n0(qo6.M0(2131745641, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(2131624319, 120, 120, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(qo6.M0(2131743068, null));
                this.c.setText(qo6.M0(2131743068, null));
                this.r.setVisibility(8);
                this.e0.setVisibility(0);
                x8b x8bVar2 = this.d;
                String str3 = this.X.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                x8bVar2.setText(qo6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(qo6.M0(2131745682, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final ybe b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        ybe ybeVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = ybeVar.R;
                                if (b3 == 0) {
                                    ybeVar.F0();
                                    ?? tLMethod = new TLMethod();
                                    tLMethod.code = ybeVar.d0;
                                    ybeVar.getConnectionsManager().sendRequest(tLMethod, new rbe(ybeVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybeVar.getParentActivity());
                                    String M02 = qo6.M0(2131742161, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.X = M02;
                                    dfVar.V = qo6.M0(2131742162, null);
                                    alertDialog$Builder.j(qo6.M0(2131742163, null), new qbe(ybeVar, (byte) 2));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    ybeVar.showDialog(dfVar);
                                    TextView textView32 = (TextView) dfVar.d(-1);
                                    if (textView32 != null) {
                                        qsd.X(textView32, ord.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    ybeVar.I0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (ybeVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = ybeVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = ybeVar.M;
                                    ybeVar.presentFragment(twoStepVerificationActivity, true);
                                    xi6 xi6Var = ybeVar.j0;
                                    if (xi6Var != null) {
                                        an.h3(xi6Var);
                                        ybeVar.j0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                ybeVar.K0();
                                return;
                            case 3:
                                byte b4 = ybeVar.R;
                                ybeVar.P = true;
                                TransformationMethod transformationMethod = ybeVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = ybeVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    qsd.s(ybeVar.K, ord.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                        ybeVar.f0[3].L(-1);
                                        qj9 animatedDrawable = ybeVar.a.getAnimatedDrawable();
                                        qj9 qj9Var2 = ybeVar.f0[3];
                                        if (animatedDrawable != qj9Var2) {
                                            ybeVar.a.setAnimation(qj9Var2);
                                            ybeVar.f0[3].J(18, false, false);
                                        }
                                        ybeVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    qsd.s(ybeVar.K, ord.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && ybeVar.n.length() > 0 && ybeVar.n.hasFocus()) {
                                        ybeVar.f0[3].L(18);
                                        qj9 animatedDrawable2 = ybeVar.a.getAnimatedDrawable();
                                        qj9 qj9Var22 = ybeVar.f0[3];
                                        if (animatedDrawable2 != qj9Var22) {
                                            ybeVar.a.setAnimation(qj9Var22);
                                        }
                                        ybeVar.f0[3].P(false, 0.0f);
                                        ybeVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = ybeVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                ybeVar.P = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ybeVar.getParentActivity());
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(qo6.M0(2131745679, null), new qbe(ybeVar, (byte) 1));
                                String M022 = qo6.M0(2131745654, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M022;
                                dfVar2.X = qo6.M0(2131745635, null);
                                ybeVar.showDialog(dfVar2);
                                return;
                            default:
                                ybeVar.p0();
                                return;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(2131624319, 120, 120, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(qo6.M0(2131743380, null));
                this.d.setText(qo6.M0(2131745104, null));
                this.b.setText(qo6.M0(2131743382, null));
                this.d.setVisibility(0);
                this.a.f(2131624318, 140, 140, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(qo6.M0(2131743384, null));
                this.d.setText(qo6.M0(2131743383, null));
                if (this.b0) {
                    this.b.setText(qo6.M0(2131743386, null));
                } else {
                    boolean z2 = this.N;
                    TextView textView4 = this.b;
                    if (z2) {
                        textView4.setText(qo6.M0(2131751694, null));
                    } else {
                        textView4.setText(qo6.M0(2131743385, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624369, 160, 160, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(qo6.M0(2131746781, null));
                this.c.setText(qo6.M0(2131746781, null));
                this.d.setText(qo6.M0(2131752083, null));
                this.d.setVisibility(0);
                this.e.setText(qo6.M0(2131750509, null));
                this.e.setVisibility(0);
                this.n.setHint(qo6.M0(2131748365, null));
                this.n.setContentDescription(qo6.M0(2131748365, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624375, 120, 120, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(qo6.M0(2131752082, null));
                this.d.setText(qo6.M0(2131752081, null));
                this.b.setText(qo6.M0(2131752084, null));
                this.d.setVisibility(0);
                this.a.f(2131624374, 140, 140, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor5 = this.n;
        if (editTextBoldCursor5 != null) {
            editTextBoldCursor5.addTextChangedListener(new xbe(this, (byte) 1));
        }
        R0();
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    @Override
    public final void finishFragment() {
        if (this.M >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle m = sw2.m("afterSignup", true);
            lw6 lw6Var = new lw6();
            lw6Var.B0(m);
            presentFragment(lw6Var, true);
            return;
        }
        super.finishFragment();
    }

    @Override
    public final lga getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.B6));
        return arrayList;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        byte b = this.R;
        if (b != 7 && b != 9) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.M >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void l0(Runnable runnable) {
        int i = 0;
        while (true) {
            gs6 gs6Var = this.s;
            wo2[] wo2VarArr = gs6Var.f;
            if (i < wo2VarArr.length) {
                wo2 wo2Var = wo2VarArr[i];
                wo2Var.postDelayed(new cf8(wo2Var, (byte) 1), i * 75);
                i++;
            } else {
                gs6Var.postDelayed(new rud(this, runnable, (byte) 21), (wo2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean n0() {
        byte b = this.R;
        if ((b == 5 || b == 4) && !an.S1()) {
            Point point = an.q;
            if (point.x < point.y && !an.E1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o0() {
        byte b = this.R;
        if (b != 6 && b != 9 && b != 7) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.M >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            if (z) {
                P0();
                return false;
            }
            return false;
        }
        if (z) {
            finishFragment();
        }
        return true;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        int i2 = 0;
        if (this.a != null) {
            if (this.R == 2 && an.Q1()) {
                this.a.setVisibility(8);
            } else if (!o0()) {
                tj9 tj9Var = this.a;
                Point point = an.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                tj9Var.setVisibility(i);
            }
        }
        da3 da3Var = this.e0;
        if (da3Var != null) {
            if (!n0()) {
                i2 = 8;
            }
            da3Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = false;
        pbe pbeVar = this.g0;
        if (pbeVar != null) {
            an.r(pbeVar);
            this.g0 = null;
        }
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                qj9[] qj9VarArr = this.f0;
                if (i >= qj9VarArr.length) {
                    break;
                }
                qj9VarArr[i].y(false);
                i++;
            }
            this.f0 = null;
        }
        an.C2(getParentActivity(), this.classGuid);
        if (n0()) {
            an.D2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.V = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.V = false;
        an.a3(getParentActivity(), this.classGuid);
        if (n0()) {
            an.b3(getParentActivity(), this.classGuid);
            an.x1(this.fragmentView);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !n0()) {
                an.i3(new pbe(this, (byte) 1), 200L);
            }
            gs6 gs6Var = this.s;
            if (gs6Var != null && gs6Var.getVisibility() == 0) {
                an.i3(new pbe(this, (byte) 2), 200L);
            }
        }
    }

    public final void p0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new cj2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131745681, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = qo6.M0(2131743380, null);
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        showDialog(dfVar);
    }

    public final void q0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        e38.f(this.currentAccount).k(e38.r0, new Object[0]);
        finishFragment();
    }

    public final void r0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            if (!TwoStepVerificationActivity.j0(password, false)) {
                dl.u0(getParentActivity(), qo6.M0(2131743269, null), true);
                return;
            }
            this.W = !TextUtils.isEmpty(this.X.email_unconfirmed_pattern);
            TwoStepVerificationActivity.n0(this.X);
            if (!this.V && this.b0) {
                TL_account.Password password2 = this.X;
                if (password2.has_password) {
                    n6c n6cVar = password2.current_algo;
                    w7c w7cVar = password2.new_secure_algo;
                    byte[] bArr = password2.secure_random;
                    if (password2.has_recovery) {
                        str = "1";
                    } else {
                        str = null;
                    }
                    String str2 = password2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.W && n6cVar != null) {
                        e38.f(this.currentAccount).k(e38.r0, null, n6cVar, w7cVar, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.Q) {
                E0();
                K0();
            }
            e38.f(this.currentAccount).k(e38.s0, this.X);
        }
    }

    public final void s0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            TwoStepVerificationActivity.n0(password);
            e38.f(this.currentAccount).k(e38.s0, this.X);
            K0();
        }
    }

    public final void t0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new rbe(this, (byte) 4), 8);
            return;
        }
        E0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(qo6.M0(2131752080, null));
            qsd.X(this.d, ord.j7, null);
            H0(true);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = qo6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = qo6.G(intValue / 60, "Minutes", new Object[0]);
            }
            O0(qo6.M0(2131689472, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            O0(qo6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void u0(byte[] bArr) {
        byte[] bArr2;
        ?? tLMethod = new TLMethod();
        n6c n6cVar = this.X.current_algo;
        if (n6cVar instanceof o6c) {
            bArr2 = c6h.c(bArr, (o6c) n6cVar);
        } else {
            bArr2 = null;
        }
        x3b x3bVar = new x3b(this, bArr2, (byte) 25);
        TL_account.Password password = this.X;
        n6c n6cVar2 = password.current_algo;
        if (n6cVar2 instanceof o6c) {
            d4c d = c6h.d(bArr2, password.srp_id, password.srp_B, (o6c) n6cVar2);
            tLMethod.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                x3bVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, x3bVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        x3bVar.run(null, tL_error2);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(String str) {
        ybe ybeVar = new ybe(this.currentAccount, 0, this.X);
        ybeVar.N = this.N;
        ybeVar.O.addAll(this.O);
        ybeVar.O.add(this);
        ybeVar.d0 = str;
        ybeVar.M = this.M;
        presentFragment(ybeVar, true);
    }

    public final void w0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        e38 f = e38.f(this.currentAccount);
        byte[] bArr = this.Y;
        TL_account.Password password = this.X;
        f.k(e38.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.U, this.T, null, this.S);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.X;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.I0(password2, this.Y, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        e38.f(this.currentAccount).k(e38.s0, this.X);
        xi6 xi6Var = this.j0;
        if (xi6Var != null) {
            an.h3(xi6Var);
            this.j0 = null;
        }
    }

    public final void x0() {
        if (this.X.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(qo6.M0(2131747396, null), new qbe(this, (byte) 4));
            boolean z = this.X.has_recovery;
            df dfVar = alertDialog$Builder.a;
            if (z) {
                dfVar.X = qo6.M0(2131742160, null);
            } else {
                dfVar.X = qo6.M0(2131742159, null);
            }
            dfVar.V = qo6.M0(2131742144, null);
            Dialog showDialog = showDialog(dfVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
                return;
            }
            return;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TL_account.Password password = this.X;
        password.has_password = true;
        password.has_recovery = true;
        password.email_unconfirmed_pattern = "";
        ybe ybeVar = new ybe(7, password);
        ybeVar.N = this.N;
        ybeVar.L0(this.Y, this.Z, this.a0, this.c0);
        ybeVar.O.addAll(arrayList);
        ybeVar.b0 = this.b0;
        ybeVar.M = this.M;
        presentFragment(ybeVar, true);
        e38 f = e38.f(this.currentAccount);
        byte[] bArr = this.Y;
        TL_account.Password password2 = this.X;
        f.k(e38.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.U, this.T, null, this.S);
        e38.f(this.currentAccount).k(e38.s0, this.X);
    }

    public final void y0(TLRPC.TL_error tL_error) {
        E0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            TL_account.Password password = this.X;
            password.has_recovery = false;
            password.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.I0(password, this.Y, this.Z, this.a0);
            twoStepVerificationActivity.b0 = this.M;
            presentFragment(twoStepVerificationActivity, true);
            e38.f(this.currentAccount).k(e38.t0, new Object[0]);
            xi6 xi6Var = this.j0;
            if (xi6Var != null) {
                an.h3(xi6Var);
                this.j0 = null;
            }
        }
    }

    public final void z0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.X = password;
            TwoStepVerificationActivity.n0(password);
            M0(z);
            e38.f(this.currentAccount).k(e38.s0, this.X);
        }
    }

    public void J0() {
    }

    public ybe(int i, TL_account.Password password) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new pbe(this, (byte) 8);
        this.i0 = new pbe(this, (byte) 0);
        this.R = i;
        this.X = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new rbe(this, (byte) 0), 10);
            return;
        }
        this.W = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
    }
}
