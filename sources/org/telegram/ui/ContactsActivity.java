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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements hg4, f38, rw6, opd {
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
    public kz2 Y;
    public String Z;
    public final ig4 a;
    public ef a0;
    public hz2 b;
    public boolean b0;
    public omb c;
    public boolean c0;
    public uo9 d;
    public final mv6 d0;
    public r97 e;
    public c5b e0;
    public di6 f;
    public String f0;
    public boolean g0;
    public gz2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public c5b n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public wy4 s;
    public boolean w;
    public ac1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ig4(0, this, m93.h, 380L, 1.0f);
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
        this.d0 = new mv6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 21);
    }

    public static v4b h0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final lb5 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.j6));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.t9));
        hashSet.add(Integer.valueOf(l8c.u9));
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        uo9 uo9Var = this.d;
        if (uo9Var != null && uo9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uo9 uo9Var;
        if (i == j38.N) {
            hz2 hz2Var = this.b;
            if (hz2Var != null) {
                if (!this.r) {
                    hz2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                zo9 adapter = this.d.getAdapter();
                gz2 gz2Var = this.h;
                if (adapter == gz2Var) {
                    gz2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pq7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (uo9Var = this.d) != null) {
                int childCount = uo9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof ewc) {
                        ((ewc) childAt).i(intValue);
                    }
                }
            }
            int i5 = pq7.A5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.j0) {
                this.j0 = true;
                o1 o1Var = this.k0;
                cn.r(o1Var);
                cn.h3(o1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = j38.c0;
        int i7 = j38.s;
        if (i == i6) {
            if (this.N && this.O) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                j38.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new yx1(bundle), false);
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
    public final uo9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je2 je2Var = new je2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new p9c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        }
        arrayList.add(new p9c(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
        arrayList.add(new p9c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f7));
        arrayList.add(new p9c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.g7));
        arrayList.add(new p9c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.h7));
        arrayList.add(new p9c(this.d, 0, new Class[]{ewc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, je2Var, l8c.h6));
        arrayList.add(new p9c(this.d, 262148, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.i6));
        wy4 wy4Var = this.s;
        if (wy4Var != null) {
            arrayList.add(new p9c(wy4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.J9));
            arrayList.add(new p9c(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.K9));
        }
        return arrayList;
    }

    public final void i0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && hwc.h(this.currentAccount).Y && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.b0) {
                showDialog(el.v(parentActivity, new cz2(this, (byte) 1)).a);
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
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        omb ombVar = this.c;
        if (ombVar != null) {
            ombVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    @Override
    public final lb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        wy4 wy4Var = this.s;
        if (wy4Var != null) {
            wy4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void l0() {
        hz2 hz2Var;
        boolean z;
        wy4 wy4Var = this.s;
        if (wy4Var != null && (hz2Var = this.b) != null) {
            if (this.w && !this.H && !hz2Var.M) {
                z = true;
            } else {
                z = false;
            }
            wy4Var.e(z, true);
        }
    }

    public final void m0() {
        boolean z;
        int i;
        hz2 hz2Var = this.b;
        if (hz2Var != null && hz2Var.M) {
            z = true;
        } else {
            z = false;
        }
        if (this.q0 == z && this.r0) {
            return;
        }
        c5b c5bVar = this.e0;
        if (z) {
            i = 2131745293;
        } else {
            i = 2131745371;
        }
        c5bVar.setSearchFieldHint(xo6.M0(i, null));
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
                            d61.b0(this).t(xo6.M0(2131753063, null), null).j();
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    } else if (this.U != 0) {
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.U));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = hh2.w(4, N0);
                        ef efVar = alertDialog$Builder.a;
                        if (w) {
                            efVar.V = xo6.M0(2131754454, null);
                            efVar.X = xo6.M0(2131754453, null);
                            alertDialog$Builder.j(xo6.M0(2131754459, null), new lb2(this, user, str));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        } else {
                            efVar.X = xo6.M0(2131752509, null);
                            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        }
                        showDialog(efVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M0 = xo6.M0(2131689472, null);
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M0;
                String b0 = xo6.b0(this.W, uwc.r(user));
                if (!user.bot && this.R) {
                    b0 = yz6.m(b0, "\n\n", xo6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    n9c.X(editTextBoldCursor, l8c.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(l8c.R(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new jz2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                efVar2.X = b0;
                alertDialog$Builder2.j(xo6.M0(2131747393, null), new ez2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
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
        kz2 kz2Var = this.Y;
        if (kz2Var != null) {
            kz2Var.b(user);
            if (this.T) {
                this.Y = null;
            }
        }
        if (this.S) {
            finishFragment();
        }
    }

    public final void o0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            mv6 mv6Var = this.d0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof ewc) {
                    ewc ewcVar = (ewc) childAt;
                    if (mv6Var.h(ewcVar.getDialogId()) >= 0) {
                        ewcVar.c(false, true);
                    }
                } else if (childAt instanceof tc9) {
                    tc9 tc9Var = (tc9) childAt;
                    if (mv6Var.h(tc9Var.getDialogId()) >= 0) {
                        tc9Var.u(false, true);
                    }
                }
                i++;
            } else {
                mv6Var.b();
                return;
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
            if (z) {
                o0();
                return false;
            }
        } else {
            v4b v4bVar = this.simpleActionBar;
            if (v4bVar.Q) {
                if (z) {
                    v4bVar.y(true);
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
                    ef efVar = el.v(parentActivity, new cz2(this, (byte) 0)).a;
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
        j38.f(this.currentAccount).b(this, j38.N);
        j38.f(this.currentAccount).b(this, 2);
        j38.f(this.currentAccount).b(this, j38.c0);
        j38.f(this.currentAccount).b(this, j38.s);
        this.g0 = hwc.h(this.currentAccount).Y;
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
            this.r = yxa.H0;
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
        j38.f(this.currentAccount).n(this, j38.N);
        j38.f(this.currentAccount).n(this, 2);
        j38.f(this.currentAccount).n(this, j38.c0);
        j38.f(this.currentAccount).n(this, j38.s);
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
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.y(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        j03.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = pq7.g1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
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
        hz2 hz2Var = this.b;
        if (hz2Var != null) {
            hz2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                uo9 uo9Var = this.d;
                if (uo9Var != null) {
                    uo9Var.F1();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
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
        pq7.g1().edit().putBoolean("askAboutContacts2", false).commit();
        j38.f(this.currentAccount).k(j38.Y5, new Object[0]);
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
    public final void q(rqd rqdVar) {
        this.p0 = rqdVar.a.f(8).d;
        j0();
    }

    public final void q0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", j03.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void r0(View view, int i, int i2) {
        String str;
        zo9 adapter = this.d.getAdapter();
        gz2 gz2Var = this.h;
        mv6 mv6Var = this.d0;
        if (adapter == gz2Var) {
            gz2Var.getClass();
            Object E = this.h.E(i2);
            if (!mv6Var.i() && (view instanceof tc9)) {
                tc9 tc9Var = (tc9) view;
                if (tc9Var.getUser() != null && tc9Var.getUser().contact) {
                    t0(tc9Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                gz2 gz2Var2 = this.h;
                int size = gz2Var2.d.size();
                int size2 = gz2Var2.L.size();
                wda wdaVar = gz2Var2.f;
                int size3 = wdaVar.e.size();
                int size4 = wdaVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().o4(arrayList, false);
                    et7.a0(this.currentAccount).q1(arrayList, null, false, true);
                }
                if (this.M) {
                    n0(user, true, null);
                    return;
                } else if (this.N) {
                    if (user.id != hwc.h(this.currentAccount).e()) {
                        this.O = true;
                        bga.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new yx1(bundle), this.S);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (pq7.v1(this.currentAccount).A2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    vz7 vz7Var = new vz7(this, getParentActivity());
                    vz7Var.D0(str2, true);
                    vz7Var.show();
                    return;
                }
                return;
            } else if (E instanceof g03) {
                g03 g03Var = (g03) E;
                el.u(this, g03Var.i, g03Var.j, (String) g03Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof k03)) {
                wy4 wy4Var = this.s;
                if (wy4Var != null) {
                    wy4Var.performClick();
                }
            } else if (!mv6Var.i() && (view instanceof ewc)) {
                t0((ewc) view);
            } else if ((!this.I || i != 0) && S == 0) {
                if (this.J) {
                    if (Q == 0) {
                        if (pq7.v1(this.currentAccount).A2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new g56());
                        }
                    } else if (Q == 1) {
                        presentFragment(new mc1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (pq7.v1(this.currentAccount).A2()) {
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
                    if (pq7.v1(this.currentAccount).A2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new ep5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (pq7.v1(this.currentAccount).A2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences f1 = pq7.f1();
                    boolean z = g41.a;
                    presentFragment(new x8(0));
                    f1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) O;
                    if (this.M) {
                        n0(user2, true, null);
                    } else if (this.N) {
                        this.O = true;
                        bga.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new yx1(bundle2), this.S);
                        }
                    }
                } else if (O instanceof g03) {
                    ArrayList arrayList2 = ((g03) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = xo6.M0(2131748745, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = M0;
                        efVar.V = xo6.M0(2131689472, null);
                        alertDialog$Builder.j(xo6.M0(2131747393, null), new lb2(this, str, (byte) 11));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        showDialog(efVar);
                    }
                }
            }
        }
    }

    public final void s0() {
        if (pq7.v1(this.currentAccount).A2()) {
            i5.b(this.currentAccount);
        } else {
            new vz7(this, getParentActivity()).show();
        }
    }

    public final void t0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof ewc;
        boolean z3 = true;
        mv6 mv6Var = this.d0;
        if (z2) {
            ewc ewcVar = (ewc) viewGroup;
            long dialogId = ewcVar.getDialogId();
            if (mv6Var.h(dialogId) >= 0) {
                mv6Var.l(dialogId);
                ewcVar.c(false, true);
            } else if (ewcVar.getCurrentObject() instanceof TLRPC.User) {
                mv6Var.k(dialogId, (TLRPC.User) ewcVar.getCurrentObject());
                ewcVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof tc9) {
            tc9 tc9Var = (tc9) viewGroup;
            long dialogId2 = tc9Var.getDialogId();
            if (mv6Var.h(dialogId2) >= 0) {
                mv6Var.l(dialogId2);
                tc9Var.u(false, true);
            } else if (tc9Var.getUser() != null) {
                mv6Var.k(dialogId2, tc9Var.getUser());
                tc9Var.u(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.M()) {
            if (mv6Var.i()) {
                o0();
                return;
            }
        } else {
            if (z) {
                cn.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Y(mv6Var.m(), false);
                this.simpleActionBar.f0();
            }
            z3 = false;
        }
        this.simpleActionBar.Y(mv6Var.m(), z3);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            hz2 hz2Var = this.b;
            ArrayList arrayList = hz2Var.R;
            hz2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((yf6) arrayList.get(i2)).setLetterProgress(f);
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
        r97 r97Var = this.e;
        r97Var.b = 1;
        r97Var.d(0, 0, false, false);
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
    public final void v0(float f, int i) {
    }
}
