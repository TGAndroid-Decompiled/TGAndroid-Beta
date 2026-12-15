package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z39 extends zf9 {
    public final Context c;
    public final b49 d;

    public z39(b49 b49Var, Context context) {
        this.d = b49Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int b = bh9Var.b();
        b49 b49Var = this.d;
        if (b == b49Var.G) {
            return b49Var.r;
        }
        if (bh9Var.b() == b49Var.Y) {
            return true;
        }
        switch (bh9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return b49Var.r;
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
        b49 b49Var = this.d;
        if (i != b49Var.x && i != b49Var.M && i != b49Var.V && i != b49Var.R) {
            if (i != b49Var.H && i != b49Var.I && i != b49Var.K && i != b49Var.J && i != b49Var.S && i != b49Var.T && i != b49Var.Y) {
                if (i != b49Var.P && i != b49Var.X && i != b49Var.L && i != b49Var.U) {
                    if (i == b49Var.W) {
                        return 3;
                    }
                    if (i != b49Var.N && i != b49Var.O) {
                        if (i == b49Var.y) {
                            return 5;
                        }
                        if (i != b49Var.E && i != b49Var.Z) {
                            if (i == b49Var.F || i == b49Var.G || i == b49Var.Q) {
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
    public final void t(bh9 bh9Var, int i) {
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
        b49 b49Var = this.d;
        rxb rxbVar = b49Var.e;
        long j = b49Var.h;
        long j2 = b49Var.f;
        int i9 = bh9Var.f;
        View view = bh9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                tl5 tl5Var = (tl5) view;
                if (i == b49Var.x) {
                    tl5Var.setText(fi6.M0(2131750425, null));
                    return;
                } else if (i == b49Var.M) {
                    tl5Var.setText(fi6.M0(2131746281, null));
                    return;
                } else if (i == b49Var.V) {
                    tl5Var.setText(fi6.M0(2131747546, null));
                    return;
                } else if (i == b49Var.R) {
                    tl5Var.setText(fi6.M0(2131742833, null));
                    return;
                } else {
                    return;
                }
            case 1:
                nwb nwbVar = (nwb) view;
                String p = mx7.p(j2, j, false);
                i2 = ((e) b49Var).currentAccount;
                SharedPreferences sharedPreferences = ij7.s1(i2).Z3;
                if (i == b49Var.Y) {
                    nwbVar.b(fi6.M0(2131745743, null), false);
                    xyb.X(nwbVar.getTextView(), vxb.k7, rxbVar);
                    return;
                }
                xyb.X(nwbVar.getTextView(), vxb.A6, rxbVar);
                if (i == b49Var.H) {
                    String string = sharedPreferences.getString(o40.j("sound_", p), fi6.M0(2131744914, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = b49Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            h0 = fi6.M0(2131751638, null);
                        } else {
                            h0 = ey7.h0(c, c.file_name_fixed);
                        }
                        string = h0;
                    } else if (string.equals("NoSound")) {
                        string = fi6.M0(2131747797, null);
                    } else if (string.equals("Default")) {
                        string = fi6.M0(2131744914, null);
                    }
                    nwbVar.c(fi6.M0(2131744917, null), string, false, true);
                    return;
                } else if (i == b49Var.S) {
                    String string2 = sharedPreferences.getString(o40.j("ringtone_", p), fi6.M0(2131751558, null));
                    if (string2.equals("NoSound")) {
                        string2 = fi6.M0(2131747797, null);
                    }
                    nwbVar.c(fi6.M0(2131742795, null), string2, false, false);
                    return;
                } else if (i == b49Var.I) {
                    int g = a37.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = fi6.M0(2131743172, null);
                            String M03 = fi6.M0(2131745000, null);
                            if (b49Var.J == -1 && b49Var.K == -1) {
                                z2 = false;
                            }
                            nwbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = fi6.M0(2131743172, null);
                            String M05 = fi6.M0(2131743170, null);
                            if (b49Var.J == -1 && b49Var.K == -1) {
                                z2 = false;
                            }
                            nwbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = fi6.M0(2131743172, null);
                            String M07 = fi6.M0(2131748441, null);
                            if (b49Var.J == -1 && b49Var.K == -1) {
                                z2 = false;
                            }
                            nwbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = fi6.M0(2131743172, null);
                    String M09 = fi6.M0(2131743171, null);
                    if (b49Var.J == -1 && b49Var.K == -1) {
                        z2 = false;
                    }
                    nwbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == b49Var.K) {
                    int g2 = a37.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747525, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747522, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747524, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747523, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        nwbVar.c(fi6.M0(2131747548, null), fi6.M0(2131747521, null), false, false);
                        return;
                    }
                } else if (i == b49Var.J) {
                    int g3 = a37.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = a37.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = fi6.M0(2131744934, null);
                        String M011 = fi6.M0(2131744933, null);
                        if (b49Var.K == -1) {
                            z2 = false;
                        }
                        nwbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = fi6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = fi6.M0(2131744934, null);
                    String a0 = fi6.a0("SmartNotificationsInfo", null, 2131744932, Integer.valueOf(g3), G);
                    if (b49Var.K == -1) {
                        z2 = false;
                    }
                    nwbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == b49Var.T) {
                    int g5 = a37.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            nwbVar.c(fi6.M0(2131743172, null), fi6.M0(2131745000, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            nwbVar.c(fi6.M0(2131743172, null), fi6.M0(2131743170, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            nwbVar.c(fi6.M0(2131743172, null), fi6.M0(2131748441, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    nwbVar.c(fi6.M0(2131743172, null), fi6.M0(2131743171, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                fvb fvbVar = (fvb) view;
                fvbVar.setFixedSize(0);
                if (i == b49Var.P) {
                    fvbVar.setText(fi6.M0(2131746280, null));
                    return;
                } else if (i == b49Var.X) {
                    fvbVar.setText(fi6.M0(2131747544, null));
                    return;
                } else if (i == b49Var.L) {
                    if (b49Var.K == -1) {
                        fvbVar.setText("");
                        return;
                    } else {
                        fvbVar.setText(fi6.M0(2131746513, null));
                        return;
                    }
                } else if (i == b49Var.U) {
                    fvbVar.setText(fi6.M0(2131742798, null));
                    return;
                } else {
                    return;
                }
            case 3:
                vub vubVar = (vub) view;
                String p2 = mx7.p(j2, j, false);
                i3 = ((e) b49Var).currentAccount;
                SharedPreferences sharedPreferences2 = ij7.s1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = a37.g("color_", p2, sharedPreferences2, -16776961);
                } else if (ri3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (vub.f[i10] == i4) {
                            i4 = vub.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                vubVar.b(i4, fi6.M0(2131747545, null), false);
                return;
            case 4:
                hb9 hb9Var = (hb9) view;
                i5 = ((e) b49Var).currentAccount;
                SharedPreferences sharedPreferences3 = ij7.s1(i5).Z3;
                int g6 = a37.g("popup_", mx7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (ri3.y(j2)) {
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
                if (i == b49Var.N) {
                    String M013 = fi6.M0(2131746741, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    hb9Var.c(M013, z3, true);
                    hb9Var.setTag(1);
                    return;
                } else if (i == b49Var.O) {
                    String M014 = fi6.M0(2131746742, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    hb9Var.c(M014, z2, false);
                    hb9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                skc skcVar = (skc) view;
                if (ri3.D(j2)) {
                    i7 = ((e) b49Var).currentAccount;
                    M0 = ij7.s1(i7).X1(Long.valueOf(j2));
                } else {
                    i6 = ((e) b49Var).currentAccount;
                    M0 = ij7.s1(i6).M0(Long.valueOf(-j2));
                }
                skcVar.a(null, M0);
                return;
            case 6:
                wla wlaVar = (wla) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= b49Var.a0 - 1) {
                    z2 = false;
                }
                if (wlaVar.c != z || wlaVar.d != z2) {
                    wlaVar.c = z;
                    wlaVar.d = z2;
                    int i11 = wlaVar.b;
                    if (i11 == 0) {
                        wlaVar.setBackground(null);
                        return;
                    } else {
                        wlaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                tub tubVar = (tub) view;
                i8 = ((e) b49Var).currentAccount;
                SharedPreferences sharedPreferences4 = ij7.s1(i8).Z3;
                if (i == b49Var.F) {
                    tubVar.f(fi6.M0(2131747566, null), b49Var.r, true);
                    return;
                } else if (i == b49Var.G) {
                    String p3 = mx7.p(j2, j, false);
                    tubVar.f(fi6.M0(2131748255, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == b49Var.Q) {
                    String j4 = o40.j("stories_", mx7.p(j2, j, false));
                    if (b49Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    tubVar.f(fi6.M0(2131744304, null), sharedPreferences4.getBoolean(j4, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View tl5Var;
        rxb rxbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                tl5Var = new tl5(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 1:
                tl5Var = new nwb(0, rxbVar, context);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 2:
                tl5Var = new fvb(context, rxbVar);
                break;
            case 3:
                tl5Var = new vub(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 4:
                tl5Var = new hb9(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 5:
                tl5Var = new skc(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
            case 6:
                tl5Var = new wla(context, (ms9) null);
                break;
            default:
                tl5Var = new tub(context, rxbVar);
                xyb.h(vxb.X5, rxbVar, tl5Var);
                break;
        }
        return a37.h(tl5Var, tl5Var, -1, -2);
    }

    @Override
    public final void y(bh9 bh9Var) {
        int i = bh9Var.f;
        View view = bh9Var.a;
        b49 b49Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            tub tubVar = (tub) view;
                            if (bh9Var.b() == b49Var.G) {
                                tubVar.e(null, b49Var.r);
                                return;
                            } else if (bh9Var.b() == b49Var.Q) {
                                tubVar.e(null, b49Var.r);
                                return;
                            } else {
                                tubVar.e(null, true);
                                return;
                            }
                        }
                        ((hb9) view).b(null, b49Var.r);
                        return;
                    }
                    ((vub) view).a(null, b49Var.r);
                    return;
                }
                ((fvb) view).c(null, b49Var.r);
                return;
            }
            nwb nwbVar = (nwb) view;
            if (bh9Var.b() == b49Var.Y) {
                nwbVar.a(null, true);
                return;
            } else {
                nwbVar.a(null, b49Var.r);
                return;
            }
        }
        ((tl5) view).a(null, b49Var.r);
    }
}
