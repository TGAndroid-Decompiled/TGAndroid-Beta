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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements qb4, ov7, yp6, mcd {
    public boolean E;
    public boolean F;
    public boolean G;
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
    public long R;
    public long S;
    public String T;
    public boolean U;
    public dx2 V;
    public String W;
    public de X;
    public boolean Y;
    public boolean Z;
    public final rb4 a;
    public final uo6 a0;
    public ax2 b;
    public jva b0;
    public xcb c;
    public String c0;
    public eg9 d;
    public boolean d0;
    public l27 e;
    public long e0;
    public ob6 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public zw2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public jva n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public wt4 s;
    public boolean w;
    public ka1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new rb4(0, this, f73.h, 380L, 1.0f);
        this.phonebookRow = 0;
        this.w = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.T = null;
        this.U = true;
        this.Y = true;
        this.a0 = new uo6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    public static cva b0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final n55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        eg9 eg9Var = this.d;
        if (eg9Var != null && eg9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.T8));
        hashSet.add(Integer.valueOf(eyb.R8));
        hashSet.add(Integer.valueOf(eyb.j6));
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.t9));
        hashSet.add(Integer.valueOf(eyb.u9));
        hashSet.add(Integer.valueOf(eyb.Y6));
        hashSet.add(Integer.valueOf(eyb.Z6));
        hashSet.add(Integer.valueOf(eyb.g6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    public final void c0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && glc.h(this.currentAccount).V && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.Y) {
                showDialog(dk.v(parentActivity, new uw2(this, (byte) 1)).a);
                return;
            }
            this.e0 = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.READ_CONTACTS");
            arrayList.add("android.permission.WRITE_CONTACTS");
            arrayList.add("android.permission.GET_ACCOUNTS");
            try {
                parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        xcb xcbVar = this.c;
        if (xcbVar != null) {
            xcbVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        eg9 eg9Var;
        if (i == sv7.N) {
            ax2 ax2Var = this.b;
            if (ax2Var != null) {
                if (!this.r) {
                    ax2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                jg9 adapter = this.d.getAdapter();
                zw2 zw2Var = this.h;
                if (adapter == zw2Var) {
                    zw2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = mj7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (eg9Var = this.d) != null) {
                int childCount = eg9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof clc) {
                        ((clc) childAt).i(intValue);
                    }
                }
            }
            int i5 = mj7.w5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.g0) {
                this.g0 = true;
                p1 p1Var = this.h0;
                bm.r(p1Var);
                bm.g3(p1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = sv7.c0;
        int i7 = sv7.s;
        if (i == i6) {
            if (this.K && this.L) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                sv7.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new gw1(bundle), false);
            }
        } else if (i == i7 && !this.L) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        wt4 wt4Var = this.s;
        if (wt4Var != null) {
            wt4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    public final void f0() {
        ax2 ax2Var;
        boolean z;
        wt4 wt4Var = this.s;
        if (wt4Var != null && (ax2Var = this.b) != null) {
            if (this.w && !this.E && !ax2Var.J) {
                z = true;
            } else {
                z = false;
            }
            wt4Var.e(z, true);
        }
    }

    public final void g0() {
        boolean z;
        int i;
        ax2 ax2Var = this.b;
        if (ax2Var != null && ax2Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.n0 == z && this.o0) {
            return;
        }
        jva jvaVar = this.b0;
        if (z) {
            i = 2131745374;
        } else {
            i = 2131745452;
        }
        jvaVar.setSearchFieldHint(ii6.M0(i, null));
        this.n0 = z;
        this.o0 = true;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new izb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        }
        arrayList.add(new izb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.m8));
        arrayList.add(new izb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.f7));
        arrayList.add(new izb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.g7));
        arrayList.add(new izb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.h7));
        arrayList.add(new izb(this.d, 0, new Class[]{clc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, eyb.h6));
        arrayList.add(new izb(this.d, 262148, new Class[]{yub.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, eyb.i6));
        wt4 wt4Var = this.s;
        if (wt4Var != null) {
            arrayList.add(new izb(wt4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.J9));
            arrayList.add(new izb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.K9));
        }
        return arrayList;
    }

    public final void h0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.T != null) {
            if (getParentActivity() != null) {
                if (user.bot) {
                    if (user.bot_nochats) {
                        try {
                            m41.b0(this).t(ii6.M0(2131753095, null), null).j();
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    } else if (this.R != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = bf2.w(4, M0);
                        de deVar = alertDialog$Builder.a;
                        if (w) {
                            deVar.S = ii6.M0(2131754454, null);
                            deVar.U = ii6.M0(2131754453, null);
                            alertDialog$Builder.j(ii6.M0(2131754459, null), new l92(this, user, str));
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        } else {
                            deVar.U = ii6.M0(2131752541, null);
                            alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                        }
                        showDialog(deVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ii6.M0(2131689472, null);
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                String b0 = ii6.b0(this.T, tlc.r(user));
                if (!user.bot && this.O) {
                    b0 = jo4.x(b0, "\n\n", ii6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    gzb.X(editTextBoldCursor, eyb.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(eyb.Q(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new cx2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                deVar2.U = b0;
                alertDialog$Builder2.j(ii6.M0(2131747473, null), new ww2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                showDialog(deVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = bm.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = bm.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        dx2 dx2Var = this.V;
        if (dx2Var != null) {
            dx2Var.b(user);
            if (this.Q) {
                this.V = null;
            }
        }
        if (this.P) {
            finishFragment();
        }
    }

    public final void i0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            uo6 uo6Var = this.a0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof clc) {
                    clc clcVar = (clc) childAt;
                    if (uo6Var.h(clcVar.getDialogId()) >= 0) {
                        clcVar.c(false, true);
                    }
                } else if (childAt instanceof h49) {
                    h49 h49Var = (h49) childAt;
                    if (uo6Var.h(h49Var.getDialogId()) >= 0) {
                        h49Var.y(false, true);
                    }
                }
                i++;
            } else {
                uo6Var.b();
                return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final n55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(int i) {
        boolean z;
        mj7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        sv7.f(this.currentAccount).k(sv7.U5, new Object[0]);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.Y = z;
        if (i == 0) {
            return;
        }
        c0(false);
    }

    public final void k0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", by2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void l0(View view, int i, int i2) {
        String str;
        jg9 adapter = this.d.getAdapter();
        zw2 zw2Var = this.h;
        uo6 uo6Var = this.a0;
        if (adapter == zw2Var) {
            zw2Var.getClass();
            Object E = this.h.E(i2);
            if (!uo6Var.i() && (view instanceof h49)) {
                h49 h49Var = (h49) view;
                if (h49Var.getUser() != null && h49Var.getUser().contact) {
                    n0(h49Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                zw2 zw2Var2 = this.h;
                int size = zw2Var2.d.size();
                int size2 = zw2Var2.I.size();
                q4a q4aVar = zw2Var2.f;
                int size3 = q4aVar.e.size();
                int size4 = q4aVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().k4(arrayList, false);
                    am7.a0(this.currentAccount).q1(arrayList, null, false, true);
                }
                if (this.J) {
                    h0(user, true, null);
                    return;
                } else if (this.K) {
                    if (user.id != glc.h(this.currentAccount).e()) {
                        this.L = true;
                        t6a.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new gw1(bundle), this.P);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (mj7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    fs7 fs7Var = new fs7(this, getParentActivity());
                    fs7Var.C0(str2, true);
                    fs7Var.show();
                    return;
                }
                return;
            } else if (E instanceof yx2) {
                yx2 yx2Var = (yx2) E;
                dk.u(this, yx2Var.i, yx2Var.j, (String) yx2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof cy2)) {
                wt4 wt4Var = this.s;
                if (wt4Var != null) {
                    wt4Var.performClick();
                }
            } else if (!uo6Var.i() && (view instanceof clc)) {
                n0((clc) view);
            } else if ((!this.F || i != 0) && S == 0) {
                if (this.G) {
                    if (Q == 0) {
                        if (mj7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new ty5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new wa1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (mj7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                            return;
                        }
                        long j = this.S;
                        if (j == 0) {
                            j = this.R;
                        }
                        ?? eVar = new org.telegram.ui.ActionBar.e(null);
                        eVar.d = j;
                        presentFragment((org.telegram.ui.ActionBar.e) eVar);
                    }
                } else if (Q == 0) {
                    if (mj7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new cj5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (mj7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = mj7.e1();
                    boolean z = o21.a;
                    presentFragment(new x8(0));
                    e1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) O;
                    if (this.J) {
                        h0(user2, true, null);
                    } else if (this.K) {
                        this.L = true;
                        t6a.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new gw1(bundle2), this.P);
                        }
                    }
                } else if (O instanceof yx2) {
                    ArrayList arrayList2 = ((yx2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ii6.M0(2131748827, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        deVar.S = ii6.M0(2131689472, null);
                        alertDialog$Builder.j(ii6.M0(2131747473, null), new l92(this, str, (byte) 11));
                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        showDialog(deVar);
                    }
                }
            }
        }
    }

    public final void m0() {
        if (mj7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new fs7(this, getParentActivity()).show();
        }
    }

    public final void n0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof clc;
        boolean z3 = true;
        uo6 uo6Var = this.a0;
        if (z2) {
            clc clcVar = (clc) viewGroup;
            long dialogId = clcVar.getDialogId();
            if (uo6Var.h(dialogId) >= 0) {
                uo6Var.l(dialogId);
                clcVar.c(false, true);
            } else if (clcVar.getCurrentObject() instanceof TLRPC.User) {
                uo6Var.k(dialogId, (TLRPC.User) clcVar.getCurrentObject());
                clcVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof h49) {
            h49 h49Var = (h49) viewGroup;
            long dialogId2 = h49Var.getDialogId();
            if (uo6Var.h(dialogId2) >= 0) {
                uo6Var.l(dialogId2);
                h49Var.y(false, true);
            } else if (h49Var.getUser() != null) {
                uo6Var.k(dialogId2, h49Var.getUser());
                h49Var.y(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.M()) {
            if (uo6Var.i()) {
                i0();
                return;
            }
        } else {
            if (z) {
                bm.w1(this.fragmentView.findFocus());
                this.simpleActionBar.Y(uo6Var.m(), false);
                this.simpleActionBar.f0();
            }
            z3 = false;
        }
        this.simpleActionBar.Y(uo6Var.m(), z3);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
            if (z) {
                i0();
                return false;
            }
        } else {
            cva cvaVar = this.simpleActionBar;
            if (cvaVar.N) {
                if (z) {
                    cvaVar.x(true);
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
        if (this.d0 && (parentActivity = getParentActivity()) != null) {
            this.d0 = false;
            if (parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (parentActivity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                    de deVar = dk.v(parentActivity, new uw2(this, (byte) 0)).a;
                    this.X = deVar;
                    showDialog(deVar);
                    return;
                }
                c0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        de deVar = this.X;
        if (deVar != null && dialog == deVar && getParentActivity() != null && this.Y) {
            c0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        sv7.f(this.currentAccount).b(this, sv7.N);
        sv7.f(this.currentAccount).b(this, 2);
        sv7.f(this.currentAccount).b(this, sv7.c0);
        sv7.f(this.currentAccount).b(this, sv7.s);
        this.d0 = glc.h(this.currentAccount).V;
        Bundle bundle = this.arguments;
        int i2 = 0;
        if (bundle != null) {
            this.F = bundle.getBoolean("onlyUsers", false);
            this.I = this.arguments.getBoolean("destroyAfterSelect", false);
            this.J = this.arguments.getBoolean("returnAsResult", false);
            this.K = this.arguments.getBoolean("createSecretChat", false);
            this.T = this.arguments.getString("selectAlertString");
            this.U = this.arguments.getBoolean("allowUsernameSearch", true);
            this.O = this.arguments.getBoolean("needForwardCount", true);
            this.N = this.arguments.getBoolean("allowBots", true);
            this.M = this.arguments.getBoolean("allowSelf", true);
            this.R = this.arguments.getLong("channelId", 0L);
            this.P = this.arguments.getBoolean("needFinishFragment", true);
            this.S = this.arguments.getLong("chat_id", 0L);
            this.Z = this.arguments.getBoolean("disableSections", false);
            this.Q = this.arguments.getBoolean("resetDelegate", false);
            this.G = this.arguments.getBoolean("needPhonebook", false);
            this.H = this.arguments.getBoolean("hasMainTabs", false);
        } else {
            this.G = true;
        }
        if (!this.K && !this.J) {
            this.r = hoa.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.H) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        this.i0 = i;
        if (this.H) {
            i2 = bm.M(64.0f);
        }
        this.j0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.f(this.currentAccount).n(this, sv7.N);
        sv7.f(this.currentAccount).n(this, 2);
        sv7.f(this.currentAccount).n(this, sv7.c0);
        sv7.f(this.currentAccount).n(this, sv7.s);
        this.V = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        oh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        e0();
        d0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        cva cvaVar = this.simpleActionBar;
        if (cvaVar != null) {
            cvaVar.x(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        by2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = mj7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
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
        ax2 ax2Var = this.b;
        if (ax2Var != null) {
            ax2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                eg9 eg9Var = this.d;
                if (eg9Var != null) {
                    eg9Var.E1();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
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

    @Override
    public final void p(pdd pddVar) {
        this.m0 = pddVar.a.f(8).d;
        d0();
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            ax2 ax2Var = this.b;
            ArrayList arrayList = ax2Var.O;
            ax2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((j96) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void w() {
        if (this.f.K0() < 15) {
            this.d.D0(0);
            return;
        }
        l27 l27Var = this.e;
        l27Var.b = 1;
        l27Var.d(0, 0, false, false);
    }

    @Override
    public final void H() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void E(float f, int i) {
    }
}
