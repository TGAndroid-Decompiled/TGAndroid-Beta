package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z59 extends ai9 {
    public final Context c;
    public final b69 d;

    public z59(b69 b69Var, Context context) {
        this.d = b69Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int b = cj9Var.b();
        b69 b69Var = this.d;
        if (b == b69Var.G) {
            return b69Var.r;
        }
        if (cj9Var.b() == b69Var.Y) {
            return true;
        }
        switch (cj9Var.f) {
            case 0:
            case 2:
            case 5:
            case 6:
                return false;
            case 1:
            case 3:
            case 4:
                return b69Var.r;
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
        b69 b69Var = this.d;
        if (i != b69Var.x && i != b69Var.M && i != b69Var.V && i != b69Var.R) {
            if (i != b69Var.H && i != b69Var.I && i != b69Var.K && i != b69Var.J && i != b69Var.S && i != b69Var.T && i != b69Var.Y) {
                if (i != b69Var.P && i != b69Var.X && i != b69Var.L && i != b69Var.U) {
                    if (i == b69Var.W) {
                        return 3;
                    }
                    if (i != b69Var.N && i != b69Var.O) {
                        if (i == b69Var.y) {
                            return 5;
                        }
                        if (i != b69Var.E && i != b69Var.Z) {
                            if (i == b69Var.F || i == b69Var.G || i == b69Var.Q) {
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
    public final void t(cj9 cj9Var, int i) {
        int i2;
        String g0;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        TLObject M0;
        int i7;
        boolean z;
        int i8;
        b69 b69Var = this.d;
        k0c k0cVar = b69Var.e;
        long j = b69Var.h;
        long j2 = b69Var.f;
        int i9 = cj9Var.f;
        View view = cj9Var.a;
        boolean z2 = true;
        boolean z3 = false;
        switch (i9) {
            case 0:
                jm5 jm5Var = (jm5) view;
                if (i == b69Var.x) {
                    jm5Var.setText(wi6.M0(2131750388, null));
                    return;
                } else if (i == b69Var.M) {
                    jm5Var.setText(wi6.M0(2131746231, null));
                    return;
                } else if (i == b69Var.V) {
                    jm5Var.setText(wi6.M0(2131747497, null));
                    return;
                } else if (i == b69Var.R) {
                    jm5Var.setText(wi6.M0(2131742752, null));
                    return;
                } else {
                    return;
                }
            case 1:
                fzb fzbVar = (fzb) view;
                String p = vy7.p(j2, j, false);
                i2 = ((e) b69Var).currentAccount;
                SharedPreferences sharedPreferences = pk7.u1(i2).Z3;
                if (i == b69Var.Y) {
                    fzbVar.b(wi6.M0(2131745693, null), false);
                    r1c.X(fzbVar.getTextView(), p0c.k7, k0cVar);
                    return;
                }
                r1c.X(fzbVar.getTextView(), p0c.A6, k0cVar);
                if (i == b69Var.H) {
                    String string = sharedPreferences.getString(o40.j("sound_", p), wi6.M0(2131744835, null));
                    long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                    if (j3 != 0) {
                        TLRPC.Document c = b69Var.getMediaDataController().A0.c(j3);
                        if (c == null) {
                            g0 = wi6.M0(2131751635, null);
                        } else {
                            g0 = nz7.g0(c, c.file_name_fixed);
                        }
                        string = g0;
                    } else if (string.equals("NoSound")) {
                        string = wi6.M0(2131747748, null);
                    } else if (string.equals("Default")) {
                        string = wi6.M0(2131744835, null);
                    }
                    fzbVar.c(wi6.M0(2131744838, null), string, false, true);
                    return;
                } else if (i == b69Var.S) {
                    String string2 = sharedPreferences.getString(o40.j("ringtone_", p), wi6.M0(2131751555, null));
                    if (string2.equals("NoSound")) {
                        string2 = wi6.M0(2131747748, null);
                    }
                    fzbVar.c(wi6.M0(2131742714, null), string2, false, false);
                    return;
                } else if (i == b69Var.I) {
                    int g = j47.g("vibrate_", p, sharedPreferences, 0);
                    if (g != 0 && g != 4) {
                        if (g == 1) {
                            String M02 = wi6.M0(2131743091, null);
                            String M03 = wi6.M0(2131744950, null);
                            if (b69Var.J == -1 && b69Var.K == -1) {
                                z2 = false;
                            }
                            fzbVar.c(M02, M03, false, z2);
                            return;
                        } else if (g == 2) {
                            String M04 = wi6.M0(2131743091, null);
                            String M05 = wi6.M0(2131743089, null);
                            if (b69Var.J == -1 && b69Var.K == -1) {
                                z2 = false;
                            }
                            fzbVar.c(M04, M05, false, z2);
                            return;
                        } else if (g == 3) {
                            String M06 = wi6.M0(2131743091, null);
                            String M07 = wi6.M0(2131748392, null);
                            if (b69Var.J == -1 && b69Var.K == -1) {
                                z2 = false;
                            }
                            fzbVar.c(M06, M07, false, z2);
                            return;
                        } else {
                            return;
                        }
                    }
                    String M08 = wi6.M0(2131743091, null);
                    String M09 = wi6.M0(2131743090, null);
                    if (b69Var.J == -1 && b69Var.K == -1) {
                        z2 = false;
                    }
                    fzbVar.c(M08, M09, false, z2);
                    return;
                } else if (i == b69Var.K) {
                    int g2 = j47.g("priority_", p, sharedPreferences, 3);
                    if (g2 == 0) {
                        fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747476, null), false, false);
                        return;
                    } else if (g2 != 1 && g2 != 2) {
                        if (g2 == 3) {
                            fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747473, null), false, false);
                            return;
                        } else if (g2 == 4) {
                            fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747475, null), false, false);
                            return;
                        } else if (g2 == 5) {
                            fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747474, null), false, false);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        fzbVar.c(wi6.M0(2131747499, null), wi6.M0(2131747472, null), false, false);
                        return;
                    }
                } else if (i == b69Var.J) {
                    int g3 = j47.g("smart_max_count_", p, sharedPreferences, 2);
                    int g4 = j47.g("smart_delay_", p, sharedPreferences, 180);
                    if (g3 == 0) {
                        String M010 = wi6.M0(2131744855, null);
                        String M011 = wi6.M0(2131744854, null);
                        if (b69Var.K == -1) {
                            z2 = false;
                        }
                        fzbVar.c(M010, M011, false, z2);
                        return;
                    }
                    String G = wi6.G(g4 / 60, "Minutes", new Object[0]);
                    String M012 = wi6.M0(2131744855, null);
                    String a0 = wi6.a0("SmartNotificationsInfo", null, 2131744853, Integer.valueOf(g3), G);
                    if (b69Var.K == -1) {
                        z2 = false;
                    }
                    fzbVar.c(M012, a0, false, z2);
                    return;
                } else if (i == b69Var.T) {
                    int g5 = j47.g("calls_vibrate_", p, sharedPreferences, 0);
                    if (g5 != 0 && g5 != 4) {
                        if (g5 == 1) {
                            fzbVar.c(wi6.M0(2131743091, null), wi6.M0(2131744950, null), false, true);
                            return;
                        } else if (g5 == 2) {
                            fzbVar.c(wi6.M0(2131743091, null), wi6.M0(2131743089, null), false, true);
                            return;
                        } else if (g5 == 3) {
                            fzbVar.c(wi6.M0(2131743091, null), wi6.M0(2131748392, null), false, true);
                            return;
                        } else {
                            return;
                        }
                    }
                    fzbVar.c(wi6.M0(2131743091, null), wi6.M0(2131743090, null), false, true);
                    return;
                } else {
                    return;
                }
            case 2:
                wxb wxbVar = (wxb) view;
                wxbVar.setFixedSize(0);
                if (i == b69Var.P) {
                    wxbVar.setText(wi6.M0(2131746230, null));
                    return;
                } else if (i == b69Var.X) {
                    wxbVar.setText(wi6.M0(2131747495, null));
                    return;
                } else if (i == b69Var.L) {
                    if (b69Var.K == -1) {
                        wxbVar.setText("");
                        return;
                    } else {
                        wxbVar.setText(wi6.M0(2131746463, null));
                        return;
                    }
                } else if (i == b69Var.U) {
                    wxbVar.setText(wi6.M0(2131742717, null));
                    return;
                } else {
                    return;
                }
            case 3:
                mxb mxbVar = (mxb) view;
                String p2 = vy7.p(j2, j, false);
                i3 = ((e) b69Var).currentAccount;
                SharedPreferences sharedPreferences2 = pk7.u1(i3).Z3;
                if (sharedPreferences2.contains("color_" + p2)) {
                    i4 = j47.g("color_", p2, sharedPreferences2, -16776961);
                } else if (qi3.y(j2)) {
                    i4 = sharedPreferences2.getInt("GroupLed", -16776961);
                } else {
                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                }
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        if (mxb.f[i10] == i4) {
                            i4 = mxb.e[i10];
                        } else {
                            i10++;
                        }
                    }
                }
                mxbVar.b(i4, wi6.M0(2131747496, null), false);
                return;
            case 4:
                jd9 jd9Var = (jd9) view;
                i5 = ((e) b69Var).currentAccount;
                SharedPreferences sharedPreferences3 = pk7.u1(i5).Z3;
                int g6 = j47.g("popup_", vy7.p(j2, j, false), sharedPreferences3, 0);
                if (g6 == 0) {
                    if (qi3.y(j2)) {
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
                if (i == b69Var.N) {
                    String M013 = wi6.M0(2131746691, null);
                    if (g6 == 1) {
                        z3 = true;
                    }
                    jd9Var.c(M013, z3, true);
                    jd9Var.setTag(1);
                    return;
                } else if (i == b69Var.O) {
                    String M014 = wi6.M0(2131746692, null);
                    if (g6 != 2) {
                        z2 = false;
                    }
                    jd9Var.c(M014, z2, false);
                    jd9Var.setTag(2);
                    return;
                } else {
                    return;
                }
            case 5:
                vnc vncVar = (vnc) view;
                if (qi3.D(j2)) {
                    i7 = ((e) b69Var).currentAccount;
                    M0 = pk7.u1(i7).Z1(Long.valueOf(j2));
                } else {
                    i6 = ((e) b69Var).currentAccount;
                    M0 = pk7.u1(i6).M0(Long.valueOf(-j2));
                }
                vncVar.a(null, M0);
                return;
            case 6:
                aoa aoaVar = (aoa) view;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (i >= b69Var.a0 - 1) {
                    z2 = false;
                }
                if (aoaVar.c != z || aoaVar.d != z2) {
                    aoaVar.c = z;
                    aoaVar.d = z2;
                    int i11 = aoaVar.b;
                    if (i11 == 0) {
                        aoaVar.setBackground(null);
                        return;
                    } else {
                        aoaVar.setBackgroundColor(i11);
                        return;
                    }
                }
                return;
            case 7:
                kxb kxbVar = (kxb) view;
                i8 = ((e) b69Var).currentAccount;
                SharedPreferences sharedPreferences4 = pk7.u1(i8).Z3;
                if (i == b69Var.F) {
                    kxbVar.f(wi6.M0(2131747517, null), b69Var.r, true);
                    return;
                } else if (i == b69Var.G) {
                    String p3 = vy7.p(j2, j, false);
                    kxbVar.f(wi6.M0(2131748206, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                    return;
                } else if (i == b69Var.Q) {
                    String j4 = o40.j("stories_", vy7.p(j2, j, false));
                    if (b69Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                        z3 = true;
                    }
                    kxbVar.f(wi6.M0(2131744225, null), sharedPreferences4.getBoolean(j4, z3), true);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View jm5Var;
        k0c k0cVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                jm5Var = new jm5(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 1:
                jm5Var = new fzb(0, k0cVar, context);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 2:
                jm5Var = new wxb(context, k0cVar);
                break;
            case 3:
                jm5Var = new mxb(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 4:
                jm5Var = new jd9(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 5:
                jm5Var = new vnc(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
            case 6:
                jm5Var = new aoa(context, (nu9) null);
                break;
            default:
                jm5Var = new kxb(context, k0cVar);
                r1c.h(p0c.X5, k0cVar, jm5Var);
                break;
        }
        return j47.h(jm5Var, jm5Var, -1, -2);
    }

    @Override
    public final void y(cj9 cj9Var) {
        int i = cj9Var.f;
        View view = cj9Var.a;
        b69 b69Var = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                return;
                            }
                            kxb kxbVar = (kxb) view;
                            if (cj9Var.b() == b69Var.G) {
                                kxbVar.e(null, b69Var.r);
                                return;
                            } else if (cj9Var.b() == b69Var.Q) {
                                kxbVar.e(null, b69Var.r);
                                return;
                            } else {
                                kxbVar.e(null, true);
                                return;
                            }
                        }
                        ((jd9) view).b(null, b69Var.r);
                        return;
                    }
                    ((mxb) view).a(null, b69Var.r);
                    return;
                }
                ((wxb) view).c(null, b69Var.r);
                return;
            }
            fzb fzbVar = (fzb) view;
            if (cj9Var.b() == b69Var.Y) {
                fzbVar.a(null, true);
                return;
            } else {
                fzbVar.a(null, b69Var.r);
                return;
            }
        }
        ((jm5) view).a(null, b69Var.r);
    }
}
