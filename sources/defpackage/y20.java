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
                ((hi8) obj).finishFragment();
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
                    iva ivaVar = profileActivity.U0;
                    ivaVar.e.clearFocus();
                    bm.w1(ivaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.w3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                c7d c7dVar = wallpapersListActivity.I;
                c7dVar.n = null;
                c7dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(hi6.M0(2131745456, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        l45 l45Var;
        byte b = this.a;
        qo4 qo4Var = null;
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
                ih1 ih1Var = (ih1) obj;
                ih1Var.x0 = "";
                ih1Var.J.setVisibility(0);
                if (ih1Var.V) {
                    ih1Var.V = false;
                    ih1Var.Y0(true);
                    return;
                }
                return;
            case 2:
                h52 h52Var = (h52) obj;
                h52Var.n0 = false;
                h52Var.S.setVisibility(0);
                v42 v42Var = h52Var.K;
                ig9 adapter = v42Var.getAdapter();
                z42 z42Var = h52Var.M;
                if (adapter != z42Var) {
                    v42Var.setAdapter(z42Var);
                    int i = h52Var.o0;
                    if (i != -1 && i < z42Var.b()) {
                        h52Var.Q.g1(h52Var.o0, h52Var.p0);
                    }
                }
                h52Var.o0 = -1;
                z42Var.f();
                h52Var.P.Y(null, true);
                return;
            case 3:
                i62 i62Var = (i62) obj;
                i62Var.u0 = false;
                i62Var.v0 = false;
                i62Var.i0.G(null);
                i62Var.y0();
                i62Var.g0.setVisibility(0);
                i62Var.e0.setVisibility(0);
                i62Var.h0.setVisibility(8);
                i62Var.L.setVisibility(8);
                i62Var.z0();
                return;
            case 4:
                pc2 pc2Var = (pc2) obj;
                pc2Var.e.F(null);
                pc2Var.O = false;
                pc2Var.b.setAdapter(pc2Var.a);
                pc2Var.a.f();
                pc2Var.b.setFastScrollVisible(true);
                pc2Var.b.setVerticalScrollBarEnabled(false);
                pc2Var.d.setShowAtCenter(false);
                pc2Var.d.b();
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
                    zaVar.h3.O(true);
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
                contactsActivity.f0();
                return;
            case 8:
                b13 b13Var = (b13) obj;
                z42 z42Var2 = b13Var.d;
                z42Var2.getClass();
                z42Var2.e = null;
                b13Var.f = false;
                b13Var.e = false;
                b13Var.a.setAdapter(b13Var.c);
                b13Var.a.setFastScrollVisible(true);
                return;
            case 9:
                xi3 xi3Var = (xi3) obj;
                xi3Var.a.getActionBar().r(false);
                xi3Var.b.getSimpleActionBar().x(false);
                return;
            case 10:
                om3 om3Var = (om3) obj;
                bm3 bm3Var = om3Var.Y;
                if (bm3Var != null) {
                    ArrayList arrayList = bm3Var.H;
                    if (!arrayList.isEmpty() && bm3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((pl4) arrayList.get(i2)).h) {
                                ((sl3) bm3Var.J).a((pl4) arrayList.get(i2));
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
                        qo4Var = nm3Var.x;
                    }
                    km3Var.setEmptyView(qo4Var);
                    om3Var.l5(false, false, true, false);
                }
                om3Var.x5(false, false);
                rv7.e().k(274, Boolean.TRUE);
                om3Var.Y.setCloseButtonVisible(false);
                om3Var.w5(true);
                om3Var.X2();
                l45Var = ((e) om3Var).glassEngine;
                l45Var.g();
                return;
            case 11:
                ((t25) obj).Y0(null);
                return;
            case 12:
                wj5 wj5Var = (wj5) obj;
                if (wj5Var.N) {
                    wj5Var.f.E(null);
                    wj5Var.N = false;
                    wj5Var.d.setAdapter(wj5Var.e);
                    return;
                }
                return;
            case 13:
                ((sy5) obj).d0();
                return;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.n0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                }
                return;
            case 15:
                nj6 nj6Var = (nj6) obj;
                nj6Var.u0 = false;
                nj6Var.v0 = false;
                nj6Var.T.G(null);
                nj6Var.P0();
                iva ivaVar = nj6Var.W;
                if (ivaVar != null) {
                    ivaVar.setVisibility(0);
                }
                nj6Var.R.setVisibility(0);
                nj6Var.P.setVisibility(0);
                nj6Var.S.setAdapter(null);
                nj6Var.S.setVisibility(8);
                nj6Var.O0(false);
                return;
            case 16:
                y67 y67Var = (y67) ((zv0) obj).b;
                y67Var.y = false;
                y67Var.j(null);
                return;
            case 17:
                st7 st7Var = (st7) obj;
                st7Var.G = false;
                st7Var.i0(null);
                st7Var.k0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(hi6.M0(2131747857, "NoExceptions"));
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
                ym9 ym9Var = (ym9) obj;
                ym9Var.f = null;
                if (ym9Var.b != null) {
                    ym9Var.d.setVisibility(8);
                    ym9Var.b.setAdapter(ym9Var.a);
                    return;
                }
                return;
            case 22:
                zka zkaVar = (zka) obj;
                zkaVar.a.a(false, true);
                zkaVar.p0(false, true);
                zkaVar.c.h3.O(false);
                return;
            case 23:
                e3c e3cVar = (e3c) obj;
                e3cVar.d = false;
                e3cVar.e = null;
                e3cVar.a.h3.O(true);
                e3cVar.a.A0(0);
                return;
            case 24:
                ((z9c) obj).y0(false);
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
    public final void j(pl4 pl4Var) {
        switch (this.a) {
            case 2:
                h52 h52Var = (h52) this.b;
                g52 g52Var = h52Var.P;
                g52Var.S.remove(pl4Var);
                g52Var.Y(h52Var.R.getSearchField().getText().toString(), false);
                g52Var.a0(null, null, true);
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
                ih1 ih1Var = (ih1) obj;
                ih1Var.V = true;
                ih1Var.x0 = editTextBoldCursor.getText().toString();
                ih1Var.Y0(true);
                return;
            case 19:
                hi8 hi8Var = (hi8) obj;
                hi8Var.a.getActionBar().H();
                hi8Var.b.getActionBar().H();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        dg9 dg9Var;
        int b;
        cv cvVar;
        vl3 vl3Var;
        c6a c6aVar;
        ig9 ig9Var;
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
                ((h52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                i62 i62Var = (i62) obj;
                kd kdVar = i62Var.e0;
                cv cvVar2 = i62Var.g0;
                dg9 dg9Var2 = i62Var.h0;
                f62 f62Var = i62Var.i0;
                if (f62Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        i62Var.v0 = true;
                        i62Var.N.setShowSearchProgress(true);
                        cvVar2.setVisibility(8);
                        kdVar.setVisibility(8);
                        i62Var.z0();
                        if (dg9Var2.getAdapter() != f62Var) {
                            dg9Var2.setAdapter(f62Var);
                        }
                        dg9Var2.setVisibility(0);
                        i62Var.w0 = f62Var.f.isEmpty();
                        i62Var.y0();
                    } else {
                        cvVar2.setVisibility(0);
                        kdVar.setVisibility(0);
                        dg9Var2.setAdapter(null);
                        i62Var.z0();
                        dg9Var2.setVisibility(8);
                        i62Var.L.setVisibility(8);
                    }
                    f62Var.G(obj2);
                    return;
                }
                return;
            case 4:
                pc2 pc2Var = (pc2) obj;
                if (pc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (dg9Var = pc2Var.b) != null) {
                        ig9 adapter = dg9Var.getAdapter();
                        oc2 oc2Var = pc2Var.e;
                        if (adapter != oc2Var) {
                            pc2Var.b.setAdapter(oc2Var);
                            pc2Var.e.f();
                            pc2Var.b.setFastScrollVisible(false);
                            pc2Var.b.setVerticalScrollBarEnabled(true);
                            pc2Var.d.b();
                        }
                    }
                    pc2Var.e.F(obj3);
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
                        ig9 adapter2 = cvVar.getAdapter();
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
                    zaVar.h3.O(true);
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
                        dg9 dg9Var3 = contactsActivity.d;
                        if (dg9Var3 != null) {
                            dg9Var3.setAdapter(contactsActivity.h);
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
                    dg9 dg9Var4 = contactsActivity.d;
                    if (dg9Var4 != null) {
                        dg9Var4.setAdapter(contactsActivity.b);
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
                b13 b13Var = (b13) obj;
                z42 z42Var = b13Var.d;
                if (isEmpty) {
                    z42Var.getClass();
                    z42Var.e = null;
                    b13Var.e = false;
                    b13Var.a.setAdapter(b13Var.c);
                    b13Var.a.setFastScrollVisible(true);
                    return;
                }
                z42Var.getClass();
                if (obj6 == null) {
                    z42Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) z42Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    z42Var.h = timer2;
                    timer2.schedule(new z03(z42Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    b13Var.e = true;
                    return;
                }
                return;
            case 9:
                xi3 xi3Var = (xi3) obj;
                xi3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                xi3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                om3 om3Var = (om3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((vl3Var = om3Var.D0) != null && (c6aVar = vl3Var.e0) != null && c6aVar.M()) || om3Var.v3 || om3Var.L)) {
                    om3Var.m2 = true;
                    if (!om3Var.s3) {
                        om3Var.l5(true, false, true, false);
                    }
                }
                vl3 vl3Var2 = om3Var.D0;
                if (vl3Var2 != null) {
                    View currentView = vl3Var2.getCurrentView();
                    boolean z2 = !vl3Var2.h0;
                    if (!TextUtils.isEmpty(vl3Var2.N0)) {
                        z = z2;
                    }
                    vl3Var2.N0 = obj7;
                    vl3Var2.P(currentView, vl3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((t25) obj).Y0(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                wj5 wj5Var = (wj5) obj;
                wj5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != wj5Var.N) {
                    wj5Var.N = z3;
                    dg9 dg9Var5 = wj5Var.d;
                    if (dg9Var5 != null) {
                        if (!isEmpty2) {
                            ig9Var = wj5Var.f;
                        } else {
                            ig9Var = wj5Var.e;
                        }
                        dg9Var5.setAdapter(ig9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                sy5 sy5Var = (sy5) obj;
                if (editTextBoldCursor.length() != 0) {
                    sy5Var.y = true;
                    py5 py5Var = sy5Var.s;
                    if (!py5Var.h) {
                        py5Var.h = true;
                        py5Var.f();
                    }
                    sy5Var.s.E(editTextBoldCursor.getText().toString());
                    sy5Var.h.setFastScrollVisible(false);
                    sy5Var.h.setVerticalScrollBarEnabled(true);
                    sy5Var.r.e(true, true);
                    sy5Var.r.setStickerType(1);
                    sy5Var.r.d.setText(hi6.M0(2131747813, null));
                    sy5Var.r.e.setText(hi6.M0(2131745447, null));
                    return;
                }
                sy5Var.d0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.n0(obj9);
                int length2 = obj9.length();
                dg9 dg9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (dg9Var6 != null) {
                        dg9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (dg9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                nj6 nj6Var = (nj6) obj;
                if (nj6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        nj6Var.v0 = true;
                        nj6Var.r.setShowSearchProgress(true);
                        iva ivaVar = nj6Var.W;
                        if (ivaVar != null) {
                            ivaVar.setVisibility(8);
                        }
                        nj6Var.R.setVisibility(8);
                        nj6Var.P.setVisibility(8);
                        ig9 adapter3 = nj6Var.S.getAdapter();
                        f62 f62Var2 = nj6Var.T;
                        if (adapter3 != f62Var2) {
                            nj6Var.S.setAdapter(f62Var2);
                        }
                        nj6Var.S.setVisibility(0);
                        if (nj6Var.T.b() != 0) {
                            z = false;
                        }
                        nj6Var.w0 = z;
                    } else {
                        iva ivaVar2 = nj6Var.W;
                        if (ivaVar2 != null) {
                            ivaVar2.setVisibility(0);
                        }
                        nj6Var.R.setVisibility(0);
                        nj6Var.P.setVisibility(0);
                        nj6Var.S.setAdapter(null);
                        nj6Var.S.setVisibility(8);
                    }
                    nj6Var.P0();
                    nj6Var.Q0();
                    nj6Var.T.G(obj10);
                    return;
                }
                return;
            case 16:
                ((y67) ((zv0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((st7) obj).i0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(hi6.M0(2131747813, "NoResult"));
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
                hi8 hi8Var = (hi8) obj;
                hi8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                hi8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                ym9 ym9Var = (ym9) obj;
                if (obj12 == null) {
                    ym9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = ym9Var.f;
                    if (arrayList == null) {
                        ym9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < ym9Var.h.size(); i++) {
                        zec zecVar = (zec) ym9Var.h.get(i);
                        if (zecVar.d.startsWith(lowerCase)) {
                            ym9Var.f.add(0, zecVar);
                        } else if (zecVar.d.contains(lowerCase)) {
                            ym9Var.f.add(zecVar);
                        }
                    }
                    ym9Var.c.f();
                }
                int length3 = obj12.length();
                dg9 dg9Var7 = ym9Var.b;
                if (length3 != 0) {
                    if (dg9Var7 != null) {
                        dg9Var7.setAdapter(ym9Var.c);
                        return;
                    }
                    return;
                } else if (dg9Var7 != null) {
                    ym9Var.d.setVisibility(8);
                    ym9Var.b.setAdapter(ym9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((zka) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                e3c e3cVar = (e3c) obj;
                e3cVar.e = editTextBoldCursor.getText().toString();
                e3cVar.a.h3.O(true);
                e3cVar.a.A0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                v9c v9cVar = ((z9c) obj).s0;
                if (!v9cVar.e0.equals(obj13)) {
                    v9cVar.M(v9cVar.e[0], v9cVar.getCurrentPosition(), obj13, false);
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

    private final void r(pl4 pl4Var) {
    }
}
