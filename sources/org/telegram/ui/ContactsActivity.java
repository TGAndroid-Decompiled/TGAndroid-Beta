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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements lc4, ax7, xq6, x2g {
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
    public kw2 Y;
    public String Z;
    public final mc4 a;
    public ze a0;
    public iw2 b;
    public boolean b0;
    public scb c;
    public boolean c0;
    public ch9 d;
    public final sp6 d0;
    public t37 e;
    public nva e0;
    public xb6 f;
    public String f0;
    public boolean g0;
    public hw2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public nva n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public ru4 s;
    public boolean w;
    public qa1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new mc4(0, this, i63.h, 380L, 1.0f);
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
        this.d0 = new sp6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 23);
    }

    public static gva i0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            iw2 iw2Var = this.b;
            ArrayList arrayList = iw2Var.R;
            iw2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((s96) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final View Z() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.j6));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.u9));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ch9 ch9Var;
        if (i == ex7.N) {
            iw2 iw2Var = this.b;
            if (iw2Var != null) {
                if (!this.r) {
                    iw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                gh9 adapter = this.d.getAdapter();
                hw2 hw2Var = this.h;
                if (adapter == hw2Var) {
                    hw2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = mk7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (ch9Var = this.d) != null) {
                int childCount = ch9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof q9f) {
                        ((q9f) childAt).i(intValue);
                    }
                }
            }
            int i5 = mk7.A5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.j0) {
                this.j0 = true;
                o1 o1Var = this.k0;
                nm.r(o1Var);
                nm.i3(o1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = ex7.c0;
        int i7 = ex7.s;
        if (i == i6) {
            if (this.N && this.O) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                ex7.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new yv1(bundle), false);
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
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        ch9 ch9Var = this.d;
        if (ch9Var != null && ch9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new cne(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        }
        arrayList.add(new cne(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f7));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g7));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h7));
        arrayList.add(new cne(this.d, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        arrayList.add(new cne(this.d, 262148, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.i6));
        ru4 ru4Var = this.s;
        if (ru4Var != null) {
            arrayList.add(new cne(ru4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.J9));
            arrayList.add(new cne(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.K9));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && t9f.h(this.currentAccount).Y && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.b0) {
                showDialog(qk.v(parentActivity, new dw2(this, (byte) 1)).a);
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
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final e75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        scb scbVar = this.c;
        if (scbVar != null) {
            scbVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    public final void l0() {
        ru4 ru4Var = this.s;
        if (ru4Var != null) {
            ru4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void m0() {
        iw2 iw2Var;
        boolean z;
        ru4 ru4Var = this.s;
        if (ru4Var != null && (iw2Var = this.b) != null) {
            if (this.w && !this.H && !iw2Var.M) {
                z = true;
            } else {
                z = false;
            }
            ru4Var.e(z, true);
        }
    }

    public final void n0() {
        boolean z;
        int i;
        iw2 iw2Var = this.b;
        if (iw2Var != null && iw2Var.M) {
            z = true;
        } else {
            z = false;
        }
        if (this.q0 == z && this.r0) {
            return;
        }
        nva nvaVar = this.e0;
        if (z) {
            i = 2131745263;
        } else {
            i = 2131745341;
        }
        nvaVar.setSearchFieldHint(fj6.M0(i, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void o0(k2d k2dVar, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.W != null) {
            if (getParentActivity() != null) {
                if (k2dVar.bot) {
                    if (k2dVar.bot_nochats) {
                        try {
                            v41.b0(this).t(fj6.M0(2131753063, null), null).j();
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    } else if (this.U != 0) {
                        bxb O0 = getMessagesController().O0(Long.valueOf(this.U));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = qe2.w(4, O0);
                        ze zeVar = alertDialog$Builder.a;
                        if (w) {
                            zeVar.V = fj6.M0(2131754454, null);
                            zeVar.X = fj6.M0(2131754453, null);
                            alertDialog$Builder.j(fj6.M0(2131754459, null), new f92(this, k2dVar, str));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        } else {
                            zeVar.X = fj6.M0(2131752509, null);
                            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        }
                        showDialog(zeVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131689472, null);
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M0;
                String b0 = fj6.b0(this.W, faf.r(k2dVar));
                if (!k2dVar.bot && this.R) {
                    b0 = zt6.o(b0, "\n\n", fj6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    ane.X(editTextBoldCursor, yle.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(yle.R(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new defpackage.u(editTextBoldCursor, (byte) 19));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                zeVar2.X = b0;
                alertDialog$Builder2.j(fj6.M0(2131747363, null), new fw2(this, k2dVar, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                showDialog(zeVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = nm.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = nm.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        kw2 kw2Var = this.Y;
        if (kw2Var != null) {
            kw2Var.b(k2dVar);
            if (this.T) {
                this.Y = null;
            }
        }
        if (this.S) {
            finishFragment();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.N()) {
            if (z) {
                p0();
                return false;
            }
        } else {
            gva gvaVar = this.simpleActionBar;
            if (gvaVar.Q) {
                if (z) {
                    gvaVar.y(true);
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
                    ze zeVar = qk.v(parentActivity, new dw2(this, (byte) 0)).a;
                    this.a0 = zeVar;
                    showDialog(zeVar);
                    return;
                }
                j0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        ze zeVar = this.a0;
        if (zeVar != null && dialog == zeVar && getParentActivity() != null && this.b0) {
            j0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        ex7.f(this.currentAccount).b(this, ex7.N);
        ex7.f(this.currentAccount).b(this, 2);
        ex7.f(this.currentAccount).b(this, ex7.c0);
        ex7.f(this.currentAccount).b(this, ex7.s);
        this.g0 = t9f.h(this.currentAccount).Y;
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
            this.r = apa.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.K) {
            i = nm.M(72.0f);
        } else {
            i = 0;
        }
        this.l0 = i;
        if (this.K) {
            i2 = nm.M(64.0f);
        }
        this.m0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.N);
        ex7.f(this.currentAccount).n(this, 2);
        ex7.f(this.currentAccount).n(this, ex7.c0);
        ex7.f(this.currentAccount).n(this, ex7.s);
        this.Y = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        di0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        l0();
        k0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.y(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        jx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = mk7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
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
        iw2 iw2Var = this.b;
        if (iw2Var != null) {
            iw2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                ch9 ch9Var = this.d;
                if (ch9Var != null) {
                    ch9Var.F1();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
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

    public final void p0() {
        this.simpleActionBar.M();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            sp6 sp6Var = this.d0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof q9f) {
                    q9f q9fVar = (q9f) childAt;
                    if (sp6Var.h(q9fVar.getDialogId()) >= 0) {
                        q9fVar.c(false, true);
                    }
                } else if (childAt instanceof l59) {
                    l59 l59Var = (l59) childAt;
                    if (sp6Var.h(l59Var.getDialogId()) >= 0) {
                        l59Var.v(false, true);
                    }
                }
                i++;
            } else {
                sp6Var.b();
                return;
            }
        }
    }

    public final void q0(int i) {
        boolean z;
        mk7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        ex7.f(this.currentAccount).k(ex7.Y5, new Object[0]);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = z;
        if (i == 0) {
            return;
        }
        j0(false);
    }

    @Override
    public final void r(b4g b4gVar) {
        this.p0 = b4gVar.a.f(8).d;
        k0();
    }

    public final void r0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", jx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void s0(View view, int i, int i2) {
        String str;
        gh9 adapter = this.d.getAdapter();
        hw2 hw2Var = this.h;
        sp6 sp6Var = this.d0;
        if (adapter == hw2Var) {
            hw2Var.getClass();
            Object E = this.h.E(i2);
            if (!sp6Var.i() && (view instanceof l59)) {
                l59 l59Var = (l59) view;
                if (l59Var.getUser() != null && l59Var.getUser().contact) {
                    u0(l59Var);
                    return;
                }
                return;
            } else if (E instanceof k2d) {
                k2d k2dVar = (k2d) E;
                hw2 hw2Var2 = this.h;
                int size = hw2Var2.d.size();
                int size2 = hw2Var2.L.size();
                q5a q5aVar = hw2Var2.f;
                int size3 = q5aVar.e.size();
                int size4 = q5aVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(k2dVar);
                    getMessagesController().o4(arrayList, false);
                    cn7.c0(this.currentAccount).s1(arrayList, null, false, true);
                }
                if (this.M) {
                    o0(k2dVar, true, null);
                    return;
                } else if (this.N) {
                    if (k2dVar.id != t9f.h(this.currentAccount).e()) {
                        this.O = true;
                        t7a.i(this.currentAccount).A(getParentActivity(), k2dVar);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", k2dVar.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new yv1(bundle), this.S);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (mk7.w1(this.currentAccount).B2()) {
                        csg.b(this.currentAccount);
                        return;
                    }
                    qt7 qt7Var = new qt7(this, getParentActivity());
                    qt7Var.D0(str2, true);
                    qt7Var.show();
                    return;
                }
                return;
            } else if (E instanceof gx2) {
                gx2 gx2Var = (gx2) E;
                qk.u(this, gx2Var.i, gx2Var.j, (String) gx2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof kx2)) {
                ru4 ru4Var = this.s;
                if (ru4Var != null) {
                    ru4Var.performClick();
                }
            } else if (!sp6Var.i() && (view instanceof q9f)) {
                u0((q9f) view);
            } else if ((!this.I || i != 0) && S == 0) {
                if (this.J) {
                    if (Q == 0) {
                        if (mk7.w1(this.currentAccount).B2()) {
                            csg.b(this.currentAccount);
                        } else {
                            presentFragment(new mz5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new ab1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (mk7.w1(this.currentAccount).B2()) {
                            csg.b(this.currentAccount);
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
                    if (mk7.w1(this.currentAccount).B2()) {
                        csg.b(this.currentAccount);
                    } else {
                        presentFragment(new lj5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (mk7.w1(this.currentAccount).B2()) {
                        csg.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences g1 = mk7.g1();
                    boolean z = z21.a;
                    presentFragment(new v8(0));
                    g1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof k2d) {
                    k2d k2dVar2 = (k2d) O;
                    if (this.M) {
                        o0(k2dVar2, true, null);
                    } else if (this.N) {
                        this.O = true;
                        t7a.i(this.currentAccount).A(getParentActivity(), k2dVar2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", k2dVar2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new yv1(bundle2), this.S);
                        }
                    }
                } else if (O instanceof gx2) {
                    ArrayList arrayList2 = ((gx2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fj6.M0(2131748748, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        zeVar.V = fj6.M0(2131689472, null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), new f92(this, str, (byte) 11));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        showDialog(zeVar);
                    }
                }
            }
        }
    }

    public final void t0() {
        if (mk7.w1(this.currentAccount).B2()) {
            csg.b(this.currentAccount);
        } else {
            new qt7(this, getParentActivity()).show();
        }
    }

    public final void u0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof q9f;
        boolean z3 = true;
        sp6 sp6Var = this.d0;
        if (z2) {
            q9f q9fVar = (q9f) viewGroup;
            long dialogId = q9fVar.getDialogId();
            if (sp6Var.h(dialogId) >= 0) {
                sp6Var.l(dialogId);
                q9fVar.c(false, true);
            } else if (q9fVar.getCurrentObject() instanceof k2d) {
                sp6Var.k(dialogId, (k2d) q9fVar.getCurrentObject());
                q9fVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof l59) {
            l59 l59Var = (l59) viewGroup;
            long dialogId2 = l59Var.getDialogId();
            if (sp6Var.h(dialogId2) >= 0) {
                sp6Var.l(dialogId2);
                l59Var.v(false, true);
            } else if (l59Var.getUser() != null) {
                sp6Var.k(dialogId2, l59Var.getUser());
                l59Var.v(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.N()) {
            if (sp6Var.i()) {
                p0();
                return;
            }
        } else {
            if (z) {
                nm.x1(this.fragmentView.findFocus());
                this.simpleActionBar.a0(sp6Var.m(), false);
                this.simpleActionBar.h0();
            }
            z3 = false;
        }
        this.simpleActionBar.a0(sp6Var.m(), z3);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void y() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        t37 t37Var = this.e;
        t37Var.b = 1;
        t37Var.d(0, 0, false, false);
    }

    @Override
    public final void L() {
    }

    @Override
    public final void X() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void V(float f, int i) {
    }
}
