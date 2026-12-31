package org.telegram.ui;

import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public led H;
    public boolean I;
    public byte[] J;
    public long K;
    public byte[] L;
    public boolean M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public qma a;
    public boolean a0;
    public rb9 b;
    public int b0;
    public soa c;
    public byte c0;
    private int changePasswordRow;
    public LinearLayout d;
    public String d0;
    public d79 e;
    public def e0;
    public TextView f;
    public final zdf f0;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public bf s;
    private int turnPasswordOffRow;
    public j44 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.I = true;
        this.J = new byte[0];
        this.b0 = -1;
        this.f0 = new zdf(this, (byte) 0);
    }

    public static int e0(TwoStepVerificationActivity twoStepVerificationActivity) {
        return twoStepVerificationActivity.changePasswordRow;
    }

    public static int f0(TwoStepVerificationActivity twoStepVerificationActivity) {
        return twoStepVerificationActivity.turnPasswordOffRow;
    }

    public static boolean i0(led ledVar, boolean z) {
        if (z) {
            if (!(ledVar.current_algo instanceof wmc)) {
                return true;
            }
            return false;
        } else if (!(ledVar.new_algo instanceof wmc) && !(ledVar.current_algo instanceof wmc) && !(ledVar.new_secure_algo instanceof ytc)) {
            return true;
        } else {
            return false;
        }
    }

    public static void m0(led ledVar) {
        umc umcVar = ledVar.new_algo;
        if (umcVar instanceof vmc) {
            vmc vmcVar = (vmc) umcVar;
            byte[] bArr = new byte[vmcVar.salt1.length + 32];
            Utilities.b.nextBytes(bArr);
            byte[] bArr2 = vmcVar.salt1;
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            vmcVar.salt1 = bArr;
        }
        vtc vtcVar = ledVar.new_secure_algo;
        if (vtcVar instanceof wtc) {
            wtc wtcVar = (wtc) vtcVar;
            byte[] bArr3 = new byte[wtcVar.salt.length + 32];
            Utilities.b.nextBytes(bArr3);
            byte[] bArr4 = wtcVar.salt;
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            wtcVar.salt = bArr3;
        }
    }

    public final void A0() {
        bf bfVar;
        soa soaVar = this.c;
        if (soaVar != null) {
            soaVar.b(false);
        }
        if (!this.I || (bfVar = this.s) == null) {
            return;
        }
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        this.s = null;
    }

    public final void B0(boolean z) {
        if (getParentActivity() != null && !getParentActivity().isFinishing() && this.s == null) {
            if (!this.I) {
                soa soaVar = this.c;
                if (soaVar != null) {
                    soaVar.b(true);
                    return;
                }
                return;
            }
            bf bfVar = new bf(3, null, getParentActivity());
            this.s = bfVar;
            bfVar.m0 = false;
            if (z) {
                bfVar.r(300L);
            } else {
                bfVar.show();
            }
        }
    }

    public final void C0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.r.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            this.r.setText("");
        }
        pm.F3(5.0f, this.n, null);
    }

    public final void D0() {
        led ledVar = this.H;
        if (ledVar.pending_reset_date == 0 && ledVar.has_recovery) {
            B0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ewd((byte) 17), new ydf(this, (byte) 1), 10);
        } else if (getParentActivity() != null) {
            if (this.H.pending_reset_date != 0) {
                if (getConnectionsManager().getCurrentTime() > this.H.pending_reset_date) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(rf6.M0(2131745646, null), new m65(this, (byte) 4));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    String M0 = rf6.M0(2131745621, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131745594, null);
                    showDialog(bfVar);
                    TextView textView = (TextView) bfVar.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.k7, null);
                        return;
                    }
                    return;
                }
                j0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(rf6.M0(2131745646, null), new m65(this, (byte) 5));
            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
            String M02 = rf6.M0(2131745621, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M02;
            bfVar2.X = rf6.M0(2131745600, null);
            showDialog(bfVar2);
        }
    }

    public final void E0(Runnable runnable) {
        boolean z;
        byte[] bArr;
        led ledVar = this.H;
        if (ledVar != null && ledVar.current_algo != null && (bArr = this.J) != null && bArr.length > 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (ledVar != null) {
            z = true;
        } else {
            z = false;
        }
        z0(runnable, true, z);
    }

    public final void F0() {
        if (!this.I) {
            String obj = this.r.getText().toString();
            if (obj.length() == 0) {
                C0(false);
                return;
            }
            byte[] k1 = pm.k1(obj);
            B0(false);
            Utilities.e.b(new mwe(this, k1, (byte) 22));
        }
    }

    public final void H0() {
        B0(true);
        getConnectionsManager().sendRequest(new ewd((byte) 14), new ydf(this, (byte) 6));
    }

    public final void I0(led ledVar, byte[] bArr, long j, byte[] bArr2) {
        boolean z;
        this.H = ledVar;
        this.J = bArr;
        this.L = bArr2;
        this.K = j;
        if ((bArr != null && bArr.length > 0) || !ledVar.has_password) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
    }

    public final void J0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        showDialog(bfVar);
    }

    public final void K0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131742257, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.G(this.b0, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(rf6.M0(2131743346, null), null);
        alertDialog$Builder.g(rf6.M0(2131750512, null), new m65(this, (byte) 1));
        bwe.X((TextView) alertDialog$Builder.o().d(-2), ave.k7, null);
    }

    public final void L0() {
        boolean z;
        led ledVar;
        int i;
        String str;
        int i2;
        int i3;
        int i4 = this.Z;
        int i5 = this.S;
        int i6 = this.W;
        int i7 = this.X;
        int i8 = this.Y;
        int i9 = this.changePasswordRow;
        int i10 = this.N;
        int i11 = this.P;
        int i12 = this.Q;
        this.Z = 0;
        this.N = -1;
        this.O = -1;
        this.changePasswordRow = -1;
        this.turnPasswordOffRow = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.X = -1;
        this.Y = -1;
        boolean z2 = this.x;
        if (!z2 && this.H != null && !this.I) {
            z = true;
        } else {
            z = false;
        }
        int i13 = 2;
        if (z) {
            this.S = 0;
            this.U = 1;
            this.Z = 3;
            this.V = 2;
            led ledVar2 = this.H;
            if (ledVar2 != null && ledVar2.pending_reset_date != 0 && getConnectionsManager().getCurrentTime() <= this.H.pending_reset_date) {
                int i14 = this.Z;
                int i15 = i14 + 1;
                this.X = i14;
                int i16 = i14 + 2;
                this.Z = i16;
                this.Y = i15;
                i13 = i16;
            } else {
                int i17 = this.Z;
                int i18 = i17 + 1;
                this.Z = i18;
                this.W = i17;
                i13 = i18;
            }
        } else if (!z2 && (ledVar = this.H) != null) {
            if (ledVar.has_password) {
                this.changePasswordRow = 0;
                this.Z = 2;
                this.turnPasswordOffRow = 1;
                if (ledVar.has_recovery) {
                    i = 3;
                    this.Z = 3;
                    this.Q = 2;
                } else {
                    i = 3;
                    this.Z = 3;
                    this.P = 2;
                }
                i13 = 4;
                this.Z = 4;
                this.R = i;
            } else {
                this.N = 0;
                this.Z = 2;
                this.O = 1;
            }
        } else {
            i13 = 0;
        }
        qma qmaVar = this.a;
        if (qmaVar != null) {
            if (i4 == i13 && i5 == this.S && i6 == (i2 = this.W) && i7 == this.X && i8 == (i3 = this.Y) && i9 == this.changePasswordRow && i10 == this.N && i11 == this.P && i12 == this.Q) {
                if (i3 >= 0) {
                    qmaVar.g(i3);
                } else if (i2 >= 0) {
                    qmaVar.g(i2);
                }
            } else {
                qmaVar.f();
            }
        }
        zdf zdfVar = this.f0;
        pm.r(zdfVar);
        if (this.Y >= 0) {
            pm.i3(zdfVar, 1000L);
        }
        if (this.fragmentView != null) {
            poa poaVar = this.simpleActionBar;
            if (poaVar != null) {
                if (this.I && this.e0 == null) {
                    str = rf6.M0(2131743344, null);
                } else {
                    str = null;
                }
                poaVar.setTitle(str);
            }
            this.c.c(z, this.fragmentBeginToShow);
            if (!z) {
                this.T = false;
            } else if (!this.T) {
                this.T = true;
                boolean isEmpty = TextUtils.isEmpty(this.H.hint);
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (!isEmpty) {
                    editTextBoldCursor.setHint(this.H.hint);
                } else {
                    editTextBoldCursor.setHint(rf6.M0(2131748332, null));
                }
                pm.i3(new zdf(this, (byte) 1), 200L);
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r21) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.TwoStepVerificationActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == ws7.r0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.J = (byte[]) obj;
            }
            z0(null, false, false);
            L0();
        }
    }

    @Override
    public final void finishFragment() {
        if (this.b0 >= 0) {
            Bundle m = os2.m("afterSignup", true);
            hn6 hn6Var = new hn6();
            hn6Var.A0(m);
            presentFragment(hn6Var, true);
            return;
        }
        super.finishFragment();
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(rf6.M0(2131752518, null), new m65(this, (byte) 2));
        alertDialog$Builder.g(rf6.M0(2131752519, null), null);
        String M0 = rf6.M0(2131752514, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131752520, null);
        showDialog(bfVar);
    }

    public final void k0() {
        ?? tLMethod = new TLMethod();
        byte[] bArr = this.J;
        if (bArr == null || bArr.length == 0) {
            tLMethod.password = new TLObject();
        }
        tLMethod.new_settings = new TLObject();
        zhf.h(this.currentAccount).t();
        this.L = null;
        med medVar = tLMethod.new_settings;
        medVar.flags = 3;
        medVar.hint = "";
        medVar.new_password_hash = new byte[0];
        medVar.new_algo = new TLObject();
        tLMethod.new_settings.email = "";
        B0(false);
        Utilities.e.b(new mwe(this, (Object) tLMethod, (byte) 21));
    }

    public final t0c l0() {
        led ledVar = this.H;
        umc umcVar = ledVar.current_algo;
        if (umcVar instanceof vmc) {
            return k8i.d(this.J, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar);
        }
        return null;
    }

    public final void n0(jxb jxbVar, TLObject tLObject) {
        if (jxbVar == null) {
            led ledVar = (led) tLObject;
            this.H = ledVar;
            m0(ledVar);
            ws7.f(this.currentAccount).k(ws7.s0, this.H);
            k0();
        }
    }

    public final void o0(jxb jxbVar, TLObject tLObject) {
        if (jxbVar == null) {
            led ledVar = (led) tLObject;
            this.H = ledVar;
            m0(ledVar);
            ws7.f(this.currentAccount).k(ws7.s0, this.H);
            k0();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.b0 >= 0) {
            if (z) {
                K0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        d79 d79Var = this.e;
        if (d79Var == null) {
            return;
        }
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                i = 0;
                d79Var.setVisibility(i);
            }
        }
        i = 8;
        d79Var.setVisibility(i);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        E0(null);
        L0();
        ws7.f(this.currentAccount).b(this, ws7.r0);
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        pm.r(this.f0);
        ws7.f(this.currentAccount).n(this, ws7.r0);
        this.y = true;
        bf bfVar = this.s;
        if (bfVar != null) {
            try {
                bfVar.dismiss();
            } catch (Exception e) {
                qe4.g(e, true);
            }
            this.s = null;
        }
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            j44 j44Var = this.w;
            if (j44Var != null) {
                j44Var.setProgressBarColor(ave.v0(null, ave.b6, false));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.a0) {
                D0();
                this.a0 = false;
            } else if (this.M) {
                H0();
                this.M = false;
            }
        }
    }

    public final void p0(jxb jxbVar, TLObject tLObject) {
        String G;
        if (jxbVar != null && "SRP_ID_INVALID".equals(jxbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ydf(this, (byte) 5), 8);
            return;
        }
        A0();
        if (jxbVar == null) {
            if (loa.d(flb.boolTrue, tLObject)) {
                this.H = null;
                this.J = new byte[0];
                ws7.f(this.currentAccount).k(ws7.t0, new Object[0]);
                ws7.f(this.currentAccount).k(ws7.s0, new Object[0]);
                finishFragment();
            }
        } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.A(jxbVar.text).intValue();
            if (intValue < 60) {
                G = rf6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = rf6.G(intValue / 60, "Minutes", new Object[0]);
            }
            J0(rf6.M0(2131689472, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            J0(rf6.M0(2131689472, null), jxbVar.text);
        }
    }

    public final void q0(fzd fzdVar) {
        if (fzdVar.password == null) {
            if (this.H.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ydf(this, (byte) 3), 8);
                return;
            }
            fzdVar.password = l0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(fzdVar, new ydf(this, (byte) 4), 10);
    }

    public final void r0(int i) {
        if (i == this.W) {
            D0();
        } else if (i == this.X) {
            j0();
        } else if (i != this.N && i != this.changePasswordRow) {
            if (i != this.P && i != this.Q) {
                if (i == this.turnPasswordOffRow) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131743353, null);
                    if (this.H.has_secure_values) {
                        StringBuilder l = c50.l(M0, "\n\n");
                        l.append(rf6.M0(2131743354, null));
                        M0 = l.toString();
                    }
                    String M02 = rf6.M0(2131743352, null);
                    String M03 = rf6.M0(2131751358, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.X = M0;
                    bfVar.V = M02;
                    alertDialog$Builder.j(M03, new m65(this, (byte) 3));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    showDialog(bfVar);
                    TextView textView = (TextView) bfVar.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            nef nefVar = new nef(this.currentAccount, 3, this.H);
            nefVar.O.add(this);
            nefVar.L0(this.J, this.K, this.L, true);
            presentFragment(nefVar);
        } else {
            nef nefVar2 = new nef(this.currentAccount, 0, this.H);
            nefVar2.O.add(this);
            nefVar2.L0(this.J, this.K, this.L, false);
            presentFragment(nefVar2);
        }
    }

    public final void s0(jxb jxbVar, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        boolean z3;
        if (jxbVar == null) {
            this.x = false;
            led ledVar = (led) tLObject;
            this.H = ledVar;
            if (!i0(ledVar, false)) {
                sk.u0(getParentActivity(), rf6.M0(2131743233, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.J;
                if ((bArr != null && bArr.length > 0) || !this.H.has_password) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.I = z3;
            }
            m0(this.H);
            ws7.f(this.currentAccount).k(ws7.s0, this.H);
        }
        if (runnable != null) {
            runnable.run();
        }
        L0();
    }

    public final void t0(jxb jxbVar, TLObject tLObject) {
        String G;
        A0();
        if (jxbVar == null) {
            led ledVar = this.H;
            ledVar.email_unconfirmed_pattern = ((mgd) tLObject).email_pattern;
            cef cefVar = new cef(this, this.currentAccount, ledVar);
            cefVar.O.add(this);
            cefVar.L0(this.J, this.K, this.L, false);
            presentFragment(cefVar);
        } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.A(jxbVar.text).intValue();
            if (intValue < 60) {
                G = rf6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = rf6.G(intValue / 60, "Minutes", new Object[0]);
            }
            J0(rf6.M0(2131689472, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            J0(rf6.M0(2131689472, null), jxbVar.text);
        }
    }

    public final void u0(byte[] bArr, boolean z) {
        if (this.e0 == null || !z) {
            A0();
        }
        if (z) {
            this.J = bArr;
            this.I = true;
            if (this.e0 != null) {
                pm.x1(this.r);
                this.e0.f(l0());
                return;
            } else if (!TextUtils.isEmpty(this.H.email_unconfirmed_pattern)) {
                nef nefVar = new nef(this.currentAccount, 5, this.H);
                nefVar.L0(this.J, this.K, this.L, true);
                presentFragment(nefVar, true);
                return;
            } else {
                pm.x1(this.r);
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                twoStepVerificationActivity.I = true;
                twoStepVerificationActivity.J = this.J;
                twoStepVerificationActivity.H = this.H;
                twoStepVerificationActivity.L = this.L;
                twoStepVerificationActivity.K = this.K;
                presentFragment(twoStepVerificationActivity, true);
                return;
            }
        }
        sk.u0(getParentActivity(), rf6.M0(2131743233, null), true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
        boolean z;
        byte[] t;
        ned nedVar = (ned) tLObject;
        fuc fucVar = nedVar.secure_settings;
        if (fucVar != null) {
            this.L = fucVar.secure_secret;
            vtc vtcVar = fucVar.secure_algo;
            if (vtcVar instanceof wtc) {
                t = Utilities.m(bArr, ((wtc) vtcVar).salt);
            } else if (vtcVar instanceof xtc) {
                byte[] bArr3 = ((xtc) vtcVar).salt;
                t = Utilities.t(bArr3, bArr, bArr3);
            } else {
                z = false;
                pm.h3(new aef(this, z, bArr2, (byte) 0));
            }
            this.K = nedVar.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(t, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(t, 32, bArr5, 0, 16);
            byte[] bArr6 = this.L;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            fuc fucVar2 = nedVar.secure_settings;
            if (!x68.a1(fucVar2.secure_secret, Long.valueOf(fucVar2.secure_secret_id))) {
                ?? tLMethod = new TLMethod();
                tLMethod.password = l0();
                ?? tLObject2 = new TLObject();
                tLMethod.new_settings = tLObject2;
                tLObject2.new_secure_settings = new TLObject();
                fuc fucVar3 = tLMethod.new_settings.new_secure_settings;
                fucVar3.secure_secret = new byte[0];
                fucVar3.secure_algo = new TLObject();
                med medVar = tLMethod.new_settings;
                medVar.new_secure_settings.secure_secret_id = 0L;
                medVar.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mf1((byte) 2));
                this.L = null;
                this.K = 0L;
            }
        } else {
            this.L = null;
            this.K = 0L;
        }
        z = true;
        pm.h3(new aef(this, z, bArr2, (byte) 0));
    }

    public final void w0(jxb jxbVar, TLObject tLObject) {
        if (jxbVar == null) {
            led ledVar = (led) tLObject;
            this.H = ledVar;
            m0(ledVar);
            ws7.f(this.currentAccount).k(ws7.s0, this.H);
            F0();
        }
    }

    public final void x0(jxb jxbVar) {
        String G;
        if ("SRP_ID_INVALID".equals(jxbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ydf(this, (byte) 2), 8);
            return;
        }
        A0();
        if ("PASSWORD_HASH_INVALID".equals(jxbVar.text)) {
            C0(true);
        } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.A(jxbVar.text).intValue();
            if (intValue < 60) {
                G = rf6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = rf6.G(intValue / 60, "Minutes", new Object[0]);
            }
            J0(rf6.M0(2131689472, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            J0(rf6.M0(2131689472, null), jxbVar.text);
        }
    }

    public final void y0(byte[] bArr) {
        byte[] bArr2;
        ?? tLMethod = new TLMethod();
        umc umcVar = this.H.current_algo;
        if (umcVar instanceof vmc) {
            bArr2 = k8i.c(bArr, (vmc) umcVar);
        } else {
            bArr2 = null;
        }
        t4f t4fVar = new t4f(this, bArr, bArr2, (byte) 1);
        led ledVar = this.H;
        umc umcVar2 = ledVar.current_algo;
        if (umcVar2 instanceof vmc) {
            t0c d = k8i.d(bArr2, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar2);
            tLMethod.password = d;
            if (d == null) {
                ?? tLObject = new TLObject();
                tLObject.text = "ALGO_INVALID";
                t4fVar.run(null, tLObject);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, t4fVar, 10);
            return;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.text = "PASSWORD_HASH_INVALID";
        t4fVar.run(null, tLObject2);
    }

    public final void z0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            qma qmaVar = this.a;
            if (qmaVar != null) {
                qmaVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new c8b(this, z2, z, runnable), 10);
    }
}
