package defpackage;

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.WallpapersListActivity;
public final class y20 extends p7 {
    public final byte a;
    public final Object b;

    public y20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                om3 om3Var = (om3) obj;
                t7 t7Var = om3Var.F1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (om3Var.p2 != null) {
                    om3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((zj8) obj).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override
    public final boolean c() {
        a aVar;
        switch (this.a) {
            case 10:
                om3 om3Var = (om3) this.b;
                aVar = ((e) om3Var).actionBar;
                if (!aVar.C() && om3Var.X3 == null) {
                    return true;
                }
                return false;
            default:
                return super.c();
        }
    }

    @Override
    public final Animator e() {
        switch (this.a) {
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z = profileActivity.X1;
                profileActivity.X1 = !z;
                if (z) {
                    kxa kxaVar = profileActivity.U0;
                    kxaVar.e.clearFocus();
                    bm.x1(kxaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.y3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                nad nadVar = wallpapersListActivity.I;
                nadVar.n = null;
                nadVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(wi6.M0(2131745406, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        x45 x45Var;
        byte b = this.a;
        po4 po4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                p30 p30Var = (p30) obj;
                if (p30Var.m1) {
                    p30Var.l1 = false;
                    p30Var.m1 = false;
                    p30Var.p0 = true;
                    p30Var.p1.E(null);
                    t7 t7Var = p30Var.Z1;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fh1 fh1Var = (fh1) obj;
                fh1Var.x0 = "";
                fh1Var.J.setVisibility(0);
                if (fh1Var.V) {
                    fh1Var.V = false;
                    fh1Var.Y0(true);
                    return;
                }
                return;
            case 2:
                b52 b52Var = (b52) obj;
                b52Var.n0 = false;
                b52Var.S.setVisibility(0);
                p42 p42Var = b52Var.K;
                gi9 adapter = p42Var.getAdapter();
                t42 t42Var = b52Var.M;
                if (adapter != t42Var) {
                    p42Var.setAdapter(t42Var);
                    int i = b52Var.o0;
                    if (i != -1 && i < t42Var.b()) {
                        b52Var.Q.g1(b52Var.o0, b52Var.p0);
                    }
                }
                b52Var.o0 = -1;
                t42Var.f();
                b52Var.P.Y(null, true);
                return;
            case 3:
                c62 c62Var = (c62) obj;
                c62Var.u0 = false;
                c62Var.v0 = false;
                c62Var.i0.G(null);
                c62Var.y0();
                c62Var.g0.setVisibility(0);
                c62Var.e0.setVisibility(0);
                c62Var.h0.setVisibility(8);
                c62Var.L.setVisibility(8);
                c62Var.z0();
                return;
            case 4:
                oc2 oc2Var = (oc2) obj;
                oc2Var.e.F(null);
                oc2Var.O = false;
                oc2Var.b.setAdapter(oc2Var.a);
                oc2Var.a.f();
                oc2Var.b.setFastScrollVisible(true);
                oc2Var.b.setVerticalScrollBarEnabled(false);
                oc2Var.d.setShowAtCenter(false);
                oc2Var.d.b();
                return;
            case 5:
                ji2 ji2Var = (ji2) obj;
                ji2Var.e.F(null);
                ji2Var.o1 = false;
                cv cvVar = ji2Var.c;
                cvVar.X1 = false;
                cvVar.Y1 = false;
                cvVar.setAdapter(ji2Var.a);
                ji2Var.a.f();
                ji2Var.c.setFastScrollVisible(true);
                ji2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                mj2 mj2Var = (mj2) obj;
                mj2Var.n = null;
                za zaVar = mj2Var.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.h.G(null);
                contactsActivity.c0 = null;
                contactsActivity.E = false;
                contactsActivity.y = false;
                contactsActivity.d.setAdapter(contactsActivity.b);
                contactsActivity.d.setSectionsType(1);
                contactsActivity.b.f();
                contactsActivity.d.setFastScrollVisible(true);
                contactsActivity.d.setVerticalScrollBarEnabled(false);
                contactsActivity.e0();
                return;
            case 8:
                y03 y03Var = (y03) obj;
                t42 t42Var2 = y03Var.d;
                t42Var2.getClass();
                t42Var2.e = null;
                y03Var.f = false;
                y03Var.e = false;
                y03Var.a.setAdapter(y03Var.c);
                y03Var.a.setFastScrollVisible(true);
                return;
            case 9:
                vi3 vi3Var = (vi3) obj;
                vi3Var.a.getActionBar().r(false);
                vi3Var.b.getSimpleActionBar().w(false);
                return;
            case 10:
                om3 om3Var = (om3) obj;
                am3 am3Var = om3Var.Y;
                if (am3Var != null) {
                    ArrayList arrayList = am3Var.H;
                    if (!arrayList.isEmpty() && am3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((ml4) arrayList.get(i2)).h) {
                                ((rl3) am3Var.J).a((ml4) arrayList.get(i2));
                            }
                        }
                    }
                }
                om3Var.l2 = false;
                om3Var.m2 = false;
                nm3 nm3Var = om3Var.f0[0];
                if (nm3Var != null) {
                    km3 km3Var = nm3Var.a;
                    if (om3Var.Y2 == 0) {
                        po4Var = nm3Var.x;
                    }
                    km3Var.setEmptyView(po4Var);
                    om3Var.l5(false, false, true, false);
                }
                om3Var.x5(false, false);
                xw7.e().k(277, Boolean.TRUE);
                om3Var.Y.setCloseButtonVisible(false);
                om3Var.w5(true);
                om3Var.X2();
                x45Var = ((e) om3Var).glassEngine;
                x45Var.g();
                return;
            case 11:
                ((e35) obj).a1(null);
                return;
            case 12:
                kk5 kk5Var = (kk5) obj;
                if (kk5Var.N) {
                    kk5Var.f.E(null);
                    kk5Var.N = false;
                    kk5Var.d.setAdapter(kk5Var.e);
                    return;
                }
                return;
            case 13:
                ((gz5) obj).c0();
                return;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                }
                return;
            case 15:
                ck6 ck6Var = (ck6) obj;
                ck6Var.u0 = false;
                ck6Var.v0 = false;
                ck6Var.T.G(null);
                ck6Var.P0();
                kxa kxaVar = ck6Var.W;
                if (kxaVar != null) {
                    kxaVar.setVisibility(0);
                }
                ck6Var.R.setVisibility(0);
                ck6Var.P.setVisibility(0);
                ck6Var.S.setAdapter(null);
                ck6Var.S.setVisibility(8);
                ck6Var.O0(false);
                return;
            case 16:
                e87 e87Var = (e87) ((vv0) obj).b;
                e87Var.y = false;
                e87Var.j(null);
                return;
            case 17:
                yu7 yu7Var = (yu7) obj;
                yu7Var.G = false;
                yu7Var.h0(null);
                yu7Var.j0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(wi6.M0(2131747808, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                return;
            case 19:
            case 20:
            default:
                return;
            case 21:
                yo9 yo9Var = (yo9) obj;
                yo9Var.f = null;
                if (yo9Var.b != null) {
                    yo9Var.d.setVisibility(8);
                    yo9Var.b.setAdapter(yo9Var.a);
                    return;
                }
                return;
            case 22:
                bna bnaVar = (bna) obj;
                bnaVar.a.a(false, true);
                bnaVar.p0(false, true);
                bnaVar.c.g3.O(false);
                return;
            case 23:
                x5c x5cVar = (x5c) obj;
                x5cVar.d = false;
                x5cVar.e = null;
                x5cVar.a.g3.O(true);
                x5cVar.a.B0(0);
                return;
            case 24:
                ((scc) obj).y0(false);
                return;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.H);
                wallpapersListActivity.G.invalidate();
                wallpapersListActivity.I.E(null, true);
                wallpapersListActivity.K.setSearchFieldCaption(null);
                f();
                return;
        }
    }

    @Override
    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y20.i():void");
    }

    @Override
    public final void j(ml4 ml4Var) {
        switch (this.a) {
            case 2:
                b52 b52Var = (b52) this.b;
                a52 a52Var = b52Var.P;
                a52Var.S.remove(ml4Var);
                a52Var.Y(b52Var.R.getSearchField().getText().toString(), false);
                a52Var.a0(null, null, true);
                return;
            case 24:
            default:
                return;
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                fh1 fh1Var = (fh1) obj;
                fh1Var.V = true;
                fh1Var.x0 = editTextBoldCursor.getText().toString();
                fh1Var.Y0(true);
                return;
            case 19:
                zj8 zj8Var = (zj8) obj;
                zj8Var.a.getActionBar().G();
                zj8Var.b.getActionBar().G();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        bi9 bi9Var;
        int b;
        cv cvVar;
        ul3 ul3Var;
        b8a b8aVar;
        gi9 gi9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                p30 p30Var = (p30) obj;
                o30 o30Var = p30Var.p1;
                if (length > 0) {
                    o30Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                p30Var.l1 = false;
                o30Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((b52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                c62 c62Var = (c62) obj;
                kd kdVar = c62Var.e0;
                cv cvVar2 = c62Var.g0;
                bi9 bi9Var2 = c62Var.h0;
                z52 z52Var = c62Var.i0;
                if (z52Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        c62Var.v0 = true;
                        c62Var.N.setShowSearchProgress(true);
                        cvVar2.setVisibility(8);
                        kdVar.setVisibility(8);
                        c62Var.z0();
                        if (bi9Var2.getAdapter() != z52Var) {
                            bi9Var2.setAdapter(z52Var);
                        }
                        bi9Var2.setVisibility(0);
                        c62Var.w0 = z52Var.f.isEmpty();
                        c62Var.y0();
                    } else {
                        cvVar2.setVisibility(0);
                        kdVar.setVisibility(0);
                        bi9Var2.setAdapter(null);
                        c62Var.z0();
                        bi9Var2.setVisibility(8);
                        c62Var.L.setVisibility(8);
                    }
                    z52Var.G(obj2);
                    return;
                }
                return;
            case 4:
                oc2 oc2Var = (oc2) obj;
                if (oc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (bi9Var = oc2Var.b) != null) {
                        gi9 adapter = bi9Var.getAdapter();
                        nc2 nc2Var = oc2Var.e;
                        if (adapter != nc2Var) {
                            oc2Var.b.setAdapter(nc2Var);
                            oc2Var.e.f();
                            oc2Var.b.setFastScrollVisible(false);
                            oc2Var.b.setVerticalScrollBarEnabled(true);
                            oc2Var.d.b();
                        }
                    }
                    oc2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                ji2 ji2Var = (ji2) obj;
                if (ji2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (ji2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = ji2Var.c.getAdapter().b();
                    }
                    ji2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (cvVar = ji2Var.c) != null) {
                        gi9 adapter2 = cvVar.getAdapter();
                        fi2 fi2Var = ji2Var.a;
                        if (adapter2 != fi2Var) {
                            cv cvVar3 = ji2Var.c;
                            cvVar3.X1 = false;
                            cvVar3.Y1 = false;
                            cvVar3.setAdapter(fi2Var);
                            if (b == 0) {
                                ji2Var.D0(0);
                            }
                        }
                    }
                    ji2Var.D1.setVisibility(8);
                    ji2Var.C1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                mj2 mj2Var = (mj2) obj;
                mj2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = mj2Var.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (contactsActivity.h != null) {
                    String obj5 = editTextBoldCursor.getText().toString();
                    contactsActivity.c0 = obj5;
                    if (!obj5.isEmpty()) {
                        contactsActivity.y = true;
                        bi9 bi9Var3 = contactsActivity.d;
                        if (bi9Var3 != null) {
                            bi9Var3.setAdapter(contactsActivity.h);
                            contactsActivity.d.setSectionsType(0);
                            contactsActivity.h.f();
                            contactsActivity.d.setFastScrollVisible(false);
                            contactsActivity.d.setVerticalScrollBarEnabled(true);
                        }
                        contactsActivity.c.e(true, true);
                        contactsActivity.h.G(obj5);
                        return;
                    }
                    contactsActivity.y = false;
                    contactsActivity.h.G(null);
                    bi9 bi9Var4 = contactsActivity.d;
                    if (bi9Var4 != null) {
                        bi9Var4.setAdapter(contactsActivity.b);
                        contactsActivity.d.setSectionsType(1);
                        contactsActivity.d.setFastScrollVisible(true);
                        contactsActivity.d.setVerticalScrollBarEnabled(false);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                String obj6 = editTextBoldCursor.getText().toString();
                boolean isEmpty = TextUtils.isEmpty(obj6);
                y03 y03Var = (y03) obj;
                t42 t42Var = y03Var.d;
                if (isEmpty) {
                    t42Var.getClass();
                    t42Var.e = null;
                    y03Var.e = false;
                    y03Var.a.setAdapter(y03Var.c);
                    y03Var.a.setFastScrollVisible(true);
                    return;
                }
                t42Var.getClass();
                if (obj6 == null) {
                    t42Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) t42Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    t42Var.h = timer2;
                    timer2.schedule(new w03(t42Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    y03Var.e = true;
                    return;
                }
                return;
            case 9:
                vi3 vi3Var = (vi3) obj;
                vi3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                vi3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                om3 om3Var = (om3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((ul3Var = om3Var.D0) != null && (b8aVar = ul3Var.e0) != null && b8aVar.M()) || om3Var.v3 || om3Var.L)) {
                    om3Var.m2 = true;
                    if (!om3Var.s3) {
                        om3Var.l5(true, false, true, false);
                    }
                }
                ul3 ul3Var2 = om3Var.D0;
                if (ul3Var2 != null) {
                    View currentView = ul3Var2.getCurrentView();
                    boolean z2 = !ul3Var2.h0;
                    if (!TextUtils.isEmpty(ul3Var2.N0)) {
                        z = z2;
                    }
                    ul3Var2.N0 = obj7;
                    ul3Var2.P(currentView, ul3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((e35) obj).a1(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                kk5 kk5Var = (kk5) obj;
                kk5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != kk5Var.N) {
                    kk5Var.N = z3;
                    bi9 bi9Var5 = kk5Var.d;
                    if (bi9Var5 != null) {
                        if (!isEmpty2) {
                            gi9Var = kk5Var.f;
                        } else {
                            gi9Var = kk5Var.e;
                        }
                        bi9Var5.setAdapter(gi9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                gz5 gz5Var = (gz5) obj;
                if (editTextBoldCursor.length() != 0) {
                    gz5Var.y = true;
                    dz5 dz5Var = gz5Var.s;
                    if (!dz5Var.h) {
                        dz5Var.h = true;
                        dz5Var.f();
                    }
                    gz5Var.s.E(editTextBoldCursor.getText().toString());
                    gz5Var.h.setFastScrollVisible(false);
                    gz5Var.h.setVerticalScrollBarEnabled(true);
                    gz5Var.r.e(true, true);
                    gz5Var.r.setStickerType(1);
                    gz5Var.r.d.setText(wi6.M0(2131747764, null));
                    gz5Var.r.e.setText(wi6.M0(2131745397, null));
                    return;
                }
                gz5Var.c0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(obj9);
                int length2 = obj9.length();
                bi9 bi9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (bi9Var6 != null) {
                        bi9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (bi9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                ck6 ck6Var = (ck6) obj;
                if (ck6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        ck6Var.v0 = true;
                        ck6Var.r.setShowSearchProgress(true);
                        kxa kxaVar = ck6Var.W;
                        if (kxaVar != null) {
                            kxaVar.setVisibility(8);
                        }
                        ck6Var.R.setVisibility(8);
                        ck6Var.P.setVisibility(8);
                        gi9 adapter3 = ck6Var.S.getAdapter();
                        z52 z52Var2 = ck6Var.T;
                        if (adapter3 != z52Var2) {
                            ck6Var.S.setAdapter(z52Var2);
                        }
                        ck6Var.S.setVisibility(0);
                        if (ck6Var.T.b() != 0) {
                            z = false;
                        }
                        ck6Var.w0 = z;
                    } else {
                        kxa kxaVar2 = ck6Var.W;
                        if (kxaVar2 != null) {
                            kxaVar2.setVisibility(0);
                        }
                        ck6Var.R.setVisibility(0);
                        ck6Var.P.setVisibility(0);
                        ck6Var.S.setAdapter(null);
                        ck6Var.S.setVisibility(8);
                    }
                    ck6Var.P0();
                    ck6Var.Q0();
                    ck6Var.T.G(obj10);
                    return;
                }
                return;
            case 16:
                ((e87) ((vv0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((yu7) obj).h0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(wi6.M0(2131747764, "NoResult"));
                        notificationsCustomSettingsActivity.c.b();
                        notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.d);
                        notificationsCustomSettingsActivity.d.f();
                        notificationsCustomSettingsActivity.a.setFastScrollVisible(false);
                        notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(true);
                    }
                    notificationsCustomSettingsActivity.d.F(obj11);
                    return;
                }
                return;
            case 19:
                zj8 zj8Var = (zj8) obj;
                zj8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                zj8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                yo9 yo9Var = (yo9) obj;
                if (obj12 == null) {
                    yo9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = yo9Var.f;
                    if (arrayList == null) {
                        yo9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < yo9Var.h.size(); i++) {
                        shc shcVar = (shc) yo9Var.h.get(i);
                        if (shcVar.d.startsWith(lowerCase)) {
                            yo9Var.f.add(0, shcVar);
                        } else if (shcVar.d.contains(lowerCase)) {
                            yo9Var.f.add(shcVar);
                        }
                    }
                    yo9Var.c.f();
                }
                int length3 = obj12.length();
                bi9 bi9Var7 = yo9Var.b;
                if (length3 != 0) {
                    if (bi9Var7 != null) {
                        bi9Var7.setAdapter(yo9Var.c);
                        return;
                    }
                    return;
                } else if (bi9Var7 != null) {
                    yo9Var.d.setVisibility(8);
                    yo9Var.b.setAdapter(yo9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((bna) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                x5c x5cVar = (x5c) obj;
                x5cVar.e = editTextBoldCursor.getText().toString();
                x5cVar.a.g3.O(true);
                x5cVar.a.B0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                occ occVar = ((scc) obj).s0;
                if (!occVar.e0.equals(obj13)) {
                    occVar.M(occVar.e[0], occVar.getCurrentPosition(), obj13, false);
                    return;
                }
                return;
            case 25:
                ((WallpapersListActivity) obj).I.E(editTextBoldCursor.getText().toString(), false);
                return;
        }
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r(ml4 ml4Var) {
    }
}
