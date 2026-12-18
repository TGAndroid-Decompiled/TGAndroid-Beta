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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements df4, r18, hv6, zmd {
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
    public hy2 Y;
    public String Z;
    public final ef4 a;
    public ee a0;
    public ey2 b;
    public boolean b0;
    public rkb c;
    public boolean c0;
    public bn9 d;
    public final cu6 d0;
    public f87 e;
    public g3b e0;
    public ug6 f;
    public String f0;
    public boolean g0;
    public dy2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public g3b n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public sx4 s;
    public boolean w;
    public bb1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ef4(0, this, i83.h, 380L, 1.0f);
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
        this.d0 = new cu6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 21);
    }

    public static z2b h0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final ca5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            ey2 ey2Var = this.b;
            ArrayList arrayList = ey2Var.R;
            ey2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((pe6) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.j6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.u9));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        bn9 bn9Var = this.d;
        if (bn9Var != null && bn9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bn9 bn9Var;
        if (i == v18.N) {
            ey2 ey2Var = this.b;
            if (ey2Var != null) {
                if (!this.r) {
                    ey2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                gn9 adapter = this.d.getAdapter();
                dy2 dy2Var = this.h;
                if (adapter == dy2Var) {
                    dy2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ep7.z5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (bn9Var = this.d) != null) {
                int childCount = bn9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof wtc) {
                        ((wtc) childAt).i(intValue);
                    }
                }
            }
            int i5 = ep7.z5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.j0) {
                this.j0 = true;
                o1 o1Var = this.k0;
                cm.r(o1Var);
                cm.g3(o1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = v18.c0;
        int i7 = v18.s;
        if (i == i6) {
            if (this.N && this.O) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                v18.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new zw1(bundle), false);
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
    public final bn9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        id2 id2Var = new id2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new o7c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        }
        arrayList.add(new o7c(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f7));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g7));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h7));
        arrayList.add(new o7c(this.d, 0, new Class[]{wtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, id2Var, j6c.h6));
        arrayList.add(new o7c(this.d, 262148, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.i6));
        sx4 sx4Var = this.s;
        if (sx4Var != null) {
            arrayList.add(new o7c(sx4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.J9));
            arrayList.add(new o7c(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.K9));
        }
        return arrayList;
    }

    public final void i0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && ztc.h(this.currentAccount).Y && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.b0) {
                showDialog(ek.v(parentActivity, new zx2(this, (byte) 1)).a);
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
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        rkb rkbVar = this.c;
        if (rkbVar != null) {
            rkbVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    @Override
    public final ca5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        sx4 sx4Var = this.s;
        if (sx4Var != null) {
            sx4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void l0() {
        ey2 ey2Var;
        boolean z;
        sx4 sx4Var = this.s;
        if (sx4Var != null && (ey2Var = this.b) != null) {
            if (this.w && !this.H && !ey2Var.M) {
                z = true;
            } else {
                z = false;
            }
            sx4Var.e(z, true);
        }
    }

    public final void m0() {
        boolean z;
        int i;
        ey2 ey2Var = this.b;
        if (ey2Var != null && ey2Var.M) {
            z = true;
        } else {
            z = false;
        }
        if (this.q0 == z && this.r0) {
            return;
        }
        g3b g3bVar = this.e0;
        if (z) {
            i = 2131745338;
        } else {
            i = 2131745416;
        }
        g3bVar.setSearchFieldHint(on6.M0(i, null));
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
                            d51.b0(this).t(on6.M0(2131753095, null), null).j();
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    } else if (this.U != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.U));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = dg2.w(4, M0);
                        ee eeVar = alertDialog$Builder.a;
                        if (w) {
                            eeVar.V = on6.M0(2131754454, null);
                            eeVar.X = on6.M0(2131754453, null);
                            alertDialog$Builder.j(on6.M0(2131754459, null), new oa2(this, user, str));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        } else {
                            eeVar.X = on6.M0(2131752541, null);
                            alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        }
                        showDialog(eeVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = on6.M0(2131689472, null);
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = M02;
                String b0 = on6.b0(this.W, muc.r(user));
                if (!user.bot && this.R) {
                    b0 = ny6.m(b0, "\n\n", on6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    m7c.X(editTextBoldCursor, j6c.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(j6c.Q(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new gy2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                eeVar2.X = b0;
                alertDialog$Builder2.j(on6.M0(2131747437, null), new by2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                showDialog(eeVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = cm.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = cm.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        hy2 hy2Var = this.Y;
        if (hy2Var != null) {
            hy2Var.b(user);
            if (this.T) {
                this.Y = null;
            }
        }
        if (this.S) {
            finishFragment();
        }
    }

    public final void o0() {
        this.simpleActionBar.J();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            cu6 cu6Var = this.d0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof wtc) {
                    wtc wtcVar = (wtc) childAt;
                    if (cu6Var.h(wtcVar.getDialogId()) >= 0) {
                        wtcVar.c(false, true);
                    }
                } else if (childAt instanceof cb9) {
                    cb9 cb9Var = (cb9) childAt;
                    if (cu6Var.h(cb9Var.getDialogId()) >= 0) {
                        cb9Var.w(false, true);
                    }
                }
                i++;
            } else {
                cu6Var.b();
                return;
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.K()) {
            if (z) {
                o0();
                return false;
            }
        } else {
            z2b z2bVar = this.simpleActionBar;
            if (z2bVar.Q) {
                if (z) {
                    z2bVar.w(true);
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
                    ee eeVar = ek.v(parentActivity, new zx2(this, (byte) 0)).a;
                    this.a0 = eeVar;
                    showDialog(eeVar);
                    return;
                }
                i0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        ee eeVar = this.a0;
        if (eeVar != null && dialog == eeVar && getParentActivity() != null && this.b0) {
            i0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        v18.f(this.currentAccount).b(this, v18.N);
        v18.f(this.currentAccount).b(this, 2);
        v18.f(this.currentAccount).b(this, v18.c0);
        v18.f(this.currentAccount).b(this, v18.s);
        this.g0 = ztc.h(this.currentAccount).Y;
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
            this.r = hwa.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.K) {
            i = cm.M(72.0f);
        } else {
            i = 0;
        }
        this.l0 = i;
        if (this.K) {
            i2 = cm.M(64.0f);
        }
        this.m0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.N);
        v18.f(this.currentAccount).n(this, 2);
        v18.f(this.currentAccount).n(this, v18.c0);
        v18.f(this.currentAccount).n(this, v18.s);
        this.Y = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        zh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        k0();
        j0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.w(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        gz2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = ep7.f1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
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
        ey2 ey2Var = this.b;
        if (ey2Var != null) {
            ey2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                bn9 bn9Var = this.d;
                if (bn9Var != null) {
                    bn9Var.E1();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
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
        ep7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        v18.f(this.currentAccount).k(v18.U5, new Object[0]);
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
    public final void q(cod codVar) {
        this.p0 = codVar.a.f(8).d;
        j0();
    }

    public final void q0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", gz2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void r0(View view, int i, int i2) {
        String str;
        gn9 adapter = this.d.getAdapter();
        dy2 dy2Var = this.h;
        cu6 cu6Var = this.d0;
        if (adapter == dy2Var) {
            dy2Var.getClass();
            Object E = this.h.E(i2);
            if (!cu6Var.i() && (view instanceof cb9)) {
                cb9 cb9Var = (cb9) view;
                if (cb9Var.getUser() != null && cb9Var.getUser().contact) {
                    t0(cb9Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                dy2 dy2Var2 = this.h;
                int size = dy2Var2.d.size();
                int size2 = dy2Var2.L.size();
                ica icaVar = dy2Var2.f;
                int size3 = icaVar.e.size();
                int size4 = icaVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().k4(arrayList, false);
                    sr7.a0(this.currentAccount).q1(arrayList, null, false, true);
                }
                if (this.M) {
                    n0(user, true, null);
                    return;
                } else if (this.N) {
                    if (user.id != ztc.h(this.currentAccount).e()) {
                        this.O = true;
                        lea.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new zw1(bundle), this.S);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (ep7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    jy7 jy7Var = new jy7(this, getParentActivity());
                    jy7Var.C0(str2, true);
                    jy7Var.show();
                    return;
                }
                return;
            } else if (E instanceof dz2) {
                dz2 dz2Var = (dz2) E;
                ek.u(this, dz2Var.i, dz2Var.j, (String) dz2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof hz2)) {
                sx4 sx4Var = this.s;
                if (sx4Var != null) {
                    sx4Var.performClick();
                }
            } else if (!cu6Var.i() && (view instanceof wtc)) {
                t0((wtc) view);
            } else if ((!this.I || i != 0) && S == 0) {
                if (this.J) {
                    if (Q == 0) {
                        if (ep7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new y36());
                        }
                    } else if (Q == 1) {
                        presentFragment(new nb1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (ep7.s1(this.currentAccount).x2()) {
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
                    if (ep7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new xn5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (ep7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = ep7.e1();
                    boolean z = g31.a;
                    presentFragment(new x8(0));
                    e1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) O;
                    if (this.M) {
                        n0(user2, true, null);
                    } else if (this.N) {
                        this.O = true;
                        lea.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new zw1(bundle2), this.S);
                        }
                    }
                } else if (O instanceof dz2) {
                    ArrayList arrayList2 = ((dz2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = on6.M0(2131748791, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.X = M0;
                        eeVar.V = on6.M0(2131689472, null);
                        alertDialog$Builder.j(on6.M0(2131747437, null), new oa2(this, str, (byte) 11));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        showDialog(eeVar);
                    }
                }
            }
        }
    }

    public final void s0() {
        if (ep7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new jy7(this, getParentActivity()).show();
        }
    }

    public final void t0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof wtc;
        boolean z3 = true;
        cu6 cu6Var = this.d0;
        if (z2) {
            wtc wtcVar = (wtc) viewGroup;
            long dialogId = wtcVar.getDialogId();
            if (cu6Var.h(dialogId) >= 0) {
                cu6Var.l(dialogId);
                wtcVar.c(false, true);
            } else if (wtcVar.getCurrentObject() instanceof TLRPC.User) {
                cu6Var.k(dialogId, (TLRPC.User) wtcVar.getCurrentObject());
                wtcVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof cb9) {
            cb9 cb9Var = (cb9) viewGroup;
            long dialogId2 = cb9Var.getDialogId();
            if (cu6Var.h(dialogId2) >= 0) {
                cu6Var.l(dialogId2);
                cb9Var.w(false, true);
            } else if (cb9Var.getUser() != null) {
                cu6Var.k(dialogId2, cb9Var.getUser());
                cb9Var.w(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.K()) {
            if (cu6Var.i()) {
                o0();
                return;
            }
        } else {
            if (z) {
                cm.w1(this.fragmentView.findFocus());
                this.simpleActionBar.X(cu6Var.m(), false);
                this.simpleActionBar.e0();
            }
            z3 = false;
        }
        this.simpleActionBar.X(cu6Var.m(), z3);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void x() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        f87 f87Var = this.e;
        f87Var.b = 1;
        f87Var.d(0, 0, false, false);
    }

    @Override
    public final void J() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
