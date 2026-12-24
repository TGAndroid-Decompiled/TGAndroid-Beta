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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements nb4, tw7, pq6, xfd {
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
    public ax2 V;
    public String W;
    public de X;
    public boolean Y;
    public boolean Z;
    public final ob4 a;
    public final kp6 a0;
    public xw2 b;
    public kxa b0;
    public teb c;
    public String c0;
    public bi9 d;
    public boolean d0;
    public q37 e;
    public long e0;
    public cc6 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public ww2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public kxa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public wt4 s;
    public boolean w;
    public ha1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ob4(0, this, a73.h, 380L, 1.0f);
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
        this.a0 = new kp6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    public static dxa a0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final y55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final View R() {
        return this.fragmentView;
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        bi9 bi9Var = this.d;
        if (bi9Var != null && bi9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.j6));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.t9));
        hashSet.add(Integer.valueOf(p0c.u9));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && znc.h(this.currentAccount).V && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.Y) {
                showDialog(dk.v(parentActivity, new rw2(this, (byte) 1)).a);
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
                zf4.g(e, true);
            }
        }
    }

    public final void c0() {
        teb tebVar = this.c;
        if (tebVar != null) {
            tebVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r18) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        wt4 wt4Var = this.s;
        if (wt4Var != null) {
            wt4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bi9 bi9Var;
        if (i == xw7.N) {
            xw2 xw2Var = this.b;
            if (xw2Var != null) {
                if (!this.r) {
                    xw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                gi9 adapter = this.d.getAdapter();
                ww2 ww2Var = this.h;
                if (adapter == ww2Var) {
                    ww2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pk7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (bi9Var = this.d) != null) {
                int childCount = bi9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof wnc) {
                        ((wnc) childAt).i(intValue);
                    }
                }
            }
            int i5 = pk7.w5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.g0) {
                this.g0 = true;
                p1 p1Var = this.h0;
                bm.r(p1Var);
                bm.h3(p1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = xw7.c0;
        int i7 = xw7.s;
        if (i == i6) {
            if (this.K && this.L) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                xw7.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new zv1(bundle), false);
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
        xw2 xw2Var;
        boolean z;
        wt4 wt4Var = this.s;
        if (wt4Var != null && (xw2Var = this.b) != null) {
            if (this.w && !this.E && !xw2Var.J) {
                z = true;
            } else {
                z = false;
            }
            wt4Var.e(z, true);
        }
    }

    public final void f0() {
        boolean z;
        int i;
        xw2 xw2Var = this.b;
        if (xw2Var != null && xw2Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.n0 == z && this.o0) {
            return;
        }
        kxa kxaVar = this.b0;
        if (z) {
            i = 2131745324;
        } else {
            i = 2131745402;
        }
        kxaVar.setSearchFieldHint(wi6.M0(i, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void g0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.T != null) {
            if (getParentActivity() != null) {
                if (user.bot) {
                    if (user.bot_nochats) {
                        try {
                            j41.b0(this).t(wi6.M0(2131753095, null), null).j();
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    } else if (this.R != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = bf2.w(4, M0);
                        de deVar = alertDialog$Builder.a;
                        if (w) {
                            deVar.S = wi6.M0(2131754454, null);
                            deVar.U = wi6.M0(2131754453, null);
                            alertDialog$Builder.j(wi6.M0(2131754459, null), new g92(this, user, str));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        } else {
                            deVar.U = wi6.M0(2131752541, null);
                            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        }
                        showDialog(deVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = wi6.M0(2131689472, null);
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                String b0 = wi6.b0(this.T, moc.r(user));
                if (!user.bot && this.O) {
                    b0 = ho4.x(b0, "\n\n", wi6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    r1c.X(editTextBoldCursor, p0c.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(p0c.R(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new zw2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                deVar2.U = b0;
                alertDialog$Builder2.j(wi6.M0(2131747424, null), new tw2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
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
        ax2 ax2Var = this.V;
        if (ax2Var != null) {
            ax2Var.b(user);
            if (this.Q) {
                this.V = null;
            }
        }
        if (this.P) {
            finishFragment();
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ec2 ec2Var = new ec2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new t1c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        }
        arrayList.add(new t1c(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f7));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.g7));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.h7));
        arrayList.add(new t1c(this.d, 0, new Class[]{wnc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ec2Var, p0c.h6));
        arrayList.add(new t1c(this.d, 262148, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.i6));
        wt4 wt4Var = this.s;
        if (wt4Var != null) {
            arrayList.add(new t1c(wt4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.J9));
            arrayList.add(new t1c(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.K9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.K();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            kp6 kp6Var = this.a0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof wnc) {
                    wnc wncVar = (wnc) childAt;
                    if (kp6Var.h(wncVar.getDialogId()) >= 0) {
                        wncVar.c(false, true);
                    }
                } else if (childAt instanceof d69) {
                    d69 d69Var = (d69) childAt;
                    if (kp6Var.h(d69Var.getDialogId()) >= 0) {
                        d69Var.v(false, true);
                    }
                }
                i++;
            } else {
                kp6Var.b();
                return;
            }
        }
    }

    public final void i0(int i) {
        boolean z;
        pk7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        xw7.f(this.currentAccount).k(xw7.X5, new Object[0]);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.Y = z;
        if (i == 0) {
            return;
        }
        b0(false);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final y55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", yx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        String str;
        gi9 adapter = this.d.getAdapter();
        ww2 ww2Var = this.h;
        kp6 kp6Var = this.a0;
        if (adapter == ww2Var) {
            ww2Var.getClass();
            Object E = this.h.E(i2);
            if (!kp6Var.i() && (view instanceof d69)) {
                d69 d69Var = (d69) view;
                if (d69Var.getUser() != null && d69Var.getUser().contact) {
                    m0(d69Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                ww2 ww2Var2 = this.h;
                int size = ww2Var2.d.size();
                int size2 = ww2Var2.I.size();
                m6a m6aVar = ww2Var2.f;
                int size3 = m6aVar.e.size();
                int size4 = m6aVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().m4(arrayList, false);
                    en7.a0(this.currentAccount).q1(arrayList, null, false, true);
                }
                if (this.J) {
                    g0(user, true, null);
                    return;
                } else if (this.K) {
                    if (user.id != znc.h(this.currentAccount).e()) {
                        this.L = true;
                        q8a.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new zv1(bundle), this.P);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (pk7.u1(this.currentAccount).y2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    jt7 jt7Var = new jt7(this, getParentActivity());
                    jt7Var.D0(str2, true);
                    jt7Var.show();
                    return;
                }
                return;
            } else if (E instanceof vx2) {
                vx2 vx2Var = (vx2) E;
                dk.u(this, vx2Var.i, vx2Var.j, (String) vx2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof zx2)) {
                wt4 wt4Var = this.s;
                if (wt4Var != null) {
                    wt4Var.performClick();
                }
            } else if (!kp6Var.i() && (view instanceof wnc)) {
                m0((wnc) view);
            } else if ((!this.F || i != 0) && S == 0) {
                if (this.G) {
                    if (Q == 0) {
                        if (pk7.u1(this.currentAccount).y2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new gz5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new ta1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (pk7.u1(this.currentAccount).y2()) {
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
                    if (pk7.u1(this.currentAccount).y2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new pj5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (pk7.u1(this.currentAccount).y2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = pk7.e1();
                    boolean z = l21.a;
                    presentFragment(new x8(0));
                    e1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) O;
                    if (this.J) {
                        g0(user2, true, null);
                    } else if (this.K) {
                        this.L = true;
                        q8a.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new zv1(bundle2), this.P);
                        }
                    }
                } else if (O instanceof vx2) {
                    ArrayList arrayList2 = ((vx2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = wi6.M0(2131748778, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        deVar.S = wi6.M0(2131689472, null);
                        alertDialog$Builder.j(wi6.M0(2131747424, null), new g92(this, str, (byte) 11));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        showDialog(deVar);
                    }
                }
            }
        }
    }

    public final void l0() {
        if (pk7.u1(this.currentAccount).y2()) {
            i5.b(this.currentAccount);
        } else {
            new jt7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof wnc;
        boolean z3 = true;
        kp6 kp6Var = this.a0;
        if (z2) {
            wnc wncVar = (wnc) viewGroup;
            long dialogId = wncVar.getDialogId();
            if (kp6Var.h(dialogId) >= 0) {
                kp6Var.l(dialogId);
                wncVar.c(false, true);
            } else if (wncVar.getCurrentObject() instanceof TLRPC.User) {
                kp6Var.k(dialogId, (TLRPC.User) wncVar.getCurrentObject());
                wncVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof d69) {
            d69 d69Var = (d69) viewGroup;
            long dialogId2 = d69Var.getDialogId();
            if (kp6Var.h(dialogId2) >= 0) {
                kp6Var.l(dialogId2);
                d69Var.v(false, true);
            } else if (d69Var.getUser() != null) {
                kp6Var.k(dialogId2, d69Var.getUser());
                d69Var.v(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.L()) {
            if (kp6Var.i()) {
                h0();
                return;
            }
        } else {
            if (z) {
                bm.x1(this.fragmentView.findFocus());
                this.simpleActionBar.X(kp6Var.m(), false);
                this.simpleActionBar.e0();
            }
            z3 = false;
        }
        this.simpleActionBar.X(kp6Var.m(), z3);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.L()) {
            if (z) {
                h0();
                return false;
            }
        } else {
            dxa dxaVar = this.simpleActionBar;
            if (dxaVar.N) {
                if (z) {
                    dxaVar.w(true);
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
                    de deVar = dk.v(parentActivity, new rw2(this, (byte) 0)).a;
                    this.X = deVar;
                    showDialog(deVar);
                    return;
                }
                b0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        de deVar = this.X;
        if (deVar != null && dialog == deVar && getParentActivity() != null && this.Y) {
            b0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        xw7.f(this.currentAccount).b(this, xw7.N);
        xw7.f(this.currentAccount).b(this, 2);
        xw7.f(this.currentAccount).b(this, xw7.c0);
        xw7.f(this.currentAccount).b(this, xw7.s);
        this.d0 = znc.h(this.currentAccount).V;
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
            this.r = hqa.I0;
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
        xw7.f(this.currentAccount).n(this, xw7.N);
        xw7.f(this.currentAccount).n(this, 2);
        xw7.f(this.currentAccount).n(this, xw7.c0);
        xw7.f(this.currentAccount).n(this, xw7.s);
        this.V = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        oh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.w(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        yx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = pk7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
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
        xw2 xw2Var = this.b;
        if (xw2Var != null) {
            xw2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                bi9 bi9Var = this.d;
                if (bi9Var != null) {
                    bi9Var.F1();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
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
    public final void p(bhd bhdVar) {
        this.m0 = bhdVar.a.f(8).d;
        c0();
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
        q37 q37Var = this.e;
        q37Var.b = 1;
        q37Var.d(0, 0, false, false);
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            xw2 xw2Var = this.b;
            ArrayList arrayList = xw2Var.O;
            xw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((x96) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final void F() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
