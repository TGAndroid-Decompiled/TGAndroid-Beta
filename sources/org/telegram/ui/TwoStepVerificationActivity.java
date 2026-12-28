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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public p3d H;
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
    public m82 a;
    public boolean a0;
    public kf9 b;
    public int b0;
    public pta c;
    public byte c0;
    private int changePasswordRow;
    public LinearLayout d;
    public String d0;
    public sa9 e;
    public g2f e0;
    public TextView f;
    public final b2f f0;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public ze s;
    private int turnPasswordOffRow;
    public g64 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.I = true;
        this.J = new byte[0];
        this.b0 = -1;
        this.f0 = new b2f(this, (byte) 0);
    }

    public static int h0(TwoStepVerificationActivity twoStepVerificationActivity) {
        return twoStepVerificationActivity.changePasswordRow;
    }

    public static int i0(TwoStepVerificationActivity twoStepVerificationActivity) {
        return twoStepVerificationActivity.turnPasswordOffRow;
    }

    public static boolean j0(p3d p3dVar, boolean z) {
        if (z) {
            if (!(p3dVar.current_algo instanceof xhc)) {
                return true;
            }
            return false;
        } else if (!(p3dVar.new_algo instanceof xhc) && !(p3dVar.current_algo instanceof xhc) && !(p3dVar.new_secure_algo instanceof xmc)) {
            return true;
        } else {
            return false;
        }
    }

    public static void n0(p3d p3dVar) {
        vhc vhcVar = p3dVar.new_algo;
        if (vhcVar instanceof whc) {
            whc whcVar = (whc) vhcVar;
            byte[] bArr = new byte[whcVar.salt1.length + 32];
            Utilities.b.nextBytes(bArr);
            byte[] bArr2 = whcVar.salt1;
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            whcVar.salt1 = bArr;
        }
        umc umcVar = p3dVar.new_secure_algo;
        if (umcVar instanceof vmc) {
            vmc vmcVar = (vmc) umcVar;
            byte[] bArr3 = new byte[vmcVar.salt.length + 32];
            Utilities.b.nextBytes(bArr3);
            byte[] bArr4 = vmcVar.salt;
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            vmcVar.salt = bArr3;
        }
    }

    public final void A0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            m82 m82Var = this.a;
            if (m82Var != null) {
                m82Var.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ldb(this, z2, z, runnable), 10);
    }

    public final void B0() {
        ze zeVar;
        pta ptaVar = this.c;
        if (ptaVar != null) {
            ptaVar.b(false);
        }
        if (!this.I || (zeVar = this.s) == null) {
            return;
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        this.s = null;
    }

    public final void C0(boolean z) {
        if (getParentActivity() != null && !getParentActivity().isFinishing() && this.s == null) {
            if (!this.I) {
                pta ptaVar = this.c;
                if (ptaVar != null) {
                    ptaVar.b(true);
                    return;
                }
                return;
            }
            ze zeVar = new ze(3, null, getParentActivity());
            this.s = zeVar;
            zeVar.m0 = false;
            if (z) {
                zeVar.r(300L);
            } else {
                zeVar.show();
            }
        }
    }

    public final void D0(boolean z) {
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
        nm.F3(5.0f, this.n, null);
    }

    public final void E0() {
        p3d p3dVar = this.H;
        if (p3dVar.pending_reset_date == 0 && p3dVar.has_recovery) {
            C0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hkd((byte) 17), new a2f(this, (byte) 1), 10);
        } else if (getParentActivity() != null) {
            if (this.H.pending_reset_date != 0) {
                if (getConnectionsManager().getCurrentTime() > this.H.pending_reset_date) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131745679, null), new g95(this, (byte) 4));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    String M0 = ki6.M0(2131745654, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131745627, null);
                    showDialog(zeVar);
                    TextView textView = (TextView) zeVar.d(-1);
                    if (textView != null) {
                        cke.X(textView, aje.k7, null);
                        return;
                    }
                    return;
                }
                k0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(ki6.M0(2131745679, null), new g95(this, (byte) 5));
            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
            String M02 = ki6.M0(2131745654, null);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = M02;
            zeVar2.X = ki6.M0(2131745633, null);
            showDialog(zeVar2);
        }
    }

    public final void F0(Runnable runnable) {
        boolean z;
        byte[] bArr;
        p3d p3dVar = this.H;
        if (p3dVar != null && p3dVar.current_algo != null && (bArr = this.J) != null && bArr.length > 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (p3dVar != null) {
            z = true;
        } else {
            z = false;
        }
        A0(runnable, true, z);
    }

    public final void G0() {
        if (!this.I) {
            String obj = this.r.getText().toString();
            if (obj.length() == 0) {
                D0(false);
                return;
            }
            byte[] k1 = nm.k1(obj);
            C0(false);
            Utilities.e.b(new joe(this, k1, (byte) 16));
        }
    }

    public final void H0() {
        C0(true);
        getConnectionsManager().sendRequest(new hkd((byte) 14), new a2f(this, (byte) 6));
    }

    public final void I0(p3d p3dVar, byte[] bArr, long j, byte[] bArr2) {
        boolean z;
        this.H = p3dVar;
        this.J = bArr;
        this.L = bArr2;
        this.K = j;
        if ((bArr != null && bArr.length > 0) || !p3dVar.has_password) {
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
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final void K0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131742294, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.G(this.b0, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(ki6.M0(2131743382, null), null);
        alertDialog$Builder.g(ki6.M0(2131750512, null), new g95(this, (byte) 1));
        cke.X((TextView) alertDialog$Builder.o().d(-2), aje.k7, null);
    }

    public final void L0() {
        boolean z;
        p3d p3dVar;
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
            p3d p3dVar2 = this.H;
            if (p3dVar2 != null && p3dVar2.pending_reset_date != 0 && getConnectionsManager().getCurrentTime() <= this.H.pending_reset_date) {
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
        } else if (!z2 && (p3dVar = this.H) != null) {
            if (p3dVar.has_password) {
                this.changePasswordRow = 0;
                this.Z = 2;
                this.turnPasswordOffRow = 1;
                if (p3dVar.has_recovery) {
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
        m82 m82Var = this.a;
        if (m82Var != null) {
            if (i4 == i13 && i5 == this.S && i6 == (i2 = this.W) && i7 == this.X && i8 == (i3 = this.Y) && i9 == this.changePasswordRow && i10 == this.N && i11 == this.P && i12 == this.Q) {
                if (i3 >= 0) {
                    m82Var.g(i3);
                } else if (i2 >= 0) {
                    m82Var.g(i2);
                }
            } else {
                m82Var.f();
            }
        }
        b2f b2fVar = this.f0;
        nm.r(b2fVar);
        if (this.Y >= 0) {
            nm.i3(b2fVar, 1000L);
        }
        if (this.fragmentView != null) {
            mta mtaVar = this.simpleActionBar;
            if (mtaVar != null) {
                if (this.I && this.e0 == null) {
                    str = ki6.M0(2131743380, null);
                } else {
                    str = null;
                }
                mtaVar.setTitle(str);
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
                    editTextBoldCursor.setHint(ki6.M0(2131748365, null));
                }
                nm.i3(new b2f(this, (byte) 1), 200L);
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.j7));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final android.view.View createView(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.TwoStepVerificationActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == yv7.r0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.J = (byte[]) obj;
            }
            A0(null, false, false);
            L0();
        }
    }

    @Override
    public final void finishFragment() {
        if (this.b0 >= 0) {
            Bundle m = du2.m("afterSignup", true);
            dq6 dq6Var = new dq6();
            dq6Var.B0(m);
            presentFragment(dq6Var, true);
            return;
        }
        super.finishFragment();
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ki6.M0(2131752518, null), new g95(this, (byte) 2));
        alertDialog$Builder.g(ki6.M0(2131752519, null), null);
        String M0 = ki6.M0(2131752514, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131752520, null);
        showDialog(zeVar);
    }

    public final void l0() {
        ?? tLMethod = new TLMethod();
        byte[] bArr = this.J;
        if (bArr == null || bArr.length == 0) {
            tLMethod.password = new TLObject();
        }
        tLMethod.new_settings = new TLObject();
        b6f.h(this.currentAccount).t();
        this.L = null;
        q3d q3dVar = tLMethod.new_settings;
        q3dVar.flags = 3;
        q3dVar.hint = "";
        q3dVar.new_password_hash = new byte[0];
        q3dVar.new_algo = new TLObject();
        tLMethod.new_settings.email = "";
        C0(false);
        Utilities.e.b(new joe(this, (Object) tLMethod, (byte) 14));
    }

    public final y2c m0() {
        p3d p3dVar = this.H;
        vhc vhcVar = p3dVar.current_algo;
        if (vhcVar instanceof whc) {
            return qwh.d(this.J, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar);
        }
        return null;
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.H = p3dVar;
            n0(p3dVar);
            yv7.f(this.currentAccount).k(yv7.s0, this.H);
            l0();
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
        sa9 sa9Var = this.e;
        if (sa9Var == null) {
            return;
        }
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                sa9Var.setVisibility(i);
            }
        }
        i = 8;
        sa9Var.setVisibility(i);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        F0(null);
        L0();
        yv7.f(this.currentAccount).b(this, yv7.r0);
        return true;
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        nm.r(this.f0);
        yv7.f(this.currentAccount).n(this, yv7.r0);
        this.y = true;
        ze zeVar = this.s;
        if (zeVar != null) {
            try {
                zeVar.dismiss();
            } catch (Exception e) {
                tg4.g(e, true);
            }
            this.s = null;
        }
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g64 g64Var = this.w;
            if (g64Var != null) {
                g64Var.setProgressBarColor(aje.v0(null, aje.b6, false));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.a0) {
                E0();
                this.a0 = false;
            } else if (this.M) {
                H0();
                this.M = false;
            }
        }
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.H = p3dVar;
            n0(p3dVar);
            yv7.f(this.currentAccount).k(yv7.s0, this.H);
            l0();
        }
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new a2f(this, (byte) 5), 8);
            return;
        }
        B0();
        if (tL_error == null) {
            if (emb.d(hqb.boolTrue, tLObject)) {
                this.H = null;
                this.J = new byte[0];
                yv7.f(this.currentAccount).k(yv7.t0, new Object[0]);
                yv7.f(this.currentAccount).k(yv7.s0, new Object[0]);
                finishFragment();
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.A(tL_error.text).intValue();
            if (intValue < 60) {
                G = ki6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ki6.G(intValue / 60, "Minutes", new Object[0]);
            }
            J0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            J0(ki6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void r0(ind indVar) {
        if (indVar.password == null) {
            if (this.H.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new a2f(this, (byte) 3), 8);
                return;
            }
            indVar.password = m0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(indVar, new a2f(this, (byte) 4), 10);
    }

    public final void s0(int i) {
        if (i == this.W) {
            E0();
        } else if (i == this.X) {
            k0();
        } else if (i != this.N && i != this.changePasswordRow) {
            if (i != this.P && i != this.Q) {
                if (i == this.turnPasswordOffRow) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131743389, null);
                    if (this.H.has_secure_values) {
                        StringBuilder l = h50.l(M0, "\n\n");
                        l.append(ki6.M0(2131743390, null));
                        M0 = l.toString();
                    }
                    String M02 = ki6.M0(2131743388, null);
                    String M03 = ki6.M0(2131751358, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.X = M0;
                    zeVar.V = M02;
                    alertDialog$Builder.j(M03, new g95(this, (byte) 3));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    showDialog(zeVar);
                    TextView textView = (TextView) zeVar.d(-1);
                    if (textView != null) {
                        cke.X(textView, aje.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            q2f q2fVar = new q2f(this.currentAccount, 3, this.H);
            q2fVar.O.add(this);
            q2fVar.L0(this.J, this.K, this.L, true);
            presentFragment(q2fVar);
        } else {
            q2f q2fVar2 = new q2f(this.currentAccount, 0, this.H);
            q2fVar2.O.add(this);
            q2fVar2.L0(this.J, this.K, this.L, false);
            presentFragment(q2fVar2);
        }
    }

    public final void t0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        boolean z3;
        if (tL_error == null) {
            this.x = false;
            p3d p3dVar = (p3d) tLObject;
            this.H = p3dVar;
            if (!j0(p3dVar, false)) {
                qk.u0(getParentActivity(), ki6.M0(2131743269, null), true);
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
            n0(this.H);
            yv7.f(this.currentAccount).k(yv7.s0, this.H);
        }
        if (runnable != null) {
            runnable.run();
        }
        L0();
    }

    public final void u0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        B0();
        if (tL_error == null) {
            p3d p3dVar = this.H;
            p3dVar.email_unconfirmed_pattern = ((q5d) tLObject).email_pattern;
            f2f f2fVar = new f2f(this, this.currentAccount, p3dVar);
            f2fVar.O.add(this);
            f2fVar.L0(this.J, this.K, this.L, false);
            presentFragment(f2fVar);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.A(tL_error.text).intValue();
            if (intValue < 60) {
                G = ki6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ki6.G(intValue / 60, "Minutes", new Object[0]);
            }
            J0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            J0(ki6.M0(2131689472, null), tL_error.text);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(byte[] bArr, boolean z) {
        if (this.e0 == null || !z) {
            B0();
        }
        if (z) {
            this.J = bArr;
            this.I = true;
            if (this.e0 != null) {
                nm.x1(this.r);
                this.e0.f(m0());
                return;
            } else if (!TextUtils.isEmpty(this.H.email_unconfirmed_pattern)) {
                q2f q2fVar = new q2f(this.currentAccount, 5, this.H);
                q2fVar.L0(this.J, this.K, this.L, true);
                presentFragment(q2fVar, true);
                return;
            } else {
                nm.x1(this.r);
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
        qk.u0(getParentActivity(), ki6.M0(2131743269, null), true);
    }

    public final void w0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
        boolean z;
        byte[] t;
        r3d r3dVar = (r3d) tLObject;
        enc encVar = r3dVar.secure_settings;
        if (encVar != null) {
            this.L = encVar.secure_secret;
            umc umcVar = encVar.secure_algo;
            if (umcVar instanceof vmc) {
                t = Utilities.m(bArr, ((vmc) umcVar).salt);
            } else if (umcVar instanceof wmc) {
                byte[] bArr3 = ((wmc) umcVar).salt;
                t = Utilities.t(bArr3, bArr, bArr3);
            } else {
                z = false;
                nm.h3(new c2f(this, z, bArr2, (byte) 0));
            }
            this.K = r3dVar.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(t, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(t, 32, bArr5, 0, 16);
            byte[] bArr6 = this.L;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            enc encVar2 = r3dVar.secure_settings;
            if (!u98.a1(encVar2.secure_secret, Long.valueOf(encVar2.secure_secret_id))) {
                ?? tLMethod = new TLMethod();
                tLMethod.password = m0();
                ?? tLObject2 = new TLObject();
                tLMethod.new_settings = tLObject2;
                tLObject2.new_secure_settings = new TLObject();
                enc encVar3 = tLMethod.new_settings.new_secure_settings;
                encVar3.secure_secret = new byte[0];
                encVar3.secure_algo = new TLObject();
                q3d q3dVar = tLMethod.new_settings;
                q3dVar.new_secure_settings.secure_secret_id = 0L;
                q3dVar.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ag1((byte) 2));
                this.L = null;
                this.K = 0L;
            }
        } else {
            this.L = null;
            this.K = 0L;
        }
        z = true;
        nm.h3(new c2f(this, z, bArr2, (byte) 0));
    }

    public final void x0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.H = p3dVar;
            n0(p3dVar);
            yv7.f(this.currentAccount).k(yv7.s0, this.H);
            G0();
        }
    }

    public final void y0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new a2f(this, (byte) 2), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            D0(true);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.A(tL_error.text).intValue();
            if (intValue < 60) {
                G = ki6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ki6.G(intValue / 60, "Minutes", new Object[0]);
            }
            J0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            J0(ki6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void z0(byte[] bArr) {
        byte[] bArr2;
        ?? tLMethod = new TLMethod();
        vhc vhcVar = this.H.current_algo;
        if (vhcVar instanceof whc) {
            bArr2 = qwh.c(bArr, (whc) vhcVar);
        } else {
            bArr2 = null;
        }
        zv8 zv8Var = new zv8(this, bArr, bArr2, (byte) 28);
        p3d p3dVar = this.H;
        vhc vhcVar2 = p3dVar.current_algo;
        if (vhcVar2 instanceof whc) {
            y2c d = qwh.d(bArr2, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar2);
            tLMethod.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                zv8Var.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, zv8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        zv8Var.run(null, tL_error2);
    }
}
