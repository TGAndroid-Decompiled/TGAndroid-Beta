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
public final class xe1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public re1 E;
    public te1 F;
    public we1 G;
    public ve1 H;
    public fpa a;
    public ra9 b;
    public qe1 c;
    public boolean d;
    public int e;
    public String f;
    public a31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public xe1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    public static int Y(xe1 xe1Var) {
        return xe1Var.currentAccount;
    }

    public static int a0(xe1 xe1Var) {
        return xe1Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final boolean b0(String str) {
        int i;
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        ve1 ve1Var = this.H;
        if (ve1Var != null) {
            if (!TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                i = 8;
            }
            ve1Var.setVisibility(i);
            we1 we1Var = this.G;
            if (we1Var != null) {
                int i2 = we1.f;
                we1Var.a();
            }
        }
        a31 a31Var = this.h;
        if (a31Var != null) {
            hl.r(a31Var);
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
                        ve1 ve1Var2 = this.H;
                        if (ve1Var2 != null) {
                            ve1Var2.setText(xd6.M0(2131743299, null));
                            ve1 ve1Var3 = this.H;
                            int i4 = xrb.p7;
                            ve1Var3.setTag(Integer.valueOf(i4));
                            vsb.X(this.H, i4, null);
                            we1 we1Var2 = this.G;
                            if (we1Var2 != null) {
                                int i5 = we1.f;
                                we1Var2.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        ve1 ve1Var4 = this.H;
                        if (ve1Var4 != null) {
                            ve1Var4.setText(xd6.M0(2131743303, null));
                            ve1 ve1Var5 = this.H;
                            int i6 = xrb.p7;
                            ve1Var5.setTag(Integer.valueOf(i6));
                            vsb.X(this.H, i6, null);
                            we1 we1Var3 = this.G;
                            if (we1Var3 != null) {
                                int i7 = we1.f;
                                we1Var3.a();
                                return false;
                            }
                        }
                    }
                }
            } else {
                ve1 ve1Var6 = this.H;
                if (ve1Var6 != null) {
                    ve1Var6.setText(xd6.M0(2131743303, null));
                    ve1 ve1Var7 = this.H;
                    int i8 = xrb.p7;
                    ve1Var7.setTag(Integer.valueOf(i8));
                    vsb.X(this.H, i8, null);
                    we1 we1Var4 = this.G;
                    if (we1Var4 != null) {
                        int i9 = we1.f;
                        we1Var4.a();
                        return false;
                    }
                }
            }
            return false;
        }
        if (str != null && str.length() >= 4) {
            if (str.length() > 32) {
                ve1 ve1Var8 = this.H;
                if (ve1Var8 != null) {
                    ve1Var8.setText(xd6.M0(2131743302, null));
                    ve1 ve1Var9 = this.H;
                    int i10 = xrb.p7;
                    ve1Var9.setTag(Integer.valueOf(i10));
                    vsb.X(this.H, i10, null);
                    we1 we1Var5 = this.G;
                    if (we1Var5 != null) {
                        int i11 = we1.f;
                        we1Var5.a();
                        return false;
                    }
                }
            } else {
                String str2 = d0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                ve1 ve1Var10 = this.H;
                if (equals) {
                    if (ve1Var10 != null) {
                        ve1Var10.setText(xd6.a0("UsernameAvailable", null, 2131743314, str));
                        ve1 ve1Var11 = this.H;
                        int i12 = xrb.w6;
                        ve1Var11.setTag(Integer.valueOf(i12));
                        vsb.X(this.H, i12, null);
                        we1 we1Var6 = this.G;
                        if (we1Var6 != null) {
                            int i13 = we1.f;
                            we1Var6.a();
                        }
                    }
                    return true;
                }
                if (ve1Var10 != null) {
                    ve1Var10.setText(xd6.M0(2131743313, null));
                    ve1 ve1Var12 = this.H;
                    int i14 = xrb.F6;
                    ve1Var12.setTag(Integer.valueOf(i14));
                    vsb.X(this.H, i14, null);
                    we1 we1Var7 = this.G;
                    if (we1Var7 != null) {
                        int i15 = we1.f;
                        we1Var7.a();
                    }
                }
                this.f = str;
                a31 a31Var2 = new a31(this, str, (byte) 17);
                this.h = a31Var2;
                hl.e3(a31Var2, 300L);
                return true;
            }
        } else {
            ve1 ve1Var13 = this.H;
            if (ve1Var13 != null) {
                ve1Var13.setText(xd6.M0(2131743301, null));
                ve1 ve1Var14 = this.H;
                int i16 = xrb.p7;
                ve1Var14.setTag(Integer.valueOf(i16));
                vsb.X(this.H, i16, null);
                we1 we1Var8 = this.G;
                if (we1Var8 != null) {
                    int i17 = we1.f;
                    we1Var8.a();
                }
            }
        }
        return false;
    }

    public final void c0(boolean z) {
        re1 re1Var = this.E;
        if (re1Var != null) {
            if (!re1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                hl.F3(this.E.a);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(xd6.M0(2131743321, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 19));
        this.a = this.simpleActionBar.t(xd6.M0(2131745666, null));
        TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(e0()));
        if (X1 == null) {
            X1 = d0();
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
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setLayoutManager(new e76());
        ra9 ra9Var2 = this.b;
        qe1 qe1Var = new qe1(this);
        this.c = qe1Var;
        ra9Var2.setAdapter(qe1Var);
        vsb.J(this.b, xrb.i6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new pw5(new r10(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, rwe.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new p8((byte) 23));
        this.b.setOnItemClickListener(new oe1(this));
        hl.e3(new fv0(this, (byte) 23), 40L);
        return this.fragmentView;
    }

    public final TLRPC.User d0() {
        long j = this.y;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.currentAccount;
        if (i != 0) {
            return ef7.s1(i2).X1(Long.valueOf(j));
        }
        return wec.h(i2).f();
    }

    public final long e0() {
        long j = this.y;
        if (j != 0) {
            return j;
        }
        return wec.h(this.currentAccount).e();
    }

    public final void f0(String str) {
        TL_account.checkUsername checkusername = new TL_account.checkUsername();
        checkusername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(checkusername, new fn0(this, str, checkusername, (byte) 11), 2);
    }

    public final void g0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(id idVar, TLRPC.User user) {
        try {
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        ef7.s1(this.currentAccount).j4(arrayList, false);
        uh7.a0(this.currentAccount).n1(arrayList, null, false, true);
        wec.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void i0(id idVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        jj.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
        l0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !b0(this.r)) {
            l0();
            return;
        }
        TLRPC.User d0 = d0();
        if (getParentActivity() != null && d0 != null) {
            String p = jfc.p(d0);
            if (p == null) {
                p = "";
            }
            if (p.equals(this.r)) {
                finishFragment();
                return;
            }
            id idVar = new id(3, null, getParentActivity());
            TL_account.updateUsername updateusername = new TL_account.updateUsername();
            updateusername.username = this.r;
            lq7 f = lq7.f(this.currentAccount);
            int i = ef7.s5;
            f.k(2, 1);
            int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new fn0(this, idVar, updateusername, (byte) 10), 2);
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
            idVar.setOnCancelListener(new gt0(this, sendRequest, (byte) 1));
            idVar.show();
        }
    }

    public final void k0() {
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
            reorderusernames3.bot = ef7.s1(this.currentAccount).o1(j);
            reorderusernames3.order = arrayList3;
            reorderusernames = reorderusernames3;
        }
        getConnectionsManager().sendRequest(reorderusernames, new hf2((byte) 0));
        ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(e0()));
        X1.usernames = arrayList4;
        ef7.s1(this.currentAccount).i4(X1, false, true);
    }

    public final void l0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof oh5) && i == 0) {
                hl.C3(((oh5) childAt).getTextView());
            } else if (childAt instanceof we1) {
                hl.C3(childAt);
            } else if (childAt instanceof re1) {
                re1 re1Var = (re1) childAt;
                hl.C3(re1Var.a);
                hl.C3(re1Var.b);
            }
        }
        yw0.APP_ERROR.a();
    }

    public final void m0(int r12, boolean r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe1.m0(int, boolean, boolean):void");
    }

    public final void n0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                if (arrayList.get(i) == tL_username) {
                    m0(i + 4, z, z2);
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
        if (!ef7.e1().getBoolean("view_animations", true)) {
            c0(false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            c0(false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
