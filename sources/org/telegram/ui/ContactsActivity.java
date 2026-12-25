package org.telegram.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements fg4, r28, ow6, eod {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public long V;
    public String W;
    public boolean X;
    public iz2 Y;
    public String Z;
    public final gg4 a;
    public ef a0;
    public fz2 b;
    public boolean b0;
    public plb c;
    public boolean c0;
    public un9 d;
    public final jv6 d0;
    public c97 e;
    public c4b e0;
    public bi6 f;
    public String f0;
    public boolean g0;
    public ez2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public c4b n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public uy4 s;
    public boolean w;
    public yb1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new gg4(0, this, k93.h, 380L, 1.0f);
        this.phonebookRow = 0;
        this.w = true;
        this.P = true;
        this.Q = true;
        this.R = true;
        this.S = true;
        this.T = true;
        this.W = null;
        this.X = true;
        this.b0 = true;
        this.d0 = new jv6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 21);
    }

    public static v3b h0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final jb5 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.j6));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.t9));
        hashSet.add(Integer.valueOf(d7c.u9));
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        un9 un9Var = this.d;
        if (un9Var != null && un9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        un9 un9Var;
        if (i == v28.N) {
            fz2 fz2Var = this.b;
            if (fz2Var != null) {
                if (!this.r) {
                    fz2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                zn9 adapter = this.d.getAdapter();
                ez2 ez2Var = this.h;
                if (adapter == ez2Var) {
                    ez2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = cq7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (un9Var = this.d) != null) {
                int childCount = un9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof vuc) {
                        ((vuc) childAt).i(intValue);
                    }
                }
            }
            int i5 = cq7.A5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.j0) {
                this.j0 = true;
                o1 o1Var = this.k0;
                cn.r(o1Var);
                cn.h3(o1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = v28.c0;
        int i7 = v28.s;
        if (i == i6) {
            if (this.N && this.O) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                v28.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new wx1(bundle), false);
            }
        } else if (i == i7 && !this.O) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return !this.K;
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ie2 ie2Var = new ie2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new h8c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        }
        arrayList.add(new h8c(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        arrayList.add(new h8c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f7));
        arrayList.add(new h8c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.g7));
        arrayList.add(new h8c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.h7));
        arrayList.add(new h8c(this.d, 0, new Class[]{vuc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ie2Var, d7c.h6));
        arrayList.add(new h8c(this.d, 262148, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.i6));
        uy4 uy4Var = this.s;
        if (uy4Var != null) {
            arrayList.add(new h8c(uy4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.J9));
            arrayList.add(new h8c(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.K9));
        }
        return arrayList;
    }

    public final void i0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && yuc.h(this.currentAccount).Y && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.b0) {
                showDialog(el.v(parentActivity, new az2(this, (byte) 1)).a);
                return;
            }
            this.h0 = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.READ_CONTACTS");
            arrayList.add("android.permission.WRITE_CONTACTS");
            arrayList.add("android.permission.GET_ACCOUNTS");
            try {
                parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        plb plbVar = this.c;
        if (plbVar != null) {
            plbVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    @Override
    public final jb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        uy4 uy4Var = this.s;
        if (uy4Var != null) {
            uy4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void l0() {
        fz2 fz2Var;
        boolean z;
        uy4 uy4Var = this.s;
        if (uy4Var != null && (fz2Var = this.b) != null) {
            if (this.w && !this.H && !fz2Var.M) {
                z = true;
            } else {
                z = false;
            }
            uy4Var.e(z, true);
        }
    }

    public final void m0() {
        boolean z;
        int i;
        fz2 fz2Var = this.b;
        if (fz2Var != null && fz2Var.M) {
            z = true;
        } else {
            z = false;
        }
        if (this.q0 == z && this.r0) {
            return;
        }
        c4b c4bVar = this.e0;
        if (z) {
            i = 2131745296;
        } else {
            i = 2131745374;
        }
        c4bVar.setSearchFieldHint(uo6.M0(i, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void n0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.W != null) {
            if (getParentActivity() != null) {
                if (user.bot) {
                    if (user.bot_nochats) {
                        try {
                            b61.b0(this).t(uo6.M0(2131753063, null), null).j();
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    } else if (this.U != 0) {
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.U));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = fh2.w(4, O0);
                        ef efVar = alertDialog$Builder.a;
                        if (w) {
                            efVar.V = uo6.M0(2131754454, null);
                            efVar.X = uo6.M0(2131754453, null);
                            alertDialog$Builder.j(uo6.M0(2131754459, null), new jb2(this, user, str));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        } else {
                            efVar.X = uo6.M0(2131752509, null);
                            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        }
                        showDialog(efVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M0 = uo6.M0(2131689472, null);
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M0;
                String b0 = uo6.b0(this.W, lvc.r(user));
                if (!user.bot && this.R) {
                    b0 = jz6.n(b0, "\n\n", uo6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    f8c.X(editTextBoldCursor, d7c.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(d7c.R(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new hz2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                efVar2.X = b0;
                alertDialog$Builder2.j(uo6.M0(2131747396, null), new cz2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                showDialog(efVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = cn.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = cn.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        iz2 iz2Var = this.Y;
        if (iz2Var != null) {
            iz2Var.b(user);
            if (this.T) {
                this.Y = null;
            }
        }
        if (this.S) {
            finishFragment();
        }
    }

    public final void o0() {
        this.simpleActionBar.M();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            jv6 jv6Var = this.d0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof vuc) {
                    vuc vucVar = (vuc) childAt;
                    if (jv6Var.h(vucVar.getDialogId()) >= 0) {
                        vucVar.c(false, true);
                    }
                } else if (childAt instanceof ub9) {
                    ub9 ub9Var = (ub9) childAt;
                    if (jv6Var.h(ub9Var.getDialogId()) >= 0) {
                        ub9Var.u(false, true);
                    }
                }
                i++;
            } else {
                jv6Var.b();
                return;
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.N()) {
            if (z) {
                o0();
                return false;
            }
        } else {
            v3b v3bVar = this.simpleActionBar;
            if (v3bVar.Q) {
                if (z) {
                    v3bVar.z(true);
                }
            } else {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        Activity parentActivity;
        super.onBecomeFullyVisible();
        if (this.g0 && (parentActivity = getParentActivity()) != null) {
            this.g0 = false;
            if (parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (parentActivity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                    ef efVar = el.v(parentActivity, new az2(this, (byte) 0)).a;
                    this.a0 = efVar;
                    showDialog(efVar);
                    return;
                }
                i0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        ef efVar = this.a0;
        if (efVar != null && dialog == efVar && getParentActivity() != null && this.b0) {
            i0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        v28.f(this.currentAccount).b(this, v28.N);
        v28.f(this.currentAccount).b(this, 2);
        v28.f(this.currentAccount).b(this, v28.c0);
        v28.f(this.currentAccount).b(this, v28.s);
        this.g0 = yuc.h(this.currentAccount).Y;
        Bundle bundle = this.arguments;
        int i2 = 0;
        if (bundle != null) {
            this.I = bundle.getBoolean("onlyUsers", false);
            this.L = this.arguments.getBoolean("destroyAfterSelect", false);
            this.M = this.arguments.getBoolean("returnAsResult", false);
            this.N = this.arguments.getBoolean("createSecretChat", false);
            this.W = this.arguments.getString("selectAlertString");
            this.X = this.arguments.getBoolean("allowUsernameSearch", true);
            this.R = this.arguments.getBoolean("needForwardCount", true);
            this.Q = this.arguments.getBoolean("allowBots", true);
            this.P = this.arguments.getBoolean("allowSelf", true);
            this.U = this.arguments.getLong("channelId", 0L);
            this.S = this.arguments.getBoolean("needFinishFragment", true);
            this.V = this.arguments.getLong("chat_id", 0L);
            this.c0 = this.arguments.getBoolean("disableSections", false);
            this.T = this.arguments.getBoolean("resetDelegate", false);
            this.J = this.arguments.getBoolean("needPhonebook", false);
            this.K = this.arguments.getBoolean("hasMainTabs", false);
        } else {
            this.J = true;
        }
        if (!this.N && !this.M) {
            this.r = xwa.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.K) {
            i = cn.M(72.0f);
        } else {
            i = 0;
        }
        this.l0 = i;
        if (this.K) {
            i2 = cn.M(64.0f);
        }
        this.m0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.N);
        v28.f(this.currentAccount).n(this, 2);
        v28.f(this.currentAccount).n(this, v28.c0);
        v28.f(this.currentAccount).n(this, v28.s);
        this.Y = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        zi0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        k0();
        j0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.z(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        h03.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = cq7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        fz2 fz2Var = this.b;
        if (fz2Var != null) {
            fz2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                un9 un9Var = this.d;
                if (un9Var != null) {
                    un9Var.F1();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void p0(int i) {
        boolean z;
        cq7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        v28.f(this.currentAccount).k(v28.Y5, new Object[0]);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = z;
        if (i == 0) {
            return;
        }
        i0(false);
    }

    @Override
    public final void q(ipd ipdVar) {
        this.p0 = ipdVar.a.f(8).d;
        j0();
    }

    public final void q0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", h03.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void r0(View view, int i, int i2) {
        String str;
        zn9 adapter = this.d.getAdapter();
        ez2 ez2Var = this.h;
        jv6 jv6Var = this.d0;
        if (adapter == ez2Var) {
            ez2Var.getClass();
            Object E = this.h.E(i2);
            if (!jv6Var.i() && (view instanceof ub9)) {
                ub9 ub9Var = (ub9) view;
                if (ub9Var.getUser() != null && ub9Var.getUser().contact) {
                    t0(ub9Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                ez2 ez2Var2 = this.h;
                int size = ez2Var2.d.size();
                int size2 = ez2Var2.L.size();
                wca wcaVar = ez2Var2.f;
                int size3 = wcaVar.e.size();
                int size4 = wcaVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().p4(arrayList, false);
                    qs7.a0(this.currentAccount).q1(arrayList, null, false, true);
                }
                if (this.M) {
                    n0(user, true, null);
                    return;
                } else if (this.N) {
                    if (user.id != yuc.h(this.currentAccount).e()) {
                        this.O = true;
                        bfa.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new wx1(bundle), this.S);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (cq7.w1(this.currentAccount).B2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    hz7 hz7Var = new hz7(this, getParentActivity());
                    hz7Var.D0(str2, true);
                    hz7Var.show();
                    return;
                }
                return;
            } else if (E instanceof e03) {
                e03 e03Var = (e03) E;
                el.u(this, e03Var.i, e03Var.j, (String) e03Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof i03)) {
                uy4 uy4Var = this.s;
                if (uy4Var != null) {
                    uy4Var.performClick();
                }
            } else if (!jv6Var.i() && (view instanceof vuc)) {
                t0((vuc) view);
            } else if ((!this.I || i != 0) && S == 0) {
                if (this.J) {
                    if (Q == 0) {
                        if (cq7.w1(this.currentAccount).B2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new d56());
                        }
                    } else if (Q == 1) {
                        presentFragment(new kc1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (cq7.w1(this.currentAccount).B2()) {
                            i5.b(this.currentAccount);
                            return;
                        }
                        long j = this.V;
                        if (j == 0) {
                            j = this.U;
                        }
                        ?? eVar = new org.telegram.ui.ActionBar.e(null);
                        eVar.d = j;
                        presentFragment((org.telegram.ui.ActionBar.e) eVar);
                    }
                } else if (Q == 0) {
                    if (cq7.w1(this.currentAccount).B2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new ap5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (cq7.w1(this.currentAccount).B2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences g1 = cq7.g1();
                    boolean z = e41.a;
                    presentFragment(new x8(0));
                    g1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) O;
                    if (this.M) {
                        n0(user2, true, null);
                    } else if (this.N) {
                        this.O = true;
                        bfa.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new wx1(bundle2), this.S);
                        }
                    }
                } else if (O instanceof e03) {
                    ArrayList arrayList2 = ((e03) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = uo6.M0(2131748748, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = M0;
                        efVar.V = uo6.M0(2131689472, null);
                        alertDialog$Builder.j(uo6.M0(2131747396, null), new jb2(this, str, (byte) 11));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        showDialog(efVar);
                    }
                }
            }
        }
    }

    public final void s0() {
        if (cq7.w1(this.currentAccount).B2()) {
            i5.b(this.currentAccount);
        } else {
            new hz7(this, getParentActivity()).show();
        }
    }

    public final void t0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof vuc;
        boolean z3 = true;
        jv6 jv6Var = this.d0;
        if (z2) {
            vuc vucVar = (vuc) viewGroup;
            long dialogId = vucVar.getDialogId();
            if (jv6Var.h(dialogId) >= 0) {
                jv6Var.l(dialogId);
                vucVar.c(false, true);
            } else if (vucVar.getCurrentObject() instanceof TLRPC.User) {
                jv6Var.k(dialogId, (TLRPC.User) vucVar.getCurrentObject());
                vucVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof ub9) {
            ub9 ub9Var = (ub9) viewGroup;
            long dialogId2 = ub9Var.getDialogId();
            if (jv6Var.h(dialogId2) >= 0) {
                jv6Var.l(dialogId2);
                ub9Var.u(false, true);
            } else if (ub9Var.getUser() != null) {
                jv6Var.k(dialogId2, ub9Var.getUser());
                ub9Var.u(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.N()) {
            if (jv6Var.i()) {
                o0();
                return;
            }
        } else {
            if (z) {
                cn.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(jv6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        }
        this.simpleActionBar.Z(jv6Var.m(), z3);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            fz2 fz2Var = this.b;
            ArrayList arrayList = fz2Var.R;
            fz2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((vf6) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final void y() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        c97 c97Var = this.e;
        c97Var.b = 1;
        c97Var.d(0, 0, false, false);
    }

    @Override
    public final void K() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
