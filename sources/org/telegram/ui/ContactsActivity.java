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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements ag4, a38, kw6, t8f {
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
    public cz2 Y;
    public String Z;
    public final bg4 a;
    public df a0;
    public zy2 b;
    public boolean b0;
    public hmb c;
    public boolean c0;
    public oo9 d;
    public final fv6 d0;
    public j97 e;
    public u4b e0;
    public xh6 f;
    public String f0;
    public boolean g0;
    public yy2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public u4b n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public qy4 s;
    public boolean w;
    public ub1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new bg4(0, this, d93.h, 380L, 1.0f);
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
        this.d0 = new fv6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 21);
    }

    public static n4b i0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final fb5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            zy2 zy2Var = this.b;
            ArrayList arrayList = zy2Var.R;
            zy2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((qf6) arrayList.get(i2)).setLetterProgress(f);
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
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.j6));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.t9));
        hashSet.add(Integer.valueOf(ord.u9));
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final android.view.View createView(android.content.Context r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        oo9 oo9Var = this.d;
        if (oo9Var != null && oo9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oo9 oo9Var;
        if (i == e38.N) {
            zy2 zy2Var = this.b;
            if (zy2Var != null) {
                if (!this.r) {
                    zy2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                to9 adapter = this.d.getAdapter();
                yy2 yy2Var = this.h;
                if (adapter == yy2Var) {
                    yy2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kq7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (oo9Var = this.d) != null) {
                int childCount = oo9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof jfe) {
                        ((jfe) childAt).i(intValue);
                    }
                }
            }
            int i5 = kq7.A5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.j0) {
                this.j0 = true;
                o1 o1Var = this.k0;
                an.r(o1Var);
                an.i3(o1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = e38.c0;
        int i7 = e38.s;
        if (i == i6) {
            if (this.N && this.O) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                e38.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new rx1(bundle), false);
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
    public final oo9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new ssd(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        }
        arrayList.add(new ssd(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        arrayList.add(new ssd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f7));
        arrayList.add(new ssd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.g7));
        arrayList.add(new ssd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.h7));
        arrayList.add(new ssd(this.d, 0, new Class[]{jfe.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
        arrayList.add(new ssd(this.d, 262148, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.i6));
        qy4 qy4Var = this.s;
        if (qy4Var != null) {
            arrayList.add(new ssd(qy4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.J9));
            arrayList.add(new ssd(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.K9));
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && mfe.h(this.currentAccount).Y && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.b0) {
                showDialog(dl.v(parentActivity, new uy2(this, (byte) 1)).a);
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
                mk4.g(e, true);
            }
        }
    }

    @Override
    public final fb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        hmb hmbVar = this.c;
        if (hmbVar != null) {
            hmbVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    public final void l0() {
        qy4 qy4Var = this.s;
        if (qy4Var != null) {
            qy4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void m0() {
        zy2 zy2Var;
        boolean z;
        qy4 qy4Var = this.s;
        if (qy4Var != null && (zy2Var = this.b) != null) {
            if (this.w && !this.H && !zy2Var.M) {
                z = true;
            } else {
                z = false;
            }
            qy4Var.e(z, true);
        }
    }

    public final void n0() {
        boolean z;
        int i;
        zy2 zy2Var = this.b;
        if (zy2Var != null && zy2Var.M) {
            z = true;
        } else {
            z = false;
        }
        if (this.q0 == z && this.r0) {
            return;
        }
        u4b u4bVar = this.e0;
        if (z) {
            i = 2131745296;
        } else {
            i = 2131745374;
        }
        u4bVar.setSearchFieldHint(qo6.M0(i, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void o0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.W != null) {
            if (getParentActivity() != null) {
                if (user.bot) {
                    if (user.bot_nochats) {
                        try {
                            x51.b0(this).t(qo6.M0(2131753063, null), null).j();
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    } else if (this.U != 0) {
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.U));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = yg2.w(4, O0);
                        df dfVar = alertDialog$Builder.a;
                        if (w) {
                            dfVar.V = qo6.M0(2131754454, null);
                            dfVar.X = qo6.M0(2131754453, null);
                            alertDialog$Builder.j(qo6.M0(2131754459, null), new eb2(this, user, str));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        } else {
                            dfVar.X = qo6.M0(2131752509, null);
                            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        }
                        showDialog(dfVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131689472, null);
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = M0;
                String b0 = qo6.b0(this.W, zfe.r(user));
                if (!user.bot && this.R) {
                    b0 = qz6.n(b0, "\n\n", qo6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    qsd.X(editTextBoldCursor, ord.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(ord.R(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new bz2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                dfVar2.X = b0;
                alertDialog$Builder2.j(qo6.M0(2131747396, null), new wy2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                showDialog(dfVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = an.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = an.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        cz2 cz2Var = this.Y;
        if (cz2Var != null) {
            cz2Var.b(user);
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
        if (this.simpleActionBar.M()) {
            if (z) {
                p0();
                return false;
            }
        } else {
            n4b n4bVar = this.simpleActionBar;
            if (n4bVar.Q) {
                if (z) {
                    n4bVar.y(true);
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
                    df dfVar = dl.v(parentActivity, new uy2(this, (byte) 0)).a;
                    this.a0 = dfVar;
                    showDialog(dfVar);
                    return;
                }
                j0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        df dfVar = this.a0;
        if (dfVar != null && dialog == dfVar && getParentActivity() != null && this.b0) {
            j0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        e38.f(this.currentAccount).b(this, e38.N);
        e38.f(this.currentAccount).b(this, 2);
        e38.f(this.currentAccount).b(this, e38.c0);
        e38.f(this.currentAccount).b(this, e38.s);
        this.g0 = mfe.h(this.currentAccount).Y;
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
            this.r = pxa.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.K) {
            i = an.M(72.0f);
        } else {
            i = 0;
        }
        this.l0 = i;
        if (this.K) {
            i2 = an.M(64.0f);
        }
        this.m0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.N);
        e38.f(this.currentAccount).n(this, 2);
        e38.f(this.currentAccount).n(this, e38.c0);
        e38.f(this.currentAccount).n(this, e38.s);
        this.Y = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        wi0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        l0();
        k0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.y(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        b03.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = kq7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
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
        zy2 zy2Var = this.b;
        if (zy2Var != null) {
            zy2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                oo9 oo9Var = this.d;
                if (oo9Var != null) {
                    oo9Var.F1();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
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
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            fv6 fv6Var = this.d0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof jfe) {
                    jfe jfeVar = (jfe) childAt;
                    if (fv6Var.h(jfeVar.getDialogId()) >= 0) {
                        jfeVar.c(false, true);
                    }
                } else if (childAt instanceof pc9) {
                    pc9 pc9Var = (pc9) childAt;
                    if (fv6Var.h(pc9Var.getDialogId()) >= 0) {
                        pc9Var.s(false, true);
                    }
                }
                i++;
            } else {
                fv6Var.b();
                return;
            }
        }
    }

    @Override
    public final void q(w9f w9fVar) {
        this.p0 = w9fVar.a.f(8).d;
        k0();
    }

    public final void q0(int i) {
        boolean z;
        kq7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        e38.f(this.currentAccount).k(e38.Y5, new Object[0]);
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

    public final void r0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", b03.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void s0(View view, int i, int i2) {
        String str;
        to9 adapter = this.d.getAdapter();
        yy2 yy2Var = this.h;
        fv6 fv6Var = this.d0;
        if (adapter == yy2Var) {
            yy2Var.getClass();
            Object E = this.h.E(i2);
            if (!fv6Var.i() && (view instanceof pc9)) {
                pc9 pc9Var = (pc9) view;
                if (pc9Var.getUser() != null && pc9Var.getUser().contact) {
                    u0(pc9Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                yy2 yy2Var2 = this.h;
                int size = yy2Var2.d.size();
                int size2 = yy2Var2.L.size();
                oda odaVar = yy2Var2.f;
                int size3 = odaVar.e.size();
                int size4 = odaVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().q4(arrayList, false);
                    at7.b0(this.currentAccount).r1(arrayList, null, false, true);
                }
                if (this.M) {
                    o0(user, true, null);
                    return;
                } else if (this.N) {
                    if (user.id != mfe.h(this.currentAccount).e()) {
                        this.O = true;
                        tfa.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new rx1(bundle), this.S);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (kq7.w1(this.currentAccount).B2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    rz7 rz7Var = new rz7(this, getParentActivity());
                    rz7Var.D0(str2, true);
                    rz7Var.show();
                    return;
                }
                return;
            } else if (E instanceof yz2) {
                yz2 yz2Var = (yz2) E;
                dl.u(this, yz2Var.i, yz2Var.j, (String) yz2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof c03)) {
                qy4 qy4Var = this.s;
                if (qy4Var != null) {
                    qy4Var.performClick();
                }
            } else if (!fv6Var.i() && (view instanceof jfe)) {
                u0((jfe) view);
            } else if ((!this.I || i != 0) && S == 0) {
                if (this.J) {
                    if (Q == 0) {
                        if (kq7.w1(this.currentAccount).B2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new y46());
                        }
                    } else if (Q == 1) {
                        presentFragment(new gc1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (kq7.w1(this.currentAccount).B2()) {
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
                    if (kq7.w1(this.currentAccount).B2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new vo5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (kq7.w1(this.currentAccount).B2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences g1 = kq7.g1();
                    boolean z = a41.a;
                    presentFragment(new x8(0));
                    g1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) O;
                    if (this.M) {
                        o0(user2, true, null);
                    } else if (this.N) {
                        this.O = true;
                        tfa.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new rx1(bundle2), this.S);
                        }
                    }
                } else if (O instanceof yz2) {
                    ArrayList arrayList2 = ((yz2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = qo6.M0(2131748748, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.X = M0;
                        dfVar.V = qo6.M0(2131689472, null);
                        alertDialog$Builder.j(qo6.M0(2131747396, null), new eb2(this, str, (byte) 11));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        showDialog(dfVar);
                    }
                }
            }
        }
    }

    public final void t0() {
        if (kq7.w1(this.currentAccount).B2()) {
            i5.b(this.currentAccount);
        } else {
            new rz7(this, getParentActivity()).show();
        }
    }

    public final void u0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof jfe;
        boolean z3 = true;
        fv6 fv6Var = this.d0;
        if (z2) {
            jfe jfeVar = (jfe) viewGroup;
            long dialogId = jfeVar.getDialogId();
            if (fv6Var.h(dialogId) >= 0) {
                fv6Var.l(dialogId);
                jfeVar.c(false, true);
            } else if (jfeVar.getCurrentObject() instanceof TLRPC.User) {
                fv6Var.k(dialogId, (TLRPC.User) jfeVar.getCurrentObject());
                jfeVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof pc9) {
            pc9 pc9Var = (pc9) viewGroup;
            long dialogId2 = pc9Var.getDialogId();
            if (fv6Var.h(dialogId2) >= 0) {
                fv6Var.l(dialogId2);
                pc9Var.s(false, true);
            } else if (pc9Var.getUser() != null) {
                fv6Var.k(dialogId2, pc9Var.getUser());
                pc9Var.s(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.M()) {
            if (fv6Var.i()) {
                p0();
                return;
            }
        } else {
            if (z) {
                an.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(fv6Var.m(), false);
                this.simpleActionBar.h0();
            }
            z3 = false;
        }
        this.simpleActionBar.Z(fv6Var.m(), z3);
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
        j97 j97Var = this.e;
        j97Var.b = 1;
        j97Var.d(0, 0, false, false);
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
    public final void e0(float f, int i) {
    }
}
