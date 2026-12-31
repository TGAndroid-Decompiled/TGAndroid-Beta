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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements ka4, ss7, gn6, nag {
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
    public vu2 Y;
    public String Z;
    public final la4 a;
    public bf a0;
    public tu2 b;
    public boolean b0;
    public r5b c;
    public boolean c0;
    public rb9 d;
    public final bm6 d0;
    public vz6 e;
    public woa e0;
    public l86 f;
    public String f0;
    public boolean g0;
    public su2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public woa n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public ds4 s;
    public boolean w;
    public ca1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new la4(0, this, t43.h, 380L, 1.0f);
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
        this.d0 = new bm6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 23);
    }

    public static poa f0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final k45 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            tu2 tu2Var = this.b;
            ArrayList arrayList = tu2Var.R;
            tu2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((h66) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final View Y() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.j6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.u9));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        rb9 rb9Var = this.d;
        if (rb9Var != null && rb9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final android.view.View createView(android.content.Context r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rb9 rb9Var;
        if (i == ws7.N) {
            tu2 tu2Var = this.b;
            if (tu2Var != null) {
                if (!this.r) {
                    tu2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                vb9 adapter = this.d.getAdapter();
                su2 su2Var = this.h;
                if (adapter == su2Var) {
                    su2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = gg7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (rb9Var = this.d) != null) {
                int childCount = rb9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof whf) {
                        ((whf) childAt).i(intValue);
                    }
                }
            }
            int i5 = gg7.A5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.j0) {
                this.j0 = true;
                o1 o1Var = this.k0;
                pm.r(o1Var);
                pm.i3(o1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = ws7.c0;
        int i7 = ws7.s;
        if (i == i6) {
            if (this.N && this.O) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                ws7.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new wu1(bundle), false);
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
    public final rb9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new dwe(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        }
        arrayList.add(new dwe(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f7));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g7));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h7));
        arrayList.add(new dwe(this.d, 0, new Class[]{whf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        arrayList.add(new dwe(this.d, 262148, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.i6));
        ds4 ds4Var = this.s;
        if (ds4Var != null) {
            arrayList.add(new dwe(ds4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.J9));
            arrayList.add(new dwe(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.K9));
        }
        return arrayList;
    }

    public final void i0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && zhf.h(this.currentAccount).Y && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.b0) {
                showDialog(sk.v(parentActivity, new ou2(this, (byte) 1)).a);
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
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0() {
        r5b r5bVar = this.c;
        if (r5bVar != null) {
            r5bVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    public final void k0() {
        ds4 ds4Var = this.s;
        if (ds4Var != null) {
            ds4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void l0() {
        tu2 tu2Var;
        boolean z;
        ds4 ds4Var = this.s;
        if (ds4Var != null && (tu2Var = this.b) != null) {
            if (this.w && !this.H && !tu2Var.M) {
                z = true;
            } else {
                z = false;
            }
            ds4Var.e(z, true);
        }
    }

    public final void m0() {
        boolean z;
        int i;
        tu2 tu2Var = this.b;
        if (tu2Var != null && tu2Var.M) {
            z = true;
        } else {
            z = false;
        }
        if (this.q0 == z && this.r0) {
            return;
        }
        woa woaVar = this.e0;
        if (z) {
            i = 2131745263;
        } else {
            i = 2131745341;
        }
        woaVar.setSearchFieldHint(rf6.M0(i, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void n0(s8d s8dVar, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.W != null) {
            if (getParentActivity() != null) {
                if (s8dVar.bot) {
                    if (s8dVar.bot_nochats) {
                        try {
                            j41.b0(this).t(rf6.M0(2131753063, null), null).j();
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    } else if (this.U != 0) {
                        iqb O0 = getMessagesController().O0(Long.valueOf(this.U));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = gd2.w(4, O0);
                        bf bfVar = alertDialog$Builder.a;
                        if (w) {
                            bfVar.V = rf6.M0(2131754454, null);
                            bfVar.X = rf6.M0(2131754453, null);
                            alertDialog$Builder.j(rf6.M0(2131754459, null), new y72(this, s8dVar, str));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        } else {
                            bfVar.X = rf6.M0(2131752509, null);
                            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        }
                        showDialog(bfVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131689472, null);
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M0;
                String b0 = rf6.b0(this.W, iif.r(s8dVar));
                if (!s8dVar.bot && this.R) {
                    b0 = zo6.o(b0, "\n\n", rf6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    bwe.X(editTextBoldCursor, ave.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(ave.R(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new defpackage.u(editTextBoldCursor, (byte) 20));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                bfVar2.X = b0;
                alertDialog$Builder2.j(rf6.M0(2131747363, null), new qu2(this, s8dVar, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = pm.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = pm.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        vu2 vu2Var = this.Y;
        if (vu2Var != null) {
            vu2Var.b(s8dVar);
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
            bm6 bm6Var = this.d0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof whf) {
                    whf whfVar = (whf) childAt;
                    if (bm6Var.h(whfVar.getDialogId()) >= 0) {
                        whfVar.c(false, true);
                    }
                } else if (childAt instanceof f09) {
                    f09 f09Var = (f09) childAt;
                    if (bm6Var.h(f09Var.getDialogId()) >= 0) {
                        f09Var.u(false, true);
                    }
                }
                i++;
            } else {
                bm6Var.b();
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
            poa poaVar = this.simpleActionBar;
            if (poaVar.Q) {
                if (z) {
                    poaVar.y(true);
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
                    bf bfVar = sk.v(parentActivity, new ou2(this, (byte) 0)).a;
                    this.a0 = bfVar;
                    showDialog(bfVar);
                    return;
                }
                i0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        bf bfVar = this.a0;
        if (bfVar != null && dialog == bfVar && getParentActivity() != null && this.b0) {
            i0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        ws7.f(this.currentAccount).b(this, ws7.N);
        ws7.f(this.currentAccount).b(this, 2);
        ws7.f(this.currentAccount).b(this, ws7.c0);
        ws7.f(this.currentAccount).b(this, ws7.s);
        this.g0 = zhf.h(this.currentAccount).Y;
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
            this.r = oia.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.K) {
            i = pm.M(72.0f);
        } else {
            i = 0;
        }
        this.l0 = i;
        if (this.K) {
            i2 = pm.M(64.0f);
        }
        this.m0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.N);
        ws7.f(this.currentAccount).n(this, 2);
        ws7.f(this.currentAccount).n(this, ws7.c0);
        ws7.f(this.currentAccount).n(this, ws7.s);
        this.Y = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        xh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        k0();
        j0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.y(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        uv2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = gg7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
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
        tu2 tu2Var = this.b;
        if (tu2Var != null) {
            tu2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                rb9 rb9Var = this.d;
                if (rb9Var != null) {
                    rb9Var.F1();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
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
        gg7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        ws7.f(this.currentAccount).k(ws7.Y5, new Object[0]);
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
    public final void q(qbg qbgVar) {
        this.p0 = qbgVar.a.f(8).d;
        j0();
    }

    public final void q0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", uv2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void r0(View view, int i, int i2) {
        String str;
        vb9 adapter = this.d.getAdapter();
        su2 su2Var = this.h;
        bm6 bm6Var = this.d0;
        if (adapter == su2Var) {
            su2Var.getClass();
            Object E = this.h.E(i2);
            if (!bm6Var.i() && (view instanceof f09)) {
                f09 f09Var = (f09) view;
                if (f09Var.getUser() != null && f09Var.getUser().contact) {
                    t0(f09Var);
                    return;
                }
                return;
            } else if (E instanceof s8d) {
                s8d s8dVar = (s8d) E;
                su2 su2Var2 = this.h;
                int size = su2Var2.d.size();
                int size2 = su2Var2.L.size();
                sz9 sz9Var = su2Var2.f;
                int size3 = sz9Var.e.size();
                int size4 = sz9Var.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(s8dVar);
                    getMessagesController().o4(arrayList, false);
                    wi7.c0(this.currentAccount).s1(arrayList, null, false, true);
                }
                if (this.M) {
                    n0(s8dVar, true, null);
                    return;
                } else if (this.N) {
                    if (s8dVar.id != zhf.h(this.currentAccount).e()) {
                        this.O = true;
                        t1a.i(this.currentAccount).A(getParentActivity(), s8dVar);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", s8dVar.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new wu1(bundle), this.S);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (gg7.w1(this.currentAccount).B2()) {
                        rzg.b(this.currentAccount);
                        return;
                    }
                    kp7 kp7Var = new kp7(this, getParentActivity());
                    kp7Var.C0(str2, true);
                    kp7Var.show();
                    return;
                }
                return;
            } else if (E instanceof rv2) {
                rv2 rv2Var = (rv2) E;
                sk.u(this, rv2Var.i, rv2Var.j, (String) rv2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof vv2)) {
                ds4 ds4Var = this.s;
                if (ds4Var != null) {
                    ds4Var.performClick();
                }
            } else if (!bm6Var.i() && (view instanceof whf)) {
                t0((whf) view);
            } else if ((!this.I || i != 0) && S == 0) {
                if (this.J) {
                    if (Q == 0) {
                        if (gg7.w1(this.currentAccount).B2()) {
                            rzg.b(this.currentAccount);
                        } else {
                            presentFragment(new bw5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new la1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (gg7.w1(this.currentAccount).B2()) {
                            rzg.b(this.currentAccount);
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
                    if (gg7.w1(this.currentAccount).B2()) {
                        rzg.b(this.currentAccount);
                    } else {
                        presentFragment(new mg5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (gg7.w1(this.currentAccount).B2()) {
                        rzg.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences g1 = gg7.g1();
                    boolean z = n21.a;
                    presentFragment(new x8(0));
                    g1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof s8d) {
                    s8d s8dVar2 = (s8d) O;
                    if (this.M) {
                        n0(s8dVar2, true, null);
                    } else if (this.N) {
                        this.O = true;
                        t1a.i(this.currentAccount).A(getParentActivity(), s8dVar2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", s8dVar2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new wu1(bundle2), this.S);
                        }
                    }
                } else if (O instanceof rv2) {
                    ArrayList arrayList2 = ((rv2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = rf6.M0(2131748748, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = M0;
                        bfVar.V = rf6.M0(2131689472, null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), new y72(this, str, (byte) 11));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        showDialog(bfVar);
                    }
                }
            }
        }
    }

    public final void s0() {
        if (gg7.w1(this.currentAccount).B2()) {
            rzg.b(this.currentAccount);
        } else {
            new kp7(this, getParentActivity()).show();
        }
    }

    public final void t0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof whf;
        boolean z3 = true;
        bm6 bm6Var = this.d0;
        if (z2) {
            whf whfVar = (whf) viewGroup;
            long dialogId = whfVar.getDialogId();
            if (bm6Var.h(dialogId) >= 0) {
                bm6Var.l(dialogId);
                whfVar.c(false, true);
            } else if (whfVar.getCurrentObject() instanceof s8d) {
                bm6Var.k(dialogId, (s8d) whfVar.getCurrentObject());
                whfVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof f09) {
            f09 f09Var = (f09) viewGroup;
            long dialogId2 = f09Var.getDialogId();
            if (bm6Var.h(dialogId2) >= 0) {
                bm6Var.l(dialogId2);
                f09Var.u(false, true);
            } else if (f09Var.getUser() != null) {
                bm6Var.k(dialogId2, f09Var.getUser());
                f09Var.u(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.M()) {
            if (bm6Var.i()) {
                o0();
                return;
            }
        } else {
            if (z) {
                pm.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(bm6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        }
        this.simpleActionBar.Z(bm6Var.m(), z3);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        vz6 vz6Var = this.e;
        vz6Var.b = 1;
        vz6Var.d(0, 0, false, false);
    }

    @Override
    public final void K() {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void G0(float f, int i) {
    }
}
