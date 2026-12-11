package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x29 extends xe9 {
    public final Context c;
    public final z29 d;

    public x29(z29 z29Var, Context context) {
        this.d = z29Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int b = zf9Var.b();
        z29 z29Var = this.d;
        if (b == z29Var.G) {
            return z29Var.r;
        }
        if (zf9Var.b() == z29Var.Y) {
            return true;
        }
        switch (zf9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return z29Var.r;
            default:
                return true;
        }
    }

    @Override
    public final int b() {
        return this.d.a0;
    }

    @Override
    public final int d(int i) {
        z29 z29Var = this.d;
        if (i != z29Var.x && i != z29Var.M && i != z29Var.V && i != z29Var.R) {
            if (i != z29Var.H && i != z29Var.I && i != z29Var.K && i != z29Var.J && i != z29Var.S && i != z29Var.T && i != z29Var.Y) {
                if (i != z29Var.P && i != z29Var.X && i != z29Var.L && i != z29Var.U) {
                    if (i == z29Var.W) {
                        return 3;
                    }
                    if (i != z29Var.N && i != z29Var.O) {
                        if (i == z29Var.y) {
                            return 5;
                        }
                        if (i != z29Var.E && i != z29Var.Z) {
                            if (i == z29Var.F || i == z29Var.G || i == z29Var.Q) {
                                return 7;
                            }
                            return 0;
                        }
                        return 6;
                    }
                    return 4;
                }
                return 2;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        int i2;
        String h0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject M0;
        int i7;
        boolean z;
        int i8;
        z29 z29Var = this.d;
        ewb ewbVar = z29Var.e;
        long j = z29Var.h;
        long j2 = z29Var.f;
        int i9 = zf9Var.f;
        View view = zf9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                yk5 yk5Var = (yk5) view;
                if (i == z29Var.x) {
                    yk5Var.setText(jh6.M0(2131750429, null));
                    return;
                } else if (i == z29Var.M) {
                    yk5Var.setText(jh6.M0(2131746297, null));
                    return;
                } else if (i == z29Var.V) {
                    yk5Var.setText(jh6.M0(2131747562, null));
                    return;
                } else if (i == z29Var.R) {
                    yk5Var.setText(jh6.M0(2131742850, null));
                    return;
                } else {
                    return;
                }
            case 1:
                avb avbVar = (avb) view;
                String p = pw7.p(j2, j, false);
                i2 = ((e) z29Var).currentAccount;
                SharedPreferences sharedPreferences = li7.s1(i2).Z3;
                if (i == z29Var.Y) {
                    avbVar.b(jh6.M0(2131745759, null), false);
                    hxb.X(avbVar.getTextView(), jwb.q7, ewbVar);
                    return;
                }
                hxb.X(avbVar.getTextView(), jwb.G6, ewbVar);
                if (i == z29Var.H) {
                    String string = sharedPreferences.getString(j10.i("sound_", p), jh6.M0(2131744930, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = z29Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            h0 = jh6.M0(2131751638, null);
                        } else {
                            h0 = hx7.h0(c, c.file_name_fixed);
                        }
                        string = h0;
                    } else if (string.equals("NoSound")) {
                        string = jh6.M0(2131747813, null);
                    } else if (string.equals("Default")) {
                        string = jh6.M0(2131744930, null);
                    }
                    avbVar.c(jh6.M0(2131744933, null), string, false, true);
                    return;
                } else if (i == z29Var.S) {
                    String string2 = sharedPreferences.getString(j10.i("ringtone_", p), jh6.M0(2131751558, null));
                    if (string2.equals("NoSound")) {
                        string2 = jh6.M0(2131747813, null);
                    }
                    avbVar.c(jh6.M0(2131742812, null), string2, false, false);
                    return;
                } else if (i == z29Var.I) {
                    int g = xz6.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = jh6.M0(2131743188, null);
                            String M03 = jh6.M0(2131745016, null);
                            if (z29Var.J == -1 && z29Var.K == -1) {
                                z2 = false;
                            }
                            avbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = jh6.M0(2131743188, null);
                            String M05 = jh6.M0(2131743186, null);
                            if (z29Var.J == -1 && z29Var.K == -1) {
                                z2 = false;
                            }
                            avbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = jh6.M0(2131743188, null);
                            String M07 = jh6.M0(2131748450, null);
                            if (z29Var.J == -1 && z29Var.K == -1) {
                                z2 = false;
                            }
                            avbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = jh6.M0(2131743188, null);
                    String M09 = jh6.M0(2131743187, null);
                    if (z29Var.J == -1 && z29Var.K == -1) {
                        z2 = false;
                    }
                    avbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == z29Var.K) {
                    int g2 = xz6.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747541, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747538, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747540, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747539, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        avbVar.c(jh6.M0(2131747564, null), jh6.M0(2131747537, null), false, false);
                        return;
                    }
                } else if (i == z29Var.J) {
                    int g3 = xz6.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = xz6.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = jh6.M0(2131744950, null);
                        String M011 = jh6.M0(2131744949, null);
                        if (z29Var.K == -1) {
                            z2 = false;
                        }
                        avbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = jh6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = jh6.M0(2131744950, null);
                    String a0 = jh6.a0("SmartNotificationsInfo", null, 2131744948, Integer.valueOf(g3), G);
                    if (z29Var.K == -1) {
                        z2 = false;
                    }
                    avbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == z29Var.T) {
                    int g5 = xz6.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            avbVar.c(jh6.M0(2131743188, null), jh6.M0(2131745016, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            avbVar.c(jh6.M0(2131743188, null), jh6.M0(2131743186, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            avbVar.c(jh6.M0(2131743188, null), jh6.M0(2131748450, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    avbVar.c(jh6.M0(2131743188, null), jh6.M0(2131743187, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                rtb rtbVar = (rtb) view;
                rtbVar.setFixedSize(0);
                if (i == z29Var.P) {
                    rtbVar.setText(jh6.M0(2131746296, null));
                    return;
                } else if (i == z29Var.X) {
                    rtbVar.setText(jh6.M0(2131747560, null));
                    return;
                } else if (i == z29Var.L) {
                    if (z29Var.K == -1) {
                        rtbVar.setText("");
                        return;
                    } else {
                        rtbVar.setText(jh6.M0(2131746529, null));
                        return;
                    }
                } else if (i == z29Var.U) {
                    rtbVar.setText(jh6.M0(2131742815, null));
                    return;
                } else {
                    return;
                }
            case 3:
                htb htbVar = (htb) view;
                String p2 = pw7.p(j2, j, false);
                i3 = ((e) z29Var).currentAccount;
                SharedPreferences sharedPreferences2 = li7.s1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = xz6.g("color_", p2, sharedPreferences2, -16776961);
                } else if (fi3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (htb.f[i10] == i4) {
                            i4 = htb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                htbVar.b(i4, jh6.M0(2131747561, null), false);
                return;
            case 4:
                ga9 ga9Var = (ga9) view;
                i5 = ((e) z29Var).currentAccount;
                SharedPreferences sharedPreferences3 = li7.s1(i5).Z3;
                int g6 = xz6.g("popup_", pw7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (fi3.y(j2)) {
                        str = "popupGroup";
                    } else {
                        str = "popupAll";
                    }
                    if (sharedPreferences3.getInt(str, 0) != 0) {
                        g6 = 1;
                    } else {
                        g6 = 2;
                    }
                }
                if (i == z29Var.N) {
                    String M013 = jh6.M0(2131746757, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    ga9Var.c(M013, z3, true);
                    ga9Var.setTag(1);
                    return;
                } else if (i == z29Var.O) {
                    String M014 = jh6.M0(2131746758, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    ga9Var.c(M014, z2, false);
                    ga9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                zic zicVar = (zic) view;
                if (fi3.D(j2)) {
                    i7 = ((e) z29Var).currentAccount;
                    M0 = li7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) z29Var).currentAccount;
                    M0 = li7.s1(i6).M0(Long.valueOf(-j2));
                }
                zicVar.a(null, M0);
                return;
            case 6:
                mka mkaVar = (mka) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= z29Var.a0 - 1) {
                    z2 = false;
                }
                if (mkaVar.c != z || mkaVar.d != z2) {
                    mkaVar.c = z;
                    mkaVar.d = z2;
                    int i11 = mkaVar.b;
                    if (i11 == 0) {
                        mkaVar.setBackground(null);
                        return;
                    } else {
                        mkaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                ftb ftbVar = (ftb) view;
                i8 = ((e) z29Var).currentAccount;
                SharedPreferences sharedPreferences4 = li7.s1(i8).Z3;
                if (i == z29Var.F) {
                    ftbVar.f(jh6.M0(2131747582, null), z29Var.r, true);
                    return;
                } else if (i == z29Var.G) {
                    String p3 = pw7.p(j2, j, false);
                    ftbVar.f(jh6.M0(2131748264, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == z29Var.Q) {
                    String i12 = j10.i("stories_", pw7.p(j2, j, false));
                    if (z29Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    ftbVar.f(jh6.M0(2131744320, null), sharedPreferences4.getBoolean(i12, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View yk5Var;
        ewb ewbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                yk5Var = new yk5(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 1:
                yk5Var = new avb(0, ewbVar, context);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 2:
                yk5Var = new rtb(context, ewbVar);
                break;
            case 3:
                yk5Var = new htb(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 4:
                yk5Var = new ga9(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 5:
                yk5Var = new zic(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
            case 6:
                yk5Var = new mka(context, (gp9) null);
                break;
            default:
                yk5Var = new ftb(context, ewbVar);
                hxb.h(jwb.d6, ewbVar, yk5Var);
                break;
        }
        return xz6.h(yk5Var, yk5Var, -1, -2);
    }

    @Override
    public final void y(zf9 zf9Var) {
        int i = zf9Var.f;
        View view = zf9Var.a;
        z29 z29Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            ftb ftbVar = (ftb) view;
                            if (zf9Var.b() == z29Var.G) {
                                ftbVar.e(null, z29Var.r);
                                return;
                            } else if (zf9Var.b() == z29Var.Q) {
                                ftbVar.e(null, z29Var.r);
                                return;
                            } else {
                                ftbVar.e(null, true);
                                return;
                            }
                        }
                        ((ga9) view).b(null, z29Var.r);
                        return;
                    }
                    ((htb) view).a(null, z29Var.r);
                    return;
                }
                ((rtb) view).c(null, z29Var.r);
                return;
            }
            avb avbVar = (avb) view;
            if (zf9Var.b() == z29Var.Y) {
                avbVar.a(null, true);
                return;
            } else {
                avbVar.a(null, z29Var.r);
                return;
            }
        }
        ((yk5) view).a(null, z29Var.r);
    }
}
