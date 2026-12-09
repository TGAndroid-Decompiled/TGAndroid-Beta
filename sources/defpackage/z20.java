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
public final class z20 extends p7 {
    public final byte a;
    public final Object b;

    public z20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                bm3 bm3Var = (bm3) obj;
                t7 t7Var = bm3Var.F1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (bm3Var.p2 != null) {
                    bm3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((mh8) obj).finishFragment();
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
                bm3 bm3Var = (bm3) this.b;
                aVar = ((e) bm3Var).actionBar;
                if (!aVar.C() && bm3Var.X3 == null) {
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
                    eua euaVar = profileActivity.U0;
                    euaVar.e.clearFocus();
                    bm.w1(euaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.v3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                j5d j5dVar = wallpapersListActivity.I;
                j5dVar.n = null;
                j5dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(kh6.M0(2131745480, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        y35 y35Var;
        byte b = this.a;
        bo4 bo4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                q30 q30Var = (q30) obj;
                if (q30Var.m1) {
                    q30Var.l1 = false;
                    q30Var.m1 = false;
                    q30Var.p0 = true;
                    q30Var.p1.E(null);
                    t7 t7Var = q30Var.Z1;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                hh1 hh1Var = (hh1) obj;
                hh1Var.x0 = "";
                hh1Var.J.setVisibility(0);
                if (hh1Var.V) {
                    hh1Var.V = false;
                    hh1Var.X0(true);
                    return;
                }
                return;
            case 2:
                l52 l52Var = (l52) obj;
                l52Var.n0 = false;
                l52Var.S.setVisibility(0);
                z42 z42Var = l52Var.K;
                mf9 adapter = z42Var.getAdapter();
                d52 d52Var = l52Var.M;
                if (adapter != d52Var) {
                    z42Var.setAdapter(d52Var);
                    int i = l52Var.o0;
                    if (i != -1 && i < d52Var.b()) {
                        l52Var.Q.g1(l52Var.o0, l52Var.p0);
                    }
                }
                l52Var.o0 = -1;
                d52Var.f();
                l52Var.P.Y(null, true);
                return;
            case 3:
                l62 l62Var = (l62) obj;
                l62Var.u0 = false;
                l62Var.v0 = false;
                l62Var.i0.G(null);
                l62Var.x0();
                l62Var.g0.setVisibility(0);
                l62Var.e0.setVisibility(0);
                l62Var.h0.setVisibility(8);
                l62Var.L.setVisibility(8);
                l62Var.y0();
                return;
            case 4:
                mc2 mc2Var = (mc2) obj;
                mc2Var.e.F(null);
                mc2Var.O = false;
                mc2Var.b.setAdapter(mc2Var.a);
                mc2Var.a.f();
                mc2Var.b.setFastScrollVisible(true);
                mc2Var.b.setVerticalScrollBarEnabled(false);
                mc2Var.d.setShowAtCenter(false);
                mc2Var.d.b();
                return;
            case 5:
                ai2 ai2Var = (ai2) obj;
                ai2Var.e.F(null);
                ai2Var.o1 = false;
                cv cvVar = ai2Var.c;
                cvVar.X1 = false;
                cvVar.Y1 = false;
                cvVar.setAdapter(ai2Var.a);
                ai2Var.a.f();
                ai2Var.c.setFastScrollVisible(true);
                ai2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                aj2 aj2Var = (aj2) obj;
                aj2Var.n = null;
                za zaVar = aj2Var.a;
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
                contactsActivity.e0();
                return;
            case 8:
                r03 r03Var = (r03) obj;
                d52 d52Var2 = r03Var.d;
                d52Var2.getClass();
                d52Var2.e = null;
                r03Var.f = false;
                r03Var.e = false;
                r03Var.a.setAdapter(r03Var.c);
                r03Var.a.setFastScrollVisible(true);
                return;
            case 9:
                li3 li3Var = (li3) obj;
                li3Var.a.getActionBar().r(false);
                li3Var.b.getSimpleActionBar().x(false);
                return;
            case 10:
                bm3 bm3Var = (bm3) obj;
                ol3 ol3Var = bm3Var.Y;
                if (ol3Var != null) {
                    ArrayList arrayList = ol3Var.H;
                    if (!arrayList.isEmpty() && ol3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((bl4) arrayList.get(i2)).h) {
                                ((fl3) ol3Var.J).a((bl4) arrayList.get(i2));
                            }
                        }
                    }
                }
                bm3Var.l2 = false;
                bm3Var.m2 = false;
                am3 am3Var = bm3Var.f0[0];
                if (am3Var != null) {
                    xl3 xl3Var = am3Var.a;
                    if (bm3Var.Y2 == 0) {
                        bo4Var = am3Var.x;
                    }
                    xl3Var.setEmptyView(bo4Var);
                    bm3Var.k5(false, false, true, false);
                }
                bm3Var.w5(false, false);
                dv7.e().k(274, Boolean.TRUE);
                bm3Var.Y.setCloseButtonVisible(false);
                bm3Var.v5(true);
                bm3Var.W2();
                y35Var = ((e) bm3Var).glassEngine;
                y35Var.g();
                return;
            case 11:
                ((d25) obj).Y0(null);
                return;
            case 12:
                aj5 aj5Var = (aj5) obj;
                if (aj5Var.N) {
                    aj5Var.f.E(null);
                    aj5Var.N = false;
                    aj5Var.d.setAdapter(aj5Var.e);
                    return;
                }
                return;
            case 13:
                ((wx5) obj).c0();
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
                qi6 qi6Var = (qi6) obj;
                qi6Var.u0 = false;
                qi6Var.v0 = false;
                qi6Var.T.G(null);
                qi6Var.O0();
                eua euaVar = qi6Var.W;
                if (euaVar != null) {
                    euaVar.setVisibility(0);
                }
                qi6Var.R.setVisibility(0);
                qi6Var.P.setVisibility(0);
                qi6Var.S.setAdapter(null);
                qi6Var.S.setVisibility(8);
                qi6Var.N0(false);
                return;
            case 16:
                m67 m67Var = (m67) ((zv0) obj).b;
                m67Var.y = false;
                m67Var.j(null);
                return;
            case 17:
                ft7 ft7Var = (ft7) obj;
                ft7Var.G = false;
                ft7Var.h0(null);
                ft7Var.j0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(kh6.M0(2131747881, "NoExceptions"));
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
                am9 am9Var = (am9) obj;
                am9Var.f = null;
                if (am9Var.b != null) {
                    am9Var.d.setVisibility(8);
                    am9Var.b.setAdapter(am9Var.a);
                    return;
                }
                return;
            case 22:
                tja tjaVar = (tja) obj;
                tjaVar.a.a(false, true);
                tjaVar.o0(false, true);
                tjaVar.c.h3.O(false);
                return;
            case 23:
                k1c k1cVar = (k1c) obj;
                k1cVar.d = false;
                k1cVar.e = null;
                k1cVar.a.h3.O(true);
                k1cVar.a.z0(0);
                return;
            case 24:
                ((f8c) obj).x0(false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z20.i():void");
    }

    @Override
    public final void j(bl4 bl4Var) {
        switch (this.a) {
            case 2:
                l52 l52Var = (l52) this.b;
                k52 k52Var = l52Var.P;
                k52Var.S.remove(bl4Var);
                k52Var.Y(l52Var.R.getSearchField().getText().toString(), false);
                k52Var.a0(null, null, true);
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
                hh1 hh1Var = (hh1) obj;
                hh1Var.V = true;
                hh1Var.x0 = editTextBoldCursor.getText().toString();
                hh1Var.X0(true);
                return;
            case 19:
                mh8 mh8Var = (mh8) obj;
                mh8Var.a.getActionBar().H();
                mh8Var.b.getActionBar().H();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        hf9 hf9Var;
        int b;
        cv cvVar;
        il3 il3Var;
        d5a d5aVar;
        mf9 mf9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                q30 q30Var = (q30) obj;
                p30 p30Var = q30Var.p1;
                if (length > 0) {
                    p30Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                q30Var.l1 = false;
                p30Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((l52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                l62 l62Var = (l62) obj;
                kd kdVar = l62Var.e0;
                cv cvVar2 = l62Var.g0;
                hf9 hf9Var2 = l62Var.h0;
                i62 i62Var = l62Var.i0;
                if (i62Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        l62Var.v0 = true;
                        l62Var.N.setShowSearchProgress(true);
                        cvVar2.setVisibility(8);
                        kdVar.setVisibility(8);
                        l62Var.y0();
                        if (hf9Var2.getAdapter() != i62Var) {
                            hf9Var2.setAdapter(i62Var);
                        }
                        hf9Var2.setVisibility(0);
                        l62Var.w0 = i62Var.f.isEmpty();
                        l62Var.x0();
                    } else {
                        cvVar2.setVisibility(0);
                        kdVar.setVisibility(0);
                        hf9Var2.setAdapter(null);
                        l62Var.y0();
                        hf9Var2.setVisibility(8);
                        l62Var.L.setVisibility(8);
                    }
                    i62Var.G(obj2);
                    return;
                }
                return;
            case 4:
                mc2 mc2Var = (mc2) obj;
                if (mc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (hf9Var = mc2Var.b) != null) {
                        mf9 adapter = hf9Var.getAdapter();
                        lc2 lc2Var = mc2Var.e;
                        if (adapter != lc2Var) {
                            mc2Var.b.setAdapter(lc2Var);
                            mc2Var.e.f();
                            mc2Var.b.setFastScrollVisible(false);
                            mc2Var.b.setVerticalScrollBarEnabled(true);
                            mc2Var.d.b();
                        }
                    }
                    mc2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                ai2 ai2Var = (ai2) obj;
                if (ai2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (ai2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = ai2Var.c.getAdapter().b();
                    }
                    ai2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (cvVar = ai2Var.c) != null) {
                        mf9 adapter2 = cvVar.getAdapter();
                        wh2 wh2Var = ai2Var.a;
                        if (adapter2 != wh2Var) {
                            cv cvVar3 = ai2Var.c;
                            cvVar3.X1 = false;
                            cvVar3.Y1 = false;
                            cvVar3.setAdapter(wh2Var);
                            if (b == 0) {
                                ai2Var.C0(0);
                            }
                        }
                    }
                    ai2Var.D1.setVisibility(8);
                    ai2Var.C1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                aj2 aj2Var = (aj2) obj;
                aj2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = aj2Var.a;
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
                        hf9 hf9Var3 = contactsActivity.d;
                        if (hf9Var3 != null) {
                            hf9Var3.setAdapter(contactsActivity.h);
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
                    hf9 hf9Var4 = contactsActivity.d;
                    if (hf9Var4 != null) {
                        hf9Var4.setAdapter(contactsActivity.b);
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
                r03 r03Var = (r03) obj;
                d52 d52Var = r03Var.d;
                if (isEmpty) {
                    d52Var.getClass();
                    d52Var.e = null;
                    r03Var.e = false;
                    r03Var.a.setAdapter(r03Var.c);
                    r03Var.a.setFastScrollVisible(true);
                    return;
                }
                d52Var.getClass();
                if (obj6 == null) {
                    d52Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) d52Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    d52Var.h = timer2;
                    timer2.schedule(new p03(d52Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    r03Var.e = true;
                    return;
                }
                return;
            case 9:
                li3 li3Var = (li3) obj;
                li3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                li3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                bm3 bm3Var = (bm3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((il3Var = bm3Var.D0) != null && (d5aVar = il3Var.e0) != null && d5aVar.M()) || bm3Var.v3 || bm3Var.L)) {
                    bm3Var.m2 = true;
                    if (!bm3Var.s3) {
                        bm3Var.k5(true, false, true, false);
                    }
                }
                il3 il3Var2 = bm3Var.D0;
                if (il3Var2 != null) {
                    View currentView = il3Var2.getCurrentView();
                    boolean z2 = !il3Var2.h0;
                    if (!TextUtils.isEmpty(il3Var2.N0)) {
                        z = z2;
                    }
                    il3Var2.N0 = obj7;
                    il3Var2.P(currentView, il3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((d25) obj).Y0(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                aj5 aj5Var = (aj5) obj;
                aj5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != aj5Var.N) {
                    aj5Var.N = z3;
                    hf9 hf9Var5 = aj5Var.d;
                    if (hf9Var5 != null) {
                        if (!isEmpty2) {
                            mf9Var = aj5Var.f;
                        } else {
                            mf9Var = aj5Var.e;
                        }
                        hf9Var5.setAdapter(mf9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                wx5 wx5Var = (wx5) obj;
                if (editTextBoldCursor.length() != 0) {
                    wx5Var.y = true;
                    tx5 tx5Var = wx5Var.s;
                    if (!tx5Var.h) {
                        tx5Var.h = true;
                        tx5Var.f();
                    }
                    wx5Var.s.E(editTextBoldCursor.getText().toString());
                    wx5Var.h.setFastScrollVisible(false);
                    wx5Var.h.setVerticalScrollBarEnabled(true);
                    wx5Var.r.e(true, true);
                    wx5Var.r.setStickerType(1);
                    wx5Var.r.d.setText(kh6.M0(2131747837, null));
                    wx5Var.r.e.setText(kh6.M0(2131745471, null));
                    return;
                }
                wx5Var.c0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.m0(obj9);
                int length2 = obj9.length();
                hf9 hf9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (hf9Var6 != null) {
                        hf9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (hf9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                qi6 qi6Var = (qi6) obj;
                if (qi6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        qi6Var.v0 = true;
                        qi6Var.r.setShowSearchProgress(true);
                        eua euaVar = qi6Var.W;
                        if (euaVar != null) {
                            euaVar.setVisibility(8);
                        }
                        qi6Var.R.setVisibility(8);
                        qi6Var.P.setVisibility(8);
                        mf9 adapter3 = qi6Var.S.getAdapter();
                        i62 i62Var2 = qi6Var.T;
                        if (adapter3 != i62Var2) {
                            qi6Var.S.setAdapter(i62Var2);
                        }
                        qi6Var.S.setVisibility(0);
                        if (qi6Var.T.b() != 0) {
                            z = false;
                        }
                        qi6Var.w0 = z;
                    } else {
                        eua euaVar2 = qi6Var.W;
                        if (euaVar2 != null) {
                            euaVar2.setVisibility(0);
                        }
                        qi6Var.R.setVisibility(0);
                        qi6Var.P.setVisibility(0);
                        qi6Var.S.setAdapter(null);
                        qi6Var.S.setVisibility(8);
                    }
                    qi6Var.O0();
                    qi6Var.P0();
                    qi6Var.T.G(obj10);
                    return;
                }
                return;
            case 16:
                ((m67) ((zv0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((ft7) obj).h0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(kh6.M0(2131747837, "NoResult"));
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
                mh8 mh8Var = (mh8) obj;
                mh8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                mh8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                am9 am9Var = (am9) obj;
                if (obj12 == null) {
                    am9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = am9Var.f;
                    if (arrayList == null) {
                        am9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < am9Var.h.size(); i++) {
                        fdc fdcVar = (fdc) am9Var.h.get(i);
                        if (fdcVar.d.startsWith(lowerCase)) {
                            am9Var.f.add(0, fdcVar);
                        } else if (fdcVar.d.contains(lowerCase)) {
                            am9Var.f.add(fdcVar);
                        }
                    }
                    am9Var.c.f();
                }
                int length3 = obj12.length();
                hf9 hf9Var7 = am9Var.b;
                if (length3 != 0) {
                    if (hf9Var7 != null) {
                        hf9Var7.setAdapter(am9Var.c);
                        return;
                    }
                    return;
                } else if (hf9Var7 != null) {
                    am9Var.d.setVisibility(8);
                    am9Var.b.setAdapter(am9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((tja) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                k1c k1cVar = (k1c) obj;
                k1cVar.e = editTextBoldCursor.getText().toString();
                k1cVar.a.h3.O(true);
                k1cVar.a.z0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                b8c b8cVar = ((f8c) obj).s0;
                if (!b8cVar.e0.equals(obj13)) {
                    b8cVar.M(b8cVar.e[0], b8cVar.getCurrentPosition(), obj13, false);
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

    private final void r(bl4 bl4Var) {
    }
}
