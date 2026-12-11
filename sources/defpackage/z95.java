package defpackage;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z95 implements xkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public z95(l61 l61Var, l61 l61Var2, hq7 hq7Var, ewb ewbVar, qi4 qi4Var, ha5 ha5Var) {
        this.a = (byte) 1;
        this.b = l61Var;
        this.c = l61Var2;
        this.e = hq7Var;
        this.d = ewbVar;
        this.f = qi4Var;
        this.g = ha5Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        sk3 sk3Var;
        final TLRPC.UserFull userFull;
        SpannableString spannableString;
        byte b;
        SpannableString spannableString2;
        byte b2 = this.a;
        Object obj2 = this.g;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.b;
        boolean z2 = false;
        switch (b2) {
            case 0:
                yq7 yq7Var = (yq7) obj4;
                ewb ewbVar = (ewb) obj3;
                vv6 vv6Var = (vv6) obj2;
                String str = (String) obj;
                ((l61) obj7).setLoading(false);
                ((l61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    yq7Var.dismiss();
                    return;
                }
                m41.d0(str, yq7Var.E, ewbVar);
                vv6Var.run();
                return;
            case 1:
                l61 l61Var = (l61) obj6;
                hq7 hq7Var = (hq7) obj5;
                ewb ewbVar2 = (ewb) obj3;
                qi4 qi4Var = (qi4) obj4;
                ha5 ha5Var = (ha5) obj2;
                String str2 = (String) obj;
                ((l61) obj7).setLoading(false);
                l61Var.setLoading(false);
                if (str2 == null) {
                    hq7Var.dismiss();
                    return;
                }
                m41.d0(str2, hq7Var.E, ewbVar2);
                qi4Var.run();
                if (!ha5Var.n && !ha5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                l61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                u11 u11Var = (u11) obj6;
                b76 b76Var = (b76) obj5;
                gi1 gi1Var = (gi1) obj4;
                Long l = (Long) obj3;
                td2 td2Var = (td2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.D1;
                if (tL_premium_boostsStatus == null) {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (b76Var != null) {
                        b76Var.run();
                        return;
                    }
                    return;
                }
                gi1Var.b(l.longValue(), tL_premium_boostsStatus, new z95(launchActivity, u11Var, l, tL_premium_boostsStatus, td2Var, b76Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                u11 u11Var2 = (u11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                td2 td2Var2 = (td2) obj3;
                b76 b76Var2 = (b76) obj2;
                fi1 fi1Var = (fi1) obj;
                String str4 = LaunchActivity.D1;
                if (u11Var2 != null) {
                    u11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof bp6) {
                    Q = ((bp6) Q).d0();
                }
                e eVar = Q;
                if (eVar != null) {
                    ewb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    da6 da6Var = new da6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    da6Var.m1(fi1Var);
                    if (!(eVar instanceof hw1) ? !(!(eVar instanceof am3) || (sk3Var = ((am3) eVar).H3) == null || sk3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((hw1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    da6Var.l1(tL_premium_boostsStatus2, z2);
                    da6Var.n1(l2.longValue());
                    da6Var.X1 = td2Var2;
                    eVar.showDialog(da6Var);
                    if (b76Var2 != null) {
                        try {
                            b76Var2.run();
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final bt7 bt7Var = (bt7) obj7;
                hc6 hc6Var = (hc6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                px2 px2Var = (px2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                ms7 ms7Var = bt7Var.a;
                if (ms7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = bt7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    uz5 L = uz5.L(ms7Var, hc6Var);
                    a2a a2aVar = new a2a(ms7Var.getParentActivity(), bt7Var.b);
                    L.p = new mn1(a2aVar, (byte) 1);
                    xs7 xs7Var = new xs7(bt7Var, user, str5, (byte) 0);
                    uz5 M = L.M();
                    M.b(2131231246, jh6.M0(2131753742, null), new vo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232054, jh6.M0(2131751676, null), new fi7(bt7Var, L, str5, (byte) 15), false);
                    M.b(2131231788, jh6.M0(2131754368, null), new qa7(xs7Var, (byte) 17), false);
                    if (tL_contact == null && (user == null || !px2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232109, jh6.M0(2131754370, null), new j20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231844, jh6.M0(2131748837, null), new fi7(bt7Var, str5, px2Var, (byte) 16), false);
                        L.b(2131232095, jh6.M0(2131743093, null), new ws7(bt7Var, str5, (byte) 2), false);
                        L.b(2131232113, jh6.M0(2131751719, null), new ws7(bt7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, jh6.M0(2131747491, null));
                    } else {
                        spannableString = null;
                        L.b(2131232123, jh6.M0(2131745251, null), new fk7(bt7Var, user, (byte) 13), false);
                        if (!rjc.D(user)) {
                            L.b(2131232093, jh6.M0(2131743092, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    bt7 bt7Var2 = bt7Var;
                                    switch (b3) {
                                        case 0:
                                            ms7 ms7Var2 = bt7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            gtc.m(user, false, z3, ms7Var2.getParentActivity(), userFull2, ms7Var2.getAccountInstance());
                                            return;
                                        default:
                                            ms7 ms7Var3 = bt7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            gtc.m(user, true, z4, ms7Var3.getParentActivity(), userFull3, ms7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232429, jh6.M0(2131743182, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    bt7 bt7Var2 = bt7Var;
                                    switch (b3) {
                                        case 0:
                                            ms7 ms7Var2 = bt7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            gtc.m(user, false, z3, ms7Var2.getParentActivity(), userFull2, ms7Var2.getAccountInstance());
                                            return;
                                        default:
                                            ms7 ms7Var3 = bt7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            gtc.m(user, true, z4, ms7Var3.getParentActivity(), userFull3, ms7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232095, jh6.M0(2131743093, null), new ws7(bt7Var, str5, (byte) 0), false);
                        L.b(2131232113, jh6.M0(2131751719, null), new ws7(bt7Var, str5, b), false);
                        L.k();
                        L.n(user, jh6.M0(2131743117, null), new fi7(bt7Var, a2aVar, user, (byte) 14));
                    }
                    if (characterStyle instanceof mgc) {
                        String url = ((mgc) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, 204).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    bt7Var.h(a2aVar, L, hc6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                vy0 vy0Var = (vy0) obj3;
                nf nfVar = (nf) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((vy0[]) obj7)[0] = null;
                ay7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    nfVar.run();
                    return;
                }
                ay7.a = vy0Var;
                vy0Var.show();
                return;
        }
    }

    public z95(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
