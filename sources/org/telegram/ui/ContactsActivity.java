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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements kc4, uv7, cq6, dzf {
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
    public jw2 Y;
    public String Z;
    public final lc4 a;
    public ze a0;
    public hw2 b;
    public boolean b0;
    public zab c;
    public boolean c0;
    public kf9 d;
    public final xo6 d0;
    public m27 e;
    public tta e0;
    public tb6 f;
    public String f0;
    public boolean g0;
    public gw2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public tta n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public qu4 s;
    public boolean w;
    public pa1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new lc4(0, this, h63.h, 380L, 1.0f);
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
        this.d0 = new xo6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 23);
    }

    public static mta i0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final d75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            hw2 hw2Var = this.b;
            ArrayList arrayList = hw2Var.R;
            hw2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((o96) arrayList.get(i2)).setLetterProgress(f);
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
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.j6));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.u9));
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kf9 kf9Var;
        if (i == yv7.N) {
            hw2 hw2Var = this.b;
            if (hw2Var != null) {
                if (!this.r) {
                    hw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                of9 adapter = this.d.getAdapter();
                gw2 gw2Var = this.h;
                if (adapter == gw2Var) {
                    gw2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = gj7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (kf9Var = this.d) != null) {
                int childCount = kf9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof y5f) {
                        ((y5f) childAt).i(intValue);
                    }
                }
            }
            int i5 = gj7.A5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.j0) {
                this.j0 = true;
                o1 o1Var = this.k0;
                nm.r(o1Var);
                nm.i3(o1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = yv7.c0;
        int i7 = yv7.s;
        if (i == i6) {
            if (this.N && this.O) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                yv7.f(this.currentAccount).k(i7, new Object[0]);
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
        kf9 kf9Var = this.d;
        if (kf9Var != null && kf9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new eke(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        }
        arrayList.add(new eke(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f7));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g7));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h7));
        arrayList.add(new eke(this.d, 0, new Class[]{y5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        arrayList.add(new eke(this.d, 262148, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.i6));
        qu4 qu4Var = this.s;
        if (qu4Var != null) {
            arrayList.add(new eke(qu4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.J9));
            arrayList.add(new eke(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.K9));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && b6f.h(this.currentAccount).Y && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.b0) {
                showDialog(qk.v(parentActivity, new cw2(this, (byte) 1)).a);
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
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final d75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        zab zabVar = this.c;
        if (zabVar != null) {
            zabVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    public final void l0() {
        qu4 qu4Var = this.s;
        if (qu4Var != null) {
            qu4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void m0() {
        hw2 hw2Var;
        boolean z;
        qu4 qu4Var = this.s;
        if (qu4Var != null && (hw2Var = this.b) != null) {
            if (this.w && !this.H && !hw2Var.M) {
                z = true;
            } else {
                z = false;
            }
            qu4Var.e(z, true);
        }
    }

    public final void n0() {
        boolean z;
        int i;
        hw2 hw2Var = this.b;
        if (hw2Var != null && hw2Var.M) {
            z = true;
        } else {
            z = false;
        }
        if (this.q0 == z && this.r0) {
            return;
        }
        tta ttaVar = this.e0;
        if (z) {
            i = 2131745296;
        } else {
            i = 2131745374;
        }
        ttaVar.setSearchFieldHint(ki6.M0(i, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void o0(qzc qzcVar, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.W != null) {
            if (getParentActivity() != null) {
                if (qzcVar.bot) {
                    if (qzcVar.bot_nochats) {
                        try {
                            u41.b0(this).t(ki6.M0(2131753063, null), null).j();
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    } else if (this.U != 0) {
                        tub O0 = getMessagesController().O0(Long.valueOf(this.U));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = pe2.w(4, O0);
                        ze zeVar = alertDialog$Builder.a;
                        if (w) {
                            zeVar.V = ki6.M0(2131754454, null);
                            zeVar.X = ki6.M0(2131754453, null);
                            alertDialog$Builder.j(ki6.M0(2131754459, null), new e92(this, qzcVar, str));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        } else {
                            zeVar.X = ki6.M0(2131752509, null);
                            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        }
                        showDialog(zeVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131689472, null);
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M0;
                String b0 = ki6.b0(this.W, n6f.r(qzcVar));
                if (!qzcVar.bot && this.R) {
                    b0 = ss6.o(b0, "\n\n", ki6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    cke.X(editTextBoldCursor, aje.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(aje.R(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new defpackage.u(editTextBoldCursor, (byte) 19));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                zeVar2.X = b0;
                alertDialog$Builder2.j(ki6.M0(2131747396, null), new ew2(this, qzcVar, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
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
        jw2 jw2Var = this.Y;
        if (jw2Var != null) {
            jw2Var.b(qzcVar);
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
            mta mtaVar = this.simpleActionBar;
            if (mtaVar.Q) {
                if (z) {
                    mtaVar.y(true);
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
                    ze zeVar = qk.v(parentActivity, new cw2(this, (byte) 0)).a;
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
        yv7.f(this.currentAccount).b(this, yv7.N);
        yv7.f(this.currentAccount).b(this, 2);
        yv7.f(this.currentAccount).b(this, yv7.c0);
        yv7.f(this.currentAccount).b(this, yv7.s);
        this.g0 = b6f.h(this.currentAccount).Y;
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
            this.r = fna.H0;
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
        yv7.f(this.currentAccount).n(this, yv7.N);
        yv7.f(this.currentAccount).n(this, 2);
        yv7.f(this.currentAccount).n(this, yv7.c0);
        yv7.f(this.currentAccount).n(this, yv7.s);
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
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.y(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        hx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = gj7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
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
        hw2 hw2Var = this.b;
        if (hw2Var != null) {
            hw2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                kf9 kf9Var = this.d;
                if (kf9Var != null) {
                    kf9Var.F1();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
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
            xo6 xo6Var = this.d0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof y5f) {
                    y5f y5fVar = (y5f) childAt;
                    if (xo6Var.h(y5fVar.getDialogId()) >= 0) {
                        y5fVar.c(false, true);
                    }
                } else if (childAt instanceof t39) {
                    t39 t39Var = (t39) childAt;
                    if (xo6Var.h(t39Var.getDialogId()) >= 0) {
                        t39Var.v(false, true);
                    }
                }
                i++;
            } else {
                xo6Var.b();
                return;
            }
        }
    }

    public final void q0(int i) {
        boolean z;
        gj7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        yv7.f(this.currentAccount).k(yv7.Y5, new Object[0]);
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
    public final void r(g0g g0gVar) {
        this.p0 = g0gVar.a.f(8).d;
        k0();
    }

    public final void r0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", hx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void s0(View view, int i, int i2) {
        String str;
        of9 adapter = this.d.getAdapter();
        gw2 gw2Var = this.h;
        xo6 xo6Var = this.d0;
        if (adapter == gw2Var) {
            gw2Var.getClass();
            Object E = this.h.E(i2);
            if (!xo6Var.i() && (view instanceof t39)) {
                t39 t39Var = (t39) view;
                if (t39Var.getUser() != null && t39Var.getUser().contact) {
                    u0(t39Var);
                    return;
                }
                return;
            } else if (E instanceof qzc) {
                qzc qzcVar = (qzc) E;
                gw2 gw2Var2 = this.h;
                int size = gw2Var2.d.size();
                int size2 = gw2Var2.L.size();
                v3a v3aVar = gw2Var2.f;
                int size3 = v3aVar.e.size();
                int size4 = v3aVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(qzcVar);
                    getMessagesController().q4(arrayList, false);
                    xl7.b0(this.currentAccount).r1(arrayList, null, false, true);
                }
                if (this.M) {
                    o0(qzcVar, true, null);
                    return;
                } else if (this.N) {
                    if (qzcVar.id != b6f.h(this.currentAccount).e()) {
                        this.O = true;
                        y5a.i(this.currentAccount).A(getParentActivity(), qzcVar);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", qzcVar.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new yv1(bundle), this.S);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (gj7.w1(this.currentAccount).B2()) {
                        jog.b(this.currentAccount);
                        return;
                    }
                    ls7 ls7Var = new ls7(this, getParentActivity());
                    ls7Var.D0(str2, true);
                    ls7Var.show();
                    return;
                }
                return;
            } else if (E instanceof ex2) {
                ex2 ex2Var = (ex2) E;
                qk.u(this, ex2Var.i, ex2Var.j, (String) ex2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof ix2)) {
                qu4 qu4Var = this.s;
                if (qu4Var != null) {
                    qu4Var.performClick();
                }
            } else if (!xo6Var.i() && (view instanceof y5f)) {
                u0((y5f) view);
            } else if ((!this.I || i != 0) && S == 0) {
                if (this.J) {
                    if (Q == 0) {
                        if (gj7.w1(this.currentAccount).B2()) {
                            jog.b(this.currentAccount);
                        } else {
                            presentFragment(new kz5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new za1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (gj7.w1(this.currentAccount).B2()) {
                            jog.b(this.currentAccount);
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
                    if (gj7.w1(this.currentAccount).B2()) {
                        jog.b(this.currentAccount);
                    } else {
                        presentFragment(new jj5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (gj7.w1(this.currentAccount).B2()) {
                        jog.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences g1 = gj7.g1();
                    boolean z = y21.a;
                    presentFragment(new v8(0));
                    g1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof qzc) {
                    qzc qzcVar2 = (qzc) O;
                    if (this.M) {
                        o0(qzcVar2, true, null);
                    } else if (this.N) {
                        this.O = true;
                        y5a.i(this.currentAccount).A(getParentActivity(), qzcVar2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", qzcVar2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new yv1(bundle2), this.S);
                        }
                    }
                } else if (O instanceof ex2) {
                    ArrayList arrayList2 = ((ex2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ki6.M0(2131748748, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        zeVar.V = ki6.M0(2131689472, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), new e92(this, str, (byte) 11));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        showDialog(zeVar);
                    }
                }
            }
        }
    }

    public final void t0() {
        if (gj7.w1(this.currentAccount).B2()) {
            jog.b(this.currentAccount);
        } else {
            new ls7(this, getParentActivity()).show();
        }
    }

    public final void u0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof y5f;
        boolean z3 = true;
        xo6 xo6Var = this.d0;
        if (z2) {
            y5f y5fVar = (y5f) viewGroup;
            long dialogId = y5fVar.getDialogId();
            if (xo6Var.h(dialogId) >= 0) {
                xo6Var.l(dialogId);
                y5fVar.c(false, true);
            } else if (y5fVar.getCurrentObject() instanceof qzc) {
                xo6Var.k(dialogId, (qzc) y5fVar.getCurrentObject());
                y5fVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof t39) {
            t39 t39Var = (t39) viewGroup;
            long dialogId2 = t39Var.getDialogId();
            if (xo6Var.h(dialogId2) >= 0) {
                xo6Var.l(dialogId2);
                t39Var.v(false, true);
            } else if (t39Var.getUser() != null) {
                xo6Var.k(dialogId2, t39Var.getUser());
                t39Var.v(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.N()) {
            if (xo6Var.i()) {
                p0();
                return;
            }
        } else {
            if (z) {
                nm.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(xo6Var.m(), false);
                this.simpleActionBar.h0();
            }
            z3 = false;
        }
        this.simpleActionBar.Z(xo6Var.m(), z3);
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
        m27 m27Var = this.e;
        m27Var.b = 1;
        m27Var.d(0, 0, false, false);
    }

    @Override
    public final void L() {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void a0(float f, int i) {
    }
}
