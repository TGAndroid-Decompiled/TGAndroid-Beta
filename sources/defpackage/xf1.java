package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xf1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public rf1 E;
    public tf1 F;
    public wf1 G;
    public vf1 H;
    public era a;
    public mc9 b;
    public qf1 c;
    public boolean d;
    public int e;
    public String f;
    public y31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public xf1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int Z(xf1 xf1Var) {
        return xf1Var.currentAccount;
    }

    public static int b0(xf1 xf1Var) {
        return xf1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public final boolean c0(String str) {
        int i;
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        vf1 vf1Var = this.H;
        if (vf1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            vf1Var.setVisibility(i);
            wf1 wf1Var = this.G;
            if (wf1Var != null) {
                int i2 = wf1.f;
                wf1Var.a();
            }
        }
        y31 y31Var = this.h;
        if (y31Var != null) {
            pl.r(y31Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i3 = 0; i3 < str.length(); i3++) {
                    char charAt = str.charAt(i3);
                    if (i3 == 0 && charAt >= '0' && charAt <= '9') {
                        vf1 vf1Var2 = this.H;
                        if (vf1Var2 != null) {
                            vf1Var2.setText(qf6.M0(2131743290, null));
                            vf1 vf1Var3 = this.H;
                            int i4 = wtb.p7;
                            vf1Var3.setTag(Integer.valueOf(i4));
                            uub.X(this.H, i4, null);
                            wf1 wf1Var2 = this.G;
                            if (wf1Var2 != null) {
                                int i5 = wf1.f;
                                wf1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        vf1 vf1Var4 = this.H;
                        if (vf1Var4 != null) {
                            vf1Var4.setText(qf6.M0(2131743294, null));
                            vf1 vf1Var5 = this.H;
                            int i6 = wtb.p7;
                            vf1Var5.setTag(Integer.valueOf(i6));
                            uub.X(this.H, i6, null);
                            wf1 wf1Var3 = this.G;
                            if (wf1Var3 != null) {
                                int i7 = wf1.f;
                                wf1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                vf1 vf1Var6 = this.H;
                if (vf1Var6 != null) {
                    vf1Var6.setText(qf6.M0(2131743294, null));
                    vf1 vf1Var7 = this.H;
                    int i8 = wtb.p7;
                    vf1Var7.setTag(Integer.valueOf(i8));
                    uub.X(this.H, i8, null);
                    wf1 wf1Var4 = this.G;
                    if (wf1Var4 != null) {
                        int i9 = wf1.f;
                        wf1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                vf1 vf1Var8 = this.H;
                if (vf1Var8 != null) {
                    vf1Var8.setText(qf6.M0(2131743293, null));
                    vf1 vf1Var9 = this.H;
                    int i10 = wtb.p7;
                    vf1Var9.setTag(Integer.valueOf(i10));
                    uub.X(this.H, i10, null);
                    wf1 wf1Var5 = this.G;
                    if (wf1Var5 != null) {
                        int i11 = wf1.f;
                        wf1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = e0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                vf1 vf1Var10 = this.H;
                if (equals) {
                    if (vf1Var10 != null) {
                        vf1Var10.setText(qf6.a0("UsernameAvailable", null, 2131743305, str));
                        vf1 vf1Var11 = this.H;
                        int i12 = wtb.w6;
                        vf1Var11.setTag(Integer.valueOf(i12));
                        uub.X(this.H, i12, null);
                        wf1 wf1Var6 = this.G;
                        if (wf1Var6 != null) {
                            int i13 = wf1.f;
                            wf1Var6.a();
                        }
                    }
                    return true;
                }
                if (vf1Var10 != null) {
                    vf1Var10.setText(qf6.M0(2131743304, null));
                    vf1 vf1Var12 = this.H;
                    int i14 = wtb.F6;
                    vf1Var12.setTag(Integer.valueOf(i14));
                    uub.X(this.H, i14, null);
                    wf1 wf1Var7 = this.G;
                    if (wf1Var7 != null) {
                        int i15 = wf1.f;
                        wf1Var7.a();
                    }
                }
                this.f = str;
                y31 y31Var2 = new y31(this, str, (byte) 17);
                this.h = y31Var2;
                pl.f3(y31Var2, 300L);
                return true;
            }
        } else {
            vf1 vf1Var13 = this.H;
            if (vf1Var13 != null) {
                vf1Var13.setText(qf6.M0(2131743292, null));
                vf1 vf1Var14 = this.H;
                int i16 = wtb.p7;
                vf1Var14.setTag(Integer.valueOf(i16));
                uub.X(this.H, i16, null);
                wf1 wf1Var8 = this.G;
                if (wf1Var8 != null) {
                    int i17 = wf1.f;
                    wf1Var8.a();
                }
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(qf6.M0(2131743312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 19));
        this.a = this.simpleActionBar.B(1, qf6.M0(2131745658, null), null, null);
        TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(f0()));
        if (X1 == null) {
            X1 = e0();
        }
        if (X1 != null) {
            this.r = null;
            if (X1.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= X1.usernames.size()) {
                        break;
                    }
                    TLRPC.TL_username tL_username = X1.usernames.get(i);
                    if (tL_username != null && tL_username.editable) {
                        this.r = tL_username.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = X1.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < X1.usernames.size(); i2++) {
                if (X1.usernames.get(i2).active) {
                    arrayList.add(X1.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < X1.usernames.size(); i3++) {
                if (!X1.usernames.get(i3).active) {
                    arrayList.add(X1.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setLayoutManager(new w86());
        mc9 mc9Var2 = this.b;
        qf1 qf1Var = new qf1(this);
        this.c = qf1Var;
        mc9Var2.setAdapter(qf1Var);
        uub.J(this.b, wtb.i6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new jy5(new q20(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, sye.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new p8((byte) 23));
        this.b.setOnItemClickListener(new of1(this));
        pl.f3(new ts0(this, (byte) 25), 40L);
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        rf1 rf1Var = this.E;
        if (rf1Var != null) {
            if (!rf1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                pl.G3(this.E.a);
            }
        }
    }

    public final TLRPC.User e0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return ah7.s1(i2).X1(Long.valueOf(j));
        }
        return ygc.h(i2).f();
    }

    public final long f0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return ygc.h(this.currentAccount).e();
    }

    public final void g0(String str) {
        TL_account.checkUsername checkusername = new TL_account.checkUsername();
        checkusername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(checkusername, new do0(this, str, checkusername, (byte) 11), 2);
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void i0(qd qdVar, TLRPC.User user) {
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        ah7.s1(this.currentAccount).k4(arrayList, false);
        pj7.a0(this.currentAccount).o1(arrayList, null, false, true);
        ygc.h(this.currentAccount).u(true);
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(qd qdVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        rj.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
        m0();
    }

    public final void k0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !c0(this.r)) {
            m0();
            return;
        }
        TLRPC.User e0 = e0();
        if (getParentActivity() != null && e0 != null) {
            String p = mhc.p(e0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            qd qdVar = new qd(3, null, getParentActivity());
            TL_account.updateUsername updateusername = new TL_account.updateUsername();
            updateusername.username = this.r;
            es7 f = es7.f(this.currentAccount);
            int i = ah7.u5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new do0(this, qdVar, updateusername, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            qdVar.setOnCancelListener(new fu0(this, sendRequest, (byte) 1));
            qdVar.show();
        }
    }

    public final void l0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        TL_bots.reorderUsernames reorderusernames;
        if (!this.d) {
            return;
        }
        this.d = false;
        ArrayList<String> arrayList3 = new ArrayList<>();
        int i = 0;
        while (true) {
            arrayList = this.s;
            if (i >= arrayList.size()) {
                break;
            }
            if (((TLRPC.TL_username) arrayList.get(i)).active) {
                arrayList3.add(((TLRPC.TL_username) arrayList.get(i)).username);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList2 = this.w;
            if (i2 >= arrayList2.size()) {
                break;
            }
            if (((TLRPC.TL_username) arrayList2.get(i2)).active) {
                arrayList3.add(((TLRPC.TL_username) arrayList2.get(i2)).username);
            }
            i2++;
        }
        long j = this.y;
        if (j == 0) {
            TL_account.reorderUsernames reorderusernames2 = new TL_account.reorderUsernames();
            reorderusernames2.order = arrayList3;
            reorderusernames = reorderusernames2;
        } else {
            TL_bots.reorderUsernames reorderusernames3 = new TL_bots.reorderUsernames();
            reorderusernames3.bot = ah7.s1(this.currentAccount).o1(j);
            reorderusernames3.order = arrayList3;
            reorderusernames = reorderusernames3;
        }
        getConnectionsManager().sendRequest(reorderusernames, new og2((byte) 0));
        ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(f0()));
        X1.usernames = arrayList4;
        ah7.s1(this.currentAccount).j4(X1, false, true);
    }

    public final void m0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof hj5) && i == 0) {
                pl.D3(((hj5) childAt).getTextView());
            } else if (childAt instanceof wf1) {
                pl.D3(childAt);
            } else if (childAt instanceof rf1) {
                rf1 rf1Var = (rf1) childAt;
                pl.D3(rf1Var.a);
                pl.D3(rf1Var.b);
            }
        }
        wx0.APP_ERROR.a();
    }

    public final void n0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf1.n0(int, boolean, boolean):void");
    }

    public final void o0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == tL_username) {
                    n0(i + 4, z, z2);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ah7.e1().getBoolean("view_animations", true)) {
            d0(false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            d0(false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
